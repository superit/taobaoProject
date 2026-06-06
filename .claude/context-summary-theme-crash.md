## 项目上下文摘要（主题崩溃问题修复）
生成时间：2026-06-06 15:05:00

### 1. 相似实现分析
- **实现1**: `e:/CursorProjects/TaoBaoProject/TaobaoApp/app/src/main/res/values/themes.xml`
  - 模式：使用 XML 声明应用程序的主题和样式。
  - 问题：在 themes.xml 中，自定义的主题 `Theme.MaterialComponents.Light.NoActionBar` 的父主题 (parent) 也是 `Theme.MaterialComponents.Light.NoActionBar`，这导致了自继承和循环，使得它在运行时无法正确识别为官方库中的 `Theme.AppCompat` 派生主题，导致 `SplashActivity` 在调用 `setContentView` 时发生崩溃。
  - 需注意：在定义自定义主题时，自定义主题的 name 不应与官方库主题重名，且 parent 属性应当正确指向官方库的主题名以实现继承。

### 2. 项目约定
- **命名约定**: 所有的 Activity 继承了 `AppCompatActivity`。自定义的主题应采用符合应用本身的命名格式（例如 `Theme.TaobaoApp` 及其子主题）。
- **文件组织**:
  - `AndroidManifest.xml` 位于 `TaobaoApp/app/src/main/AndroidManifest.xml`
  - 资源文件位于 `TaobaoApp/app/src/main/res/values/themes.xml`
- **代码风格**: UTF-8 无 BOM 编码，标准 Android 资源文件格式。

### 3. 可复用组件清单
- `e:/CursorProjects/TaoBaoProject/TaobaoApp/app/src/main/res/values/themes.xml` 中定义的样式配置和颜色属性。

### 4. 测试策略
- **测试模式**: 本地编译并运行 Android App，验证 SplashActivity 启动时是否还会崩溃。
- **覆盖要求**: 编译通过、欢迎页 (SplashActivity) 能够正常展示，并在 3 秒后成功跳转到 MainActivity。

### 5. 依赖和集成点
- **外部依赖**: `androidx.appcompat:appcompat:1.6.1` 和 `com.google.android.material:material:1.9.0`
- **内部依赖**: Android 运行时通过 `AndroidManifest.xml` 中指定的主题来加载各个 Activity 的上下文风格。
- **集成方式**: 在 `AndroidManifest.xml` 中指定自定义的应用主题和全屏主题。

### 6. 技术选型理由
- **为什么用这个方案**: 继承 `Theme.MaterialComponents.Light.NoActionBar` 保证了应用拥有符合 Material 设计的无 Action Bar 基础样式，同时符合 `AppCompatActivity` 所要求的 AppCompat 派生主题特性。通过将其改名为 `Theme.TaobaoApp`，消除了与系统或库内置主题的命名冲突和自继承循环，完美解决崩溃问题。

### 7. 关键风险点
- **编译/运行兼容性**: 修改主题命名后需同步更新 `AndroidManifest.xml` 中的所有主题引用，否则会导致找不到主题资源错误。
