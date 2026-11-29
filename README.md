# Android布局实验

## 线性布局

布局样式文件：res/layout/activity_linear_layout.xml

启动文件：java/com/example/androidwork1/MainActivity.java

注册文件：AndroidManifest.xml

依靠文件：java/com/example/androidwork1/XmlDemoActivity.kt

说明：通用 XML 承载页（继承AppCompatActivity），从 Intent extra 读布局 id 并 `setContentView`；
未传合法布局时自动 `finish()`，避免空页崩溃，后面3个xml布局实验同样依靠该文件

运行效果：

![img_2.png](img_2.png)

## 表格布局

布局样式文件：res/layout/activity_table_layout.xml

启动文件：java/com/example/androidwork1/MainActivity.java

注册文件：AndroidManifest.xml

依靠文件：java/com/example/androidwork1/XmlDemoActivity.kt

运行效果：

![img_3.png](img_3.png)

## 约束布局1

布局样式文件：res/layout/activity_constraint_layout_1.xml

启动文件：java/com/example/androidwork1/MainActivity.java

注册文件：AndroidManifest.xml

依靠文件：java/com/example/androidwork1/XmlDemoActivity.kt

运行效果：

![img_4.png](img_4.png)

## 约束布局2

布局样式文件：res/layout/activity_constraint_layout_2.xml

启动文件：java/com/example/androidwork1/MainActivity.java

注册文件：AndroidManifest.xml

依靠文件：java/com/example/androidwork1/XmlDemoActivity.kt

运行效果：

![img_5.png](img_5.png)

## Compose布局

布局样式文件：java/com/example/androidwork1/TodoComposeActivity.kt

启动文件：java/com/example/androidwork1/MainActivity.kt

注册文件：AndroidManifest.xml

运行效果：

![img.png](img.png)

![img_1.png](img_1.png)

![Compose.gif](Compose.gif)
