package com.example.exp03;

import android.Manifest;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 实验1：Android ListView 的用法 —— 利用 SimpleAdapter 实现动物列表界面
 * 要求：列表项布局；一打开默认选中 Elephant；
 * 用户点击其他行时，被点击的行背景变红，最下方紫色背景框内的文字
 * 更新为被点击行对应的动物名称；Toast 显示选中项；
 * 单击列表项发送通知（Icon 为应用图标，Title 为列表项内容）。
 */
public class ListViewActivity extends AppCompatActivity {

    private static final String CHANNEL_ID = "exp03_channel";
    private static final int REQUEST_NOTIFY = 100;

    private final String[] names = {"Lion", "Tiger", "Monkey", "Dog", "Cat", "Elephant"};
    private final int[] images = {R.drawable.lion, R.drawable.tiger, R.drawable.monkey,
            R.drawable.dog, R.drawable.cat, R.drawable.elephant};

    private AnimalSimpleAdapter adapter;
    private TextView tvSelectedAnimal;
    private int selectedPosition = 5; // 默认选中 Elephant

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list_view);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Android 13+ 动态申请通知权限
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, REQUEST_NOTIFY);
        }

        ListView listView = findViewById(R.id.list_view);
        tvSelectedAnimal = findViewById(R.id.tv_selected_animal);

        // 数据源：名称 + 图片
        List<Map<String, Object>> data = new ArrayList<>();
        for (int i = 0; i < names.length; i++) {
            Map<String, Object> item = new HashMap<>();
            item.put("name", names[i]);
            item.put("img", images[i]);
            data.add(item);
        }

        // 利用 SimpleAdapter 绑定数据（自定义子类让当前选中行红色高亮）
        adapter = new AnimalSimpleAdapter(this, data,
                R.layout.item_list_view, new String[]{"name", "img"},
                new int[]{R.id.tv_name, R.id.img_animal});
        adapter.setSelectedPosition(selectedPosition); // 默认选中 Elephant
        listView.setAdapter(adapter);

        // 单击列表项：选中背景转移到被点击行（变红），底部紫色框文字更新，
        // 同时 Toast 显示选中的列表项信息并发送通知
        listView.setOnItemClickListener((parent, view, position, id) -> {
            String name = names[position];
            selectedPosition = position;
            adapter.setSelectedPosition(position);
            adapter.notifyDataSetChanged();     // 刷新选中背景（转移到被点击行）
            tvSelectedAnimal.setText(name);     // 底部紫色框文字更新为被点击行名称
            Toast.makeText(this, "你选择了：" + name, Toast.LENGTH_SHORT).show();
            sendNotification(name);
        });
    }

    /**
     * 发送通知：Icon 为应用程序图标，Title 为列表项内容，内容自拟。
     */
    private void sendNotification(String title) {
        NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID, "实验通知", NotificationManager.IMPORTANCE_DEFAULT);
            nm.createNotificationChannel(channel);
        }
        Notification notification = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.mipmap.ic_launcher)   // 通知图标为应用程序图标
                .setContentTitle(title)               // Title 为列表项内容
                .setContentText("你选择了 " + title + "，这是一条测试通知。")
                .setAutoCancel(true)
                .build();
        nm.notify((int) (System.currentTimeMillis() % 10000), notification);
    }

    /** 自定义 SimpleAdapter 子类：当前选中行红色高亮 */
    private static class AnimalSimpleAdapter extends SimpleAdapter {

        private int selectedPosition;

        AnimalSimpleAdapter(android.content.Context context, List<? extends Map<String, ?>> data,
                            int resource, String[] from, int[] to) {
            super(context, data, resource, from, to);
        }

        void setSelectedPosition(int position) {
            this.selectedPosition = position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View view = super.getView(position, convertView, parent);
            if (position == selectedPosition) {
                view.setBackgroundColor(Color.RED);
            } else {
                view.setBackgroundColor(Color.TRANSPARENT);
            }
            return view;
        }
    }
}
