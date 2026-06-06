## 项目上下文摘要（购物车数量显示溢出修复）
生成时间：2026-06-06 15:40:00

### 1. 相似实现分析
- **实现**: `item_cart.xml` 曾以带有系统默认 `@android:drawable/btn_default` 的 `LinearLayout` 和两个 `Button` 组件来模拟购物车数量加减。由于系统按钮自带大量边距/内嵌，且按钮本身限制了最小高度宽度，导致数量数字在高度为 28dp 时被严重挤压并截断。

### 2. 项目约定
- **命名约定**: 新增数量选择器背景 `bg_quantity_selector.xml`。
- **文件组织**: 布局在 `res/layout`，背景样式在 `res/drawable`。

### 3. 可复用组件清单
- `bg_quantity_selector.xml` 背景图。
- `TextView` 控件。

### 4. 测试策略
- 验证 `item_cart.xml` 修改后，`CartAdapter.java` 绑定的 `btnMinus`/`btnPlus` 字段成功由 `Button` 转型为 `TextView`，杜绝类型转换异常。

### 5. 技术选型理由
- **为什么用这个方案**: 使用原生 `TextView` 替代笨重的 `Button` 并配以细线 Divider 能够 100% 消除默认组件的高度与 padding 约束，使数字在各种字体和字号下完整呈现，并且界面相比老旧的按钮拟物风更现代、清爽。
