## 项目上下文摘要（底部菜单、图标与背景图修复）
生成时间：2026-06-06 15:22:00

### 1. 相似实现分析
- **实现1**: `activity_main.xml` 中使用了 `BottomNavigationView`，其在项目中有 5 个 `item`。默认的 `labelVisibilityMode` 为 `auto`，在 item 大于 3 个时隐藏未选中文本。
  - 模式：Material Design Bottom Navigation
  - 需注意：需要手动配置 `app:labelVisibilityMode="labeled"` 强制显示所有文本。
- **实现2**: 底部导航栏图标 XML。
  - 模式：Android Vector Drawable。
  - 需注意：统一替换为风格一致的 Material Outlined 图标，提升质感。
- **实现3**: `welcome_bg.png` 与 `my_taobao_bg.png`
  - 模式：应用启动图和用户中心顶部背景图。
  - 需注意：使用 AI 生成高端、符合电商基调的图片。

### 2. 项目约定
- **命名约定**: 保持原有资源名称不变，直接进行替换以避免代码改动。
- **文件组织**: UI 文件放置在 `res/layout`，图标放置在 `res/drawable`。
- **代码风格**: XML 属性使用统一缩进。

### 3. 可复用组件清单
- `BottomNavigationView`
- `generate_image` AI 绘图工具。

### 4. 测试策略
- **测试模式**: UI 表现层验证。
- **测试步骤**:
  1. 通过执行构建并运行，或审查 XML 及图片是否正确生成。

### 5. 依赖和集成点
- 涉及 Material Components 库中的 BottomNavigationView。

### 6. 技术选型理由
- **为什么用这个方案**: 使用 `labelVisibilityMode` 解决文本不显示，替换矢量图和 AI 重新作图是最快捷且有效的视觉提升方法。

### 7. 关键风险点
- 图片生成尺寸不匹配：只需生成标准竖屏或横幅比例，配合原有的 `scaleType="centerCrop"` 或类似属性，适配即可。
