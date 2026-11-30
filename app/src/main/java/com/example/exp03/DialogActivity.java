package com.example.exp03;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * 实验2：创建自定义布局的 AlertDialog（登录对话框）
 * 调用 AlertDialog.Builder 对象上的 setView() 将自定义布局添加到 AlertDialog。
 */
public class DialogActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dialog);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        findViewById(R.id.btn_show_dialog).setOnClickListener(v -> showLoginDialog());
    }

    private void showLoginDialog() {
        // 创建自定义布局
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_login, null);

        // 调用 setView() 将布局添加到 AlertDialog
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView);
        AlertDialog dialog = builder.create();
        dialog.show();

        EditText etUsername = dialogView.findViewById(R.id.et_username);
        EditText etPassword = dialogView.findViewById(R.id.et_password);
        Button btnCancel = dialogView.findViewById(R.id.btn_cancel);
        Button btnSignIn = dialogView.findViewById(R.id.btn_sign_in);

        btnCancel.setOnClickListener(v -> dialog.dismiss());

        btnSignIn.setOnClickListener(v -> {
            String user = etUsername.getText().toString().trim();
            String pwd = etPassword.getText().toString().trim();
            Toast.makeText(this, "登录：用户名 = " + user + "，密码 = " + pwd,
                    Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        });
    }
}
