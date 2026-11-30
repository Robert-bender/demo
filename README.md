# Andorid组件实验

### 1.Android ListView的用法

利用SimpleAdapter实现如下界面效果

![img.png](img.png)

<img src="C:\Users\water\AppData\Roaming\Typora\typora-user-images\image-20261130004513328.png" alt="image-20261130004513328" style="zoom:65%;" />

（1）使用Toast显示选中的列表项信息（见上图的紫色区域）

（2）单击某个列表项后，发送一条通知，通知的图片（Icon）为应用程序图标，显示的Title为列表项内容

![img_1.png](img_1.png)

<img src="C:\Users\water\AppData\Roaming\Typora\typora-user-images\image-20261130004811607.png" alt="image-20261130004811607" style="zoom:65%;" />

## 2.创建自定义布局的AlertDialog

创建如图所示的自定义对话框

![img_2.png](img_2.png)

<img src="C:\Users\water\AppData\Roaming\Typora\typora-user-images\image-20261130005223907.png" alt="image-20261130005223907" />

调用AlertDialog.Builder对象上的setView（）将布局添加到AlertDialog。效果如下

![img_5.png](img_5.png)

<img src="C:\Users\water\AppData\Roaming\Typora\typora-user-images\image-20261130005652152.png" alt="image-20261130005652152" style="zoom:50%;" /><img src="C:\Users\water\AppData\Roaming\Typora\typora-user-images\image-20261130005702954.png" alt="image-20261130005702954" style="zoom:50%;" />

输入信息后点击”SIGN IN“，发送一条通知，内容为“登录：用户名=xxxx，密码=xxx”

![img_6.png](img_6.png)

<img src="C:\Users\water\AppData\Roaming\Typora\typora-user-images\image-20261130005920022.png" alt="image-20261130005920022" style="zoom:50%;" />

## 3.使用XML定义菜单

#### 字体大小

![img_7.png](img_7.png)![img_8.png](img_8.png)![img_9.png](img_9.png)

<img src="C:\Users\water\AppData\Roaming\Typora\typora-user-images\image-20261130010227047.png" alt="image-20261130010227047" style="zoom: 67%;" /><img src="C:\Users\water\AppData\Roaming\Typora\typora-user-images\image-20261130010256228.png" style="zoom:67%;" /><img src="C:\Users\water\AppData\Roaming\Typora\typora-user-images\image-20261130010415284.png" alt="image-20261130010415284" style="zoom:67%;" />

#### 普通菜单项

点击之后弹出Toast提示

![img_10.png](img_10.png)

<img src="C:\Users\water\AppData\Roaming\Typora\typora-user-images\image-20261130010441103.png" alt="image-20261130010441103" style="zoom:67%;" />

#### 字体颜色

红色选项

![img_11.png](img_11.png)

<img src="C:\Users\water\AppData\Roaming\Typora\typora-user-images\image-20261130010459539.png" alt="image-20261130010459539" style="zoom:67%;" />

黑色选项

![img_12.png](img_12.png)

<img src="C:\Users\water\AppData\Roaming\Typora\typora-user-images\image-20261130010512290.png" alt="image-20261130010512290" style="zoom:67%;" />

## 4.创建上下文操作模式（ActionMode）的上下文菜单

使用ListView创建List，为List Item创建ActionMode形式的上下文菜单。效果图如下

![image-20261130010554052.png](image-20261130010554052.png)

<img src="C:\Users\water\AppData\Roaming\Typora\typora-user-images\image-20261130010554052.png" alt="image-20261130010554052" style="zoom:67%;" />

点击list第一条

![image-20261130010728402.png](image-20261130010728402.png)

<img src="C:\Users\water\AppData\Roaming\Typora\typora-user-images\image-20261130010728402.png" alt="image-20261130010728402" style="zoom:67%;" />

点击右上角淡淡的“√”，实现list全选

![image-20261130011110532.png](image-20261130011110532.png)

<img src="C:\Users\water\AppData\Roaming\Typora\typora-user-images\image-20261130011110532.png" alt="image-20261130011110532" style="zoom:67%;" />

点击右上角的垃圾桶图标，实现删除selected的list

![image-20261130011110532.png](image-20261130011110532.png)

<img src="C:\Users\water\AppData\Roaming\Typora\typora-user-images\image-20261130011354461.png" alt="image-20261130011354461" style="zoom:67%;" />

## 5.使用RecyclerView实现列表视图效果

使用RecyclerView、Adapter与ViewHolder展示数据

![04a7ab898247862c52ba3b5066c46cad.png](04a7ab898247862c52ba3b5066c46cad.png)

<img src="file:///D:\QQ\Tencent Files\2922435341\nt_qq\nt_data\Pic\2026-11\Ori\04a7ab898247862c52ba3b5066c46cad.png" alt="img" style="zoom:67%;" />

单击显示名称，增加一条记录后列表立即更新。

![04a7ab898247862c52ba3b5066c46cad.png](04a7ab898247862c52ba3b5066c46cad.png)

<img src="file:///D:\QQ\Tencent Files\2922435341\nt_qq\nt_data\Pic\2026-11\Ori\893e5f065ae2f6fe7fc7d3baf3ec1875.png" alt="img" style="zoom:67%;" />

![04a7ab898247862c52ba3b5066c46cad.png](04a7ab898247862c52ba3b5066c46cad.png)

![0f0448e9624565c1f2083f934984381f.png](0f0448e9624565c1f2083f934984381f.png)

<img src="file:///D:\QQ\Tencent Files\2922435341\nt_qq\nt_data\Pic\2026-11\Ori\2f5eda7b446720c6f61a4a7f66620a8d.png" alt="img" style="zoom:67%;" /><img src="file:///D:\QQ\Tencent Files\2922435341\nt_qq\nt_data\Pic\2026-11\Ori\5d7862a7e552ef151a1afe29171dae9b.png" style="zoom:67%;" /><img src="file:///D:\QQ\Tencent Files\2922435341\nt_qq\nt_data\Pic\2026-11\Ori\0f0448e9624565c1f2083f934984381f.png" style="zoom:67%;" />

验证实际效果：滚动正常，点击对象正确，更新后无错位

![RecyclerView.gif](RecyclerView.gif)

