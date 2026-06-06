## 项目上下文摘要（“我的淘宝”原生代码布局实现）
生成时间：2026-06-06 15:32:00

### 1. 相似实现分析
- **实现**: `fragment_my.xml` 原本仅有一张 ImageView 底图。现将其重构为完整的 ScrollView + LinearLayout 嵌套原生组件结构。
  - 模式：使用原生组件（RelativeLayout, LinearLayout, ScrollView, ImageView, TextView）。
  - 需注意：确保关键 TextView 的 id 为 `tv_username_id`，以保证 `MyFragment.java` 对登录状态的展示和点击监听正常运行。

### 2. 项目约定
- **命名约定**: 新增图标使用 `ic_order_*.xml` 命名，背景使用 `bg_my_*.xml`。
- **文件组织**: UI 文件放置在 `res/layout`，图标和背景样式文件放置在 `res/drawable`。

### 3. 可复用组件清单
- `bg_my_header.xml`（头部渐变）
- `bg_my_card.xml`（卡片背景）
- `bg_logistics.xml`（物流框背景）
- `ic_order_pay`, `ic_order_send`, `ic_order_receive`, `ic_order_evaluate`, `ic_order_refund`

### 4. 测试策略
- 语法解析无误，保证 `tv_username_id` 正常被 Java 代码通过 `findViewById` 绑定。

### 5. 技术选型理由
- **为什么用这个方案**: 使用原生 XML 布局实现了原本用大图进行 Mock 的页面，使其字样和布局具备高度可调性和交互性，消除了由于单张大图缩放模式带来的屏幕拉伸和适配问题。
