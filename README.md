# Andorid组件实验

### 1.Android ListView的用法

利用SimpleAdapter实现如下界面效果

![img.png](img.png)

（1）使用Toast显示选中的列表项信息（见上图的紫色区域）

（2）单击某个列表项后，发送一条通知，通知的图片（Icon）为应用程序图标，显示的Title为列表项内容

![img_1.png](img_1.png)

## 2.创建自定义布局的AlertDialog

创建如图所示的自定义对话框

![img_2.png](img_2.png)

调用AlertDialog.Builder对象上的setView（）将布局添加到AlertDialog。效果如下

![img_5.png](img_5.png)

输入信息后点击”SIGN IN“，发送一条通知，内容为“登录：用户名=xxxx，密码=xxx”

![img_6.png](img_6.png)

## 3.使用XML定义菜单

#### 字体大小

![img_7.png](img_7.png)![img_8.png](img_8.png)![img_9.png](img_9.png)

#### 普通菜单项

点击之后弹出Toast提示

![img_10.png](img_10.png)

#### 字体颜色

红色选项

![img_11.png](img_11.png)

黑色选项

![img_12.png](img_12.png)

## 4.创建上下文操作模式（ActionMode）的上下文菜单

使用ListView创建List，为List Item创建ActionMode形式的上下文菜单。效果图如下

![image-20261130010554052.png](image-20261130010554052.png)

点击list第一条

![image-20261130010728402.png](image-20261130010728402.png)

点击右上角淡淡的“√”，实现list全选

![image-20261130011110532.png](image-20261130011110532.png)

点击右上角的垃圾桶图标，实现删除selected的list

![image-20261130011110532.png](image-20261130011110532.png)

## 5.使用RecyclerView实现列表视图效果

使用RecyclerView、Adapter与ViewHolder展示数据

![04a7ab898247862c52ba3b5066c46cad.png](04a7ab898247862c52ba3b5066c46cad.png)

单击显示名称，增加一条记录后列表立即更新。

![04a7ab898247862c52ba3b5066c46cad.png](04a7ab898247862c52ba3b5066c46cad.png)

![04a7ab898247862c52ba3b5066c46cad.png](04a7ab898247862c52ba3b5066c46cad.png)

![0f0448e9624565c1f2083f934984381f.png](0f0448e9624565c1f2083f934984381f.png)

验证实际效果：滚动正常，点击对象正确，更新后无错位

![RecyclerView.gif](RecyclerView.gif)

