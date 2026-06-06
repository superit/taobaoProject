# 商品列表商品图片重绘与视觉优化需求规格说明书 (PRD - Goods Images Optimization)

## 1. 概述
当前仿淘宝 App 淘宝首页的 4 个主要商品（婴儿溶豆、每日坚果、盐焗南瓜子、咸蛋黄鱼皮）所使用的图片资源存在清晰度不足、排版杂乱或资源损坏的问题（例如 goods3 和 goods4 仅有 115 字节），严重损害了客户端的整体高级视觉感官。

本规格说明书明确了针对这 4 个商品图片进行 AI 高保真重绘及资源替换的技术要求与实现路径。

---

## 2. 图像规范与需求设计

### 2.1 基础规范
- **文件格式**: PNG。
- **输出精度**: 高清晰度产品广告特写。
- **视觉目标**: 展现极致的食欲、精细的食物纹理、干净高端的商用打光和构图背景，与精美现代的 App 界面相协调。

### 2.2 具体商品图片描述与生成指令

1. **商品一: 婴儿酸奶溶豆豆**
   - **名称**: 郑州销量过百 正品保证 宝宝馋了溶豆豆婴儿无添加...
   - **对应文件**: `goods1.png`
   - **指令**: A high-resolution, premium product photography of healthy baby yogurt melts. Placed in a clean, soft-colored baby bowl, with a few cute, pastel-colored yogurt melts scattered around. Clean, minimalist studio background with soft lighting, high-end commercial food photography style.

2. **商品二: 每日坚果**
   - **名称**: 洽洽每日坚果怡恰怡混合坚果30包干果果仁小包装...
   - **对应文件**: `goods2.png`
   - **指令**: A professional studio product shot of premium mixed nuts. High-quality almonds, walnuts, cashews, hazelnuts, and dried cranberries artistically arranged on a clean wooden plate. Soft, warm commercial lighting, clean background, advertising quality.

3. **商品三: 纸皮南瓜子**
   - **名称**: 洽洽南瓜子恰恰纸皮南瓜籽炒货袋装小吃盐焗味...
   - **对应文件**: `goods3.png`
   - **指令**: High-end commercial food photography of roasted pumpkin seeds spilling out of a modern, stylish snack pouch. High-detail shot showing the texture of the seeds, some seeds cracked open showing the green kernel. Clean, rustic wooden table background, professional food styling.

4. **商品四: 咸蛋黄鱼皮**
   - **名称**: irvins新加坡进口网红高蛋白零食咸蛋黄鱼皮...
   - **对应文件**: `goods4.png`
   - **指令**: A stunning commercial food photography of Singaporean salted egg fish skin snacks. Crispy, golden-fried fish skins coated with rich, creamy salted egg yolk crumbs, red chili flakes, and green curry leaves. Extreme close-up shot showing the crispy texture. Dark slate background, dramatic studio lighting, high-contrast, premium food advertising.

---

## 3. 部署位置与路径
生成后的图片文件需分别直接覆盖至本地 Tomcat 后端静态资源管理目录下：
- `TaobaoServer/src/main/resources/static/images/goods1.png`
- `TaobaoServer/src/main/resources/static/images/goods2.png`
- `TaobaoServer/src/main/resources/static/images/goods3.png`
- `TaobaoServer/src/main/resources/static/images/goods4.png`

---

## 4. 验证方式
1. 运行 Tomcat 后端服务，并确保可通过 HTTP 静态资源链接成功访问新的图片（如 `http://localhost:8080/images/goods1.png`）。
2. 在 App 客户端上刷新商品列表，检查列表项中的商品图是否已成功更新，且没有拉伸或排版错误，展示效果协调高级。
