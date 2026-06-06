## 项目上下文摘要（商品详情页原生重构）
生成时间：2026-06-06 15:37:00

### 1. 相似实现分析
- **实现**: `activity_detail.xml` 曾以一张静态图作为商品详情展现。现重构为真正的 ScrollView + 各种原生排版卡片。
  - 模式：使用原生视图控件展示网络数据。
  - 需注意：异步加载网络图片需使用 `ImageLoader.getInstance().displayImage(...)`，并在 `DetailActivity.java` 绑定数据。

### 2. 项目约定
- **命名约定**: 新增促销条和倒计时背景 `bg_detail_promo.xml`，`bg_countdown_box.xml`。
- **文件组织**: 布局在 `res/layout`，样式和图标在 `res/drawable`。

### 3. 可复用组件清单
- `ImageLoader` 用于异步图片加载。
- `Goods` 客户端模型类。

### 4. 测试策略
- 验证 `activity_detail.xml` 中绑定的 `tv_detail_name` 等控件能无误在 `DetailActivity.java` 中映射赋值。

### 5. 技术选型理由
- **为什么用这个方案**: 将纯图片 Mock 转化为数据驱动的原生页面，使用户能看到不同的商品，提升了核心功能完成度。
