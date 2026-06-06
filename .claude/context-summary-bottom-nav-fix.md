## 项目上下文摘要（底部导航栏修复）
生成时间：2026-06-06 15:11:00

### 1. 相似实现分析
- **实现1**: `e:/CursorProjects/TaoBaoProject/TaobaoApp/app/src/main/res/layout/activity_main.xml`
  - 模式：使用 `com.google.android.material.bottomnavigation.BottomNavigationView` 来展示底部导航栏。
  - 问题：硬编码了 `app:itemIconTint="@color/colorPrimary"` 和 `app:itemTextColor="@color/black"`，且未开启强制显示 Label (labelVisibilityMode)，导致不点击时可能文字颜色显示不出来。
- **实现2**: `e:/CursorProjects/TaoBaoProject/TaobaoApp/app/src/main/res/menu/bottom_menu.xml`
  - 问题：菜单项使用了过时且丑陋的 Android 系统自带图标 `@android:drawable/ic_menu_*`。
  - 解决方案：引入五个美观协调的矢量图图标（Vector Drawable），并创建一个 Color State List 选择器来动态渲染选中与未选中的颜色。

### 2. 项目约定
- **命名约定**: 矢量图资源文件命名为 `ic_bottom_nav_home.xml`、`ic_bottom_nav_discover.xml`、`ic_bottom_nav_msg.xml`、`ic_bottom_nav_cart.xml` 和 `ic_bottom_nav_my.xml`。颜色选择器命名为 `selector_bottom_nav.xml`。
- **文件组织**:
  - 矢量图存放在 `TaobaoApp/app/src/main/res/drawable/`
  - 颜色选择器存放在 `TaobaoApp/app/src/main/res/color/`
  - 菜单文件位于 `TaobaoApp/app/src/main/res/menu/bottom_menu.xml`

### 3. 可复用组件清单
- 淘宝经典色值：`#FF5000` (colorPrimary / 淘宝橙)。
- 辅助未选中色值：`#7A7E83` (中灰色)。

### 4. 测试策略
- **本地验证**: 检查 XML 定义无语法错误，并成功编译项目。
- **界面验证**: 查看底部栏菜单，验证未选中状态下文字和图标呈灰色，选中状态下文字和图标呈橙色，且所有状态下均显示文字。

### 5. 依赖和集成点
- 使用了 Google Design Support Library。因此 `BottomNavigationView` 的样式修改在 layout 和 menu XML 中生效。

### 6. 技术选型理由
- 使用 Vector Drawable（矢量图 XML）是最优方案。相比位图，矢量图无像素拉伸、包体积极小且可以直接受 `tint` 属性控制渲染任何颜色。
