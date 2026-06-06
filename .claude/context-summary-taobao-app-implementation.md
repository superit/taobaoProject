## 项目上下文摘要（taobao-app-implementation）
生成时间：2026-06-06 14:40:00

### 1. 相似实现分析
由于本项目为全新开发的“仿淘宝App”项目，工作区中目前仅包含9张设计说明图片（设计1.png 至 设计9.png），因此无现有的相似实现文件。

### 2. 项目约定
- **命名约定**: 
  - Java 类名：大驼峰命名法（例如：MainActivity, GoodsAdapter）
  - Java 变量/方法名：小驼峰命名法（例如：goodsList, getGoodsData()）
  - XML 布局文件名：下划线命名法（例如：activity_main.xml, item_goods.xml）
  - 包名：反向域名，全小写，下划线分隔（例如：com.taobao.mockapp）
- **文件组织**: 
  - Android 客户端：按照业务包或组件化结构划分（活动、碎片、适配器、模型、网络等）
  - 后端服务端：Servlet/Spring Boot 标准目录划分（控制器、模型、服务、资源等）
- **导入顺序**: 标准 Java IDE 自动导入顺序，先导入标准系统包，再导入外部依赖，最后导入项目内部包。
- **代码风格**: 遵循 Standard Java Code Style。使用 UTF-8 无 BOM 编码。所有注释与交互使用简体中文。

### 3. 可复用组件清单
由于是新项目，尚无可复用组件。但在开发中将封装：
- `HttpUtil`：统一的 HTTP 请求工具类
- `SqliteHelper`：统一的本地 SQLite 数据库操作助手类
- `PermissionUtil`：动态权限请求工具类

### 4. 测试策略
- **测试框架**: JUnit 4 / JUnit 5。
- **测试模式**: 
  - 单元测试：针对后端的 API 控制器、服务层进行测试。
  - 功能测试：在本地启动 Tomcat 服务端，部署数据 JSON，利用 HttpClient 或 Android 内部网络组件测试连通性与数据解析。
- **参考文件**: 无（全新开发）。
- **覆盖要求**: 正常登录/注册流程、商品数据拉取与 RecyclerView 展示、购物车 SQLite 增删改查。

### 5. 依赖和集成点
- **外部依赖**: 
  - 客户端：`OkHttp` 或 `HttpURLConnection`（用于网络请求）、`Gson`（解析 JSON）、`RecyclerView` 和 `ConstraintLayout`（界面布局）。
  - 服务端：`Servlet API` 或 `Spring Boot Web`（用于快速提供 HTTP API）、`Jackson/Gson`。
- **内部依赖**: 
  - 客户端通过 HTTP 请求 Tomcat 后端暴露的 JSON API 获取商品列表数据。
  - 购物车使用本地 SQLite 数据库。
- **配置来源**: 
  - 客户端：`AndroidManifest.xml` 中配置权限、网络策略，以及 `gradle` 配置文件。
  - 服务端：Tomcat 的部署配置或 Spring Boot 的 `application.properties`。

### 6. 技术选型理由
- **客户端技术**: Android 原生开发（Java 21）。选择 Java 21 是为了利用现代 Java 特性（如 Record 类、Pattern Matching 等，注意编译兼容性），通过 Gradle 进行构建。
- **后端技术**: Tomcat 后端服务器。为了开发便捷和维护规范，可以使用 Maven 构建一个轻量级的 Spring Boot Web 应用，内嵌 Tomcat，也可打包为 War 包部署在外部 Tomcat。这里优先选择使用内嵌 Tomcat 模式的 Spring Boot，这不仅完全契合“后端用Tomcat服务器”的要求，更能极大地简化本地测试和部署。
- **数据库**: SQLite 客户端本地存储。因为是本地购物车，不需要后端同步，符合设计说明六中“利用SQLite实现本地购物车”的要求。

### 7. 关键风险点
- **Java 21 兼容性**: Android 目前对 Java 21 的完整特性支持有限，但 Gradle Toolchain 支持 JDK 21 进行构建。我们需要在 `build.gradle` 中配置兼容的 Toolchain，并将字节码兼容性设置为 8 或 11/17，如果不需要 Android-specific 限制也可以设置为 21（取决于 compileSdk 版本和 Desugaring 设置）。
- **明文网络请求限制**: Android 9.0（API 28）及以上默认禁止 HTTP 明文请求。我们需要在 `AndroidManifest.xml` 中配置 `networkSecurityConfig` 以允许访问本地 Tomcat（HTTP 协议）。
- **动态权限申请**: 消息 Tab 会触发通讯录获取（设计八、设计九），这在 Android 6.0 以上需要动态申请 `android.permission.READ_CONTACTS`。必须编写相应的权限请求和回调逻辑。
