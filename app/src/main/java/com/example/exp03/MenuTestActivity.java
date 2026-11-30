package com.example.exp03;

import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

/**
 * 实验3：使用 XML 定义菜单
 * - 字体大小：小(10号)/中(16号)/大(20号)，点击后设置测试文本字体大小
 * - 普通菜单项：点击后弹出 Toast 提示
 * - 字体颜色：红色/黑色，点击后设置测试文本字体颜色
 */
public class MenuTestActivity extends AppCompatActivity {

    private TextView tvTest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu_test);
        tvTest = findViewById(R.id.tv_test);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // 使用 XML 定义菜单
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_font_small) {
            tvTest.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10);   // 小：10号字
        } else if (id == R.id.action_font_middle) {
            tvTest.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);   // 中：16号字
        } else if (id == R.id.action_font_large) {
            tvTest.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);   // 大：20号字
        } else if (id == R.id.action_normal) {
            // 普通菜单项：点击之后弹出 Toast 提示
            Toast.makeText(this, "这是普通菜单项", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.action_color_red) {
            tvTest.setTextColor(Color.RED);
        } else if (id == R.id.action_color_black) {
            tvTest.setTextColor(Color.BLACK);
        }
        return super.onOptionsItemSelected(item);
    }
}
