package com.example.androidwork1

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * 应用启动门户页（5 个传送门）。
 *
 * 点击按钮分别进入：
 *  1. 线性布局   activity_linear_layout.xml
 *  2. 表格布局   activity_table_layout.xml
 *  3. 约束布局 1 activity_constraint_layout_1.xml
 *  4. 约束布局 2 activity_constraint_layout_2.xml
 *  5. Compose 布局实验 TodoComposeActivity
 *
 * 前 4 个 XML 布局由通用承载页 [XmlDemoActivity] 按传入的布局资源 id 加载；
 * 第 5 个为 Kotlin Compose 待办清单页。
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EntryPage(
                onOpenXml = { resId ->
                    startActivity(
                        Intent(this@MainActivity, XmlDemoActivity::class.java)
                            .putExtra(XmlDemoActivity.EXTRA_LAYOUT_RES, resId)
                    )
                },
                onOpenTodo = {
                    startActivity(Intent(this@MainActivity, TodoComposeActivity::class.java))
                }
            )
        }
    }
}

@Composable
fun EntryPage(
    onOpenXml: (Int) -> Unit,
    onOpenTodo: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = { onOpenXml(R.layout.activity_linear_layout) }) {
            Text("线性布局")
        }
        Button(onClick = { onOpenXml(R.layout.activity_table_layout) }) {
            Text("表格布局")
        }
        Button(onClick = { onOpenXml(R.layout.activity_constraint_layout_1) }) {
            Text("约束布局 1")
        }
        Button(onClick = { onOpenXml(R.layout.activity_constraint_layout_2) }) {
            Text("约束布局 2")
        }
        Button(onClick = onOpenTodo) {
            Text("Compose 布局实验")
        }
    }
}
