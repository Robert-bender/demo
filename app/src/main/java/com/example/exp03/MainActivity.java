package com.example.exp03;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        findViewById(R.id.btn_list_view).setOnClickListener(v ->
                startActivity(new Intent(this, ListViewActivity.class)));
        findViewById(R.id.btn_dialog).setOnClickListener(v ->
                startActivity(new Intent(this, DialogActivity.class)));
        findViewById(R.id.btn_menu).setOnClickListener(v ->
                startActivity(new Intent(this, MenuTestActivity.class)));
        findViewById(R.id.btn_action_mode).setOnClickListener(v ->
                startActivity(new Intent(this, ActionModeActivity.class)));
        findViewById(R.id.btn_recycler).setOnClickListener(v ->
                startActivity(new Intent(this, RecyclerViewActivity.class)));
    }
}
