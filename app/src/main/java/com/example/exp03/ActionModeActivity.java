package com.example.exp03;

import android.os.Bundle;
import android.util.SparseBooleanArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 实验4：创建上下文操作模式（ActionMode）的上下文菜单
 * - 使用 ListView 创建 List
 * - 单击列表项：顶部弹出 ActionMode（√ 图标 + "n selected" + 垃圾桶图标），
 *   且被点击的数据条背景填充为蓝色
 */
public class ActionModeActivity extends AppCompatActivity {

    private ListView listView;
    private ArrayAdapter<String> adapter;
    private final List<String> data = new ArrayList<>();
    private ActionMode actionMode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_action_mode);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Collections.addAll(data, "One", "Two", "Three", "Four", "Five");
        listView = findViewById(R.id.list_view);
        listView.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE); // 支持多选
        adapter = new ArrayAdapter<>(this, R.layout.item_action_mode, R.id.tv_name, data);
        listView.setAdapter(adapter);

        // 单击列表项：顶部弹出 ActionMode（√ + "n selected" + 垃圾桶），该项背景填充为蓝色
        listView.setOnItemClickListener((parent, view, position, id) -> {
            // 第一次点击时启动 ActionMode
            if (actionMode == null) {
                actionMode = startActionMode(modeCallback);
            }
            // 注意：CHOICE_MODE_MULTIPLE 下，AbsListView 会在本监听器返回后自动切换
            // 该项的选中状态（并驱动 state_activated 背景变蓝/恢复），因此这里不能手动
            // setItemChecked，否则会与系统自动切换发生双重反转；改为延迟读取最新选中数。
            listView.post(() -> {
                if (actionMode != null) {
                    int checkedCount = listView.getCheckedItemCount();
                    actionMode.setTitle(checkedCount + " selected");
                    // 全部取消选中：自动关闭 ActionMode（背景全部恢复原色）
                    if (checkedCount == 0) {
                        actionMode.finish();
                    }
                }
            });
        });
    }

    /** ActionMode 回调：√ 全选 + "n selected" 标题 + 垃圾桶删除 */
    private final ActionMode.Callback modeCallback = new ActionMode.Callback() {

        @Override
        public boolean onCreateActionMode(ActionMode mode, Menu menu) {
            getMenuInflater().inflate(R.menu.menu_action_mode, menu);
            mode.setTitle(listView.getCheckedItemCount() + " selected");
            return true;
        }

        @Override
        public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
            return false;
        }

        @Override
        public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
            int id = item.getItemId();
            if (id == R.id.action_check) {
                // 全选：所有项背景变蓝
                for (int i = 0; i < data.size(); i++) {
                    listView.setItemChecked(i, true);
                }
                mode.setTitle(listView.getCheckedItemCount() + " selected");
                return true;
            } else if (id == R.id.action_delete) {
                // 删除所有选中项
                SparseBooleanArray checked = listView.getCheckedItemPositions();
                List<Integer> toRemove = new ArrayList<>();
                for (int i = 0; i < listView.getCount(); i++) {
                    if (checked.get(i)) {
                        toRemove.add(i);
                    }
                }
                Collections.sort(toRemove, Collections.reverseOrder());
                for (int idx : toRemove) {
                    data.remove(idx);
                }
                adapter.notifyDataSetChanged();
                // 清除 ListView 内部残留的选中记录，避免删除后旧 position 的选中值
                // 被统计进 getCheckedItemCount()（导致显示 "2 selected" 之类的错误）
                listView.clearChoices();
                Toast.makeText(ActionModeActivity.this, "已删除 " + toRemove.size() + " 项",
                        Toast.LENGTH_SHORT).show();
                mode.finish();
                return true;
            }
            return false;
        }

        @Override
        public void onDestroyActionMode(ActionMode mode) {
            // 退出 ActionMode 时清除所有选中状态（背景恢复）：
            // 用 clearChoices() 彻底清空内部选中记录，比按 getCount() 循环更可靠，
            // 可避免删除数据后残留的旧 position 选中值被再次统计。
            listView.clearChoices();
            actionMode = null;
        }
    };
}
