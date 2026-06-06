## 项目上下文摘要（软件 Logo 及应用名称重命名）
生成时间：2026-06-06 15:34:00

### 1. 相似实现分析
- **实现**: 
  - 应用的 Launcher 图标之前使用的是系统默认的 `@android:drawable/sym_def_app_icon`。
  - 登录界面上的 Logo 使用了 `welcome_bg` 背景图作为临时占位，不太协调。
  - 应用名称在 `AndroidManifest.xml` 中硬编码为 `仿淘宝App`。

### 2. 项目约定
- **命名约定**: 替换新图标为 `ic_launcher` 和 `ic_launcher_round`。
- **文件组织**: 图标文件拷贝至 `res/drawable` 文件夹。

### 3. 可复用组件清单
- `generate_image` AI 图像生成工具。

### 4. 测试策略
- 验证 `AndroidManifest.xml` 内属性替换是否准确。
- 验证 `activity_login.xml` 是否成功替换为正确的 logo 引用。

### 5. 技术选型理由
- **为什么用这个方案**: 使用 AI 绘图直接获得高精度淘宝图标并拷贝。修改 manifest 调整软件名称，最直接快速。
