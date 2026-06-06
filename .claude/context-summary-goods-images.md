## 项目上下文摘要（商品图片重绘）
生成时间：2026-06-06 15:17:30

### 1. 相似实现分析
- **实现1**: `e:/CursorProjects/TaoBaoProject/TaobaoServer/src/main/resources/static/images/` 目录下的 `goods1.png` 到 `goods4.png`。
  - 问题：图片资源比较陈旧、模糊或不美观（尤其是 goods3 和 goods4 仅有 115 字节，可能为损坏的占位符）。
  - 解决方案：使用 AI 画图工具 `generate_image` 为这 4 个具体商品（溶豆、坚果、南瓜子、鱼皮）生成现代、极富食欲、高保真的高质感商用宣传图。

### 2. 项目约定
- **资源路径**: 所有生成后的图片必须分别存放在后端的静态资源目录：
  - `e:/CursorProjects/TaoBaoProject/TaobaoServer/src/main/resources/static/images/goods1.png`
  - `e:/CursorProjects/TaoBaoProject/TaobaoServer/src/main/resources/static/images/goods2.png`
  - `e:/CursorProjects/TaoBaoProject/TaobaoServer/src/main/resources/static/images/goods3.png`
  - `e:/CursorProjects/TaoBaoProject/TaobaoServer/src/main/resources/static/images/goods4.png`
- **图片规格**: PNG 格式，高质量的产品特写与包装渲染图。

### 3. 可复用组件清单
- 商品实体信息：
  1. 婴儿酸奶溶豆豆 (溶豆辅食)
  2. 每日坚果 (袋装混合坚果)
  3. 盐焗味纸皮南瓜子
  4. 新加坡网红咸蛋黄鱼皮

### 4. 测试策略
- 替换后通过网页或 Android APP 访问加载这些静态资源，观察是否能正常呈现并极富视觉冲击力。

### 5. 依赖和集成点
- 后端 Spring Boot 静态资源映射服务。
