package com.example.androidwork1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

/**
 * 通用 XML 布局承载页。
 *
 * 通过 Intent extra [EXTRA_LAYOUT_RES] 传入要展示的布局资源 id，
 * 复用于线性布局、表格布局、约束布局 1、约束布局 2 四个 XML 实验页面，
 * 无需为每个布局单独建一个 Activity。
 *
 * 继承 AppCompatActivity 以兼容布局中的 app:srcCompat 等 AppCompat/Material 特性。
 */
class XmlDemoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val resId = intent?.getIntExtra(EXTRA_LAYOUT_RES, 0) ?: 0
        if (resId != 0) {
            setContentView(resId)
        } else {
            // 未传入合法布局资源时直接关闭，避免空页面崩溃
            finish()
        }
    }

    companion object {
        const val EXTRA_LAYOUT_RES = "extra_layout_res"
    }
}
