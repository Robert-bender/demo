package com.example.androidwork1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * 实验2 最后一页：Android Compose 待办清单
 *
 * 功能：
 *  1. 初始 3 项任务（第 1 项默认已完成）；
 *  2. 输入框 + “添加”按钮可新增任务（如“复习 LazyColumn”）；
 *  3. 勾选/取消勾选任务时，“已完成 x / y”计数与文字删除线同步刷新；
 *  4. 每项右侧“删除”按钮可删除对应任务。
 *
 * 布局用到：Column / Row / Surface(卡片) / OutlinedTextField / Button /
 *           Checkbox / LazyColumn（复习 LazyColumn 的真实用法）。
 */

// 任务数据模型
data class Todo(
    val id: Int,
    val text: String,
    val done: Boolean
)

// 主题红色（与截图中的“添加”按钮 / 勾选框 / “删除”文字一致）
private val BrandRed = Color(0xFFD32F2F)
private val PageBg = Color(0xFFF6F6F6)
private val CardBg = Color(0xFFFFFFFF)
private val GrayText = Color(0xFF888888)
private val NormalText = Color(0xFF333333)

class TodoComposeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Surface(modifier = Modifier.fillMaxSize(), color = PageBg) {
                TodoScreen()
            }
        }
    }
}

@Composable
fun TodoScreen() {
    // 任务列表：用 SnapshotStateList 让增删、勾选自动触发重组
    val todos = remember {
        mutableStateListOf(
            Todo(1, "学习 Column 与 Row", done = true),
            Todo(2, "学习状态管理", done = false),
            Todo(3, "完成 Compose 实验", done = false),
        )
    }
    // 输入框内容
    var inputText by remember { mutableStateOf("") }
    // 自增 id
    var nextId by remember { mutableStateOf(4) }

    val doneCount = todos.count { it.done }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(Modifier.height(24.dp))

        // 标题
        Text(
            text = "课程学习任务",
            color = BrandRed,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(16.dp))

        // 输入行：输入框 + 添加按钮
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = inputText,
                onValueChange = { inputText = it },
                placeholder = { Text("请输入学习任务", color = GrayText, fontSize = 14.sp) },
                singleLine = true,
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFDDDDDD),
                    unfocusedBorderColor = Color(0xFFDDDDDD),
                    focusedContainerColor = CardBg,
                    unfocusedContainerColor = CardBg
                ),
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(12.dp))
            Button(
                onClick = {
                    val t = inputText.trim()
                    if (t.isNotEmpty()) {
                        todos.add(Todo(nextId++, t, done = false))
                        inputText = ""
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = BrandRed),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("添加", color = Color.White, fontSize = 14.sp)
            }
        }

        Spacer(Modifier.height(12.dp))

        // 完成计数
        Text(
            text = "已完成：$doneCount/${todos.size}",
            color = GrayText,
            fontSize = 14.sp
        )

        Spacer(Modifier.height(8.dp))

        // 任务列表
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(todos, key = { it.id }) { todo ->
                TodoCard(
                    todo = todo,
                    onToggle = { id ->
                        val idx = todos.indexOfFirst { it.id == id }
                        if (idx >= 0) {
                            todos[idx] = todo.copy(done = !todo.done)
                        }
                    },
                    onDelete = { id ->
                        todos.removeAll { it.id == id }
                    }
                )
            }
        }
    }
}

@Composable
private fun TodoCard(
    todo: Todo,
    onToggle: (Int) -> Unit,
    onDelete: (Int) -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        color = CardBg,
        shadowElevation = 1.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = todo.done,
                onCheckedChange = { onToggle(todo.id) },
                colors = CheckboxDefaults.colors(
                    checkedColor = BrandRed,
                    uncheckedColor = Color(0xFFBBBBBB),
                    checkmarkColor = Color.White
                )
            )
            Text(
                text = todo.text,
                color = if (todo.done) GrayText else NormalText,
                fontSize = 15.sp,
                textDecoration = if (todo.done) TextDecoration.LineThrough else TextDecoration.None,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 4.dp)
            )
            // 删除按钮
            TextButton(onClick = { onDelete(todo.id) }) {
                Text("删除", color = BrandRed, fontSize = 14.sp)
            }
        }
    }
}
