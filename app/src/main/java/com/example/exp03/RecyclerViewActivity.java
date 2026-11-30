package com.example.exp03;

import android.app.AlertDialog;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.OpenableColumns;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * 实验5：使用 RecyclerView 实现列表视图效果
 * - 使用 RecyclerView、Adapter 与 ViewHolder 展示数据（图片 + 名称）
 * - 单击显示名称；增加一条记录后列表立即更新
 * - 点击"添加记录"弹出对话框：
 *   动物名必填，且必须为 1~20 个英文字母（防止恶意输入）；
 *   图片可选，通过系统文件选择器从本地选择，仅允许 .png 文件
 *   （选择后做后缀校验，并用采样解码防大图 OOM），不选则用默认绿色安卓图标。
 */
public class RecyclerViewActivity extends AppCompatActivity {

    private final String[] animalNames = {"Lion", "Tiger", "Monkey", "Dog", "Cat", "Elephant"};
    private final int[] animalImages = {R.drawable.lion, R.drawable.tiger, R.drawable.monkey,
            R.drawable.dog, R.drawable.cat, R.drawable.elephant};

    private final List<AnimalAdapter.Animal> data = new ArrayList<>();
    private AnimalAdapter adapter;
    private TextView tvSelected;

    // 弹窗中用户选择的本地图片（未选择时为 null，使用默认绿色安卓图标）
    private Bitmap selectedBitmap;
    private ImageView previewView;

    // 系统文件选择器：从本地选择图片，返回后校验 .png 后缀并加载预览
    private final ActivityResultLauncher<String> pickImageLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri == null) {
                    return; // 用户取消选择
                }
                // 安全校验：仅允许 .png 后缀文件
                String displayName = getDisplayName(uri);
                if (displayName == null || !displayName.toLowerCase(Locale.ROOT).endsWith(".png")) {
                    Toast.makeText(this, "仅支持 .png 格式的图片", Toast.LENGTH_SHORT).show();
                    return;
                }
                Bitmap bitmap = loadBitmapFromUri(uri);
                if (bitmap == null) {
                    Toast.makeText(this, "图片加载失败，请重试", Toast.LENGTH_SHORT).show();
                    return;
                }
                selectedBitmap = bitmap;
                if (previewView != null) {
                    previewView.setImageBitmap(bitmap);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_recycler);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvSelected = findViewById(R.id.tv_selected);

        // 初始化动物数据（图片 + 名称）
        for (int i = 0; i < animalNames.length; i++) {
            data.add(new AnimalAdapter.Animal(animalNames[i], animalImages[i]));
        }

        RecyclerView recyclerView = findViewById(R.id.recycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new AnimalAdapter(data);
        // 单击显示名称
        adapter.setOnItemClickListener(position -> {
            AnimalAdapter.Animal animal = data.get(position);
            String msg = "当前选择：" + animal.name;
            tvSelected.setText(msg);
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
        });
        recyclerView.setAdapter(adapter);

        // 点击"添加记录"：弹出输入对话框，添加后列表立即更新
        findViewById(R.id.btn_add).setOnClickListener(v -> showAddDialog());
    }

    /** 弹出添加动物对话框：动物名必填（1~20 个英文字母），图片可选（.png） */
    private void showAddDialog() {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_animal, null);
        EditText etName = dialogView.findViewById(R.id.et_animal_name);
        previewView = dialogView.findViewById(R.id.iv_animal_preview);
        selectedBitmap = null; // 每次打开弹窗重置：未选择图片时使用默认绿色安卓图标

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView);
        AlertDialog dialog = builder.create();
        dialog.show();

        // 选择图片：调用系统文件选择器（image/*），后缀 .png 校验在回调中完成
        dialogView.findViewById(R.id.btn_pick_image).setOnClickListener(v ->
                pickImageLauncher.launch("image/*"));

        // 取消
        dialogView.findViewById(R.id.btn_add_cancel).setOnClickListener(v -> dialog.dismiss());

        // 添加：动物名必须为 1~20 个英文字母；图片可选，缺省用默认绿色安卓图标
        dialogView.findViewById(R.id.btn_add_confirm).setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            // 安全校验：非空 + 仅英文字母 + 长度 1~20
            if (name.isEmpty()) {
                Toast.makeText(this, "动物名称不能为空", Toast.LENGTH_SHORT).show();
                return; // 不关闭弹窗
            }
            if (!name.matches("[a-zA-Z]{1,20}")) {
                Toast.makeText(this, "动物名称须为1~20个英文字母", Toast.LENGTH_SHORT).show();
                return; // 不关闭弹窗
            }
            // 增加一条记录后列表立即更新（notifyItemInserted）
            AnimalAdapter.Animal animal = (selectedBitmap != null)
                    ? new AnimalAdapter.Animal(name, selectedBitmap)      // 使用用户选择的 .png 图片
                    : new AnimalAdapter.Animal(name, R.drawable.ic_android_bot); // 默认绿色安卓图标
            adapter.addAnimal(animal);
            Toast.makeText(this, "已添加 " + name + "，列表已更新", Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        });
    }

    /** 从 content:// URI 查询文件名（用于后缀校验） */
    private String getDisplayName(Uri uri) {
        String name = null;
        try (Cursor cursor = getContentResolver().query(uri, null, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {
                int idx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME);
                if (idx >= 0) {
                    name = cursor.getString(idx);
                }
            }
        } catch (Exception ignored) {
            // 查询失败则回退到 URI 最后一段
        }
        if (name == null) {
            name = uri.getLastPathSegment();
        }
        return name;
    }

    /**
     * 加载本地图片并做采样解码（最长边限制 512px），
     * 防止超大图片直接解码导致内存溢出（OOM）。
     */
    private Bitmap loadBitmapFromUri(Uri uri) {
        try {
            BitmapFactory.Options bounds = new BitmapFactory.Options();
            bounds.inJustDecodeBounds = true;
            try (InputStream is = getContentResolver().openInputStream(uri)) {
                BitmapFactory.decodeStream(is, null, bounds);
            }
            int sample = 1;
            while (bounds.outWidth / sample > 512 || bounds.outHeight / sample > 512) {
                sample *= 2;
            }
            BitmapFactory.Options opts = new BitmapFactory.Options();
            opts.inJustDecodeBounds = false;
            opts.inSampleSize = sample;
            try (InputStream is = getContentResolver().openInputStream(uri)) {
                return BitmapFactory.decodeStream(is, null, opts);
            }
        } catch (Exception e) {
            return null;
        }
    }
}
