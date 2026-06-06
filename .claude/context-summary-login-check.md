## 项目上下文摘要（未登录时添加购物车逻辑修复）
生成时间：2026-06-06 15:42:00

### 1. 相似实现分析
- **实现**: `MyFragment.java` 通过读取 SharedPreferences 键值 `"username"` 来校验是否已登录。
  - 模式：SharedPreferences 检测。
  - 需注意：在 `DetailActivity.java`（添加购物车和立即购买）及 `TaobaoFragment.java`（首页列表中直接加购）中统一加入此逻辑校验。

### 2. 项目约定
- **命名约定**: 共享参数文件为 `"user_info"`，参数键名为 `"username"`。
- **文件组织**: Java 逻辑修改。

### 3. 可复用组件清单
- `LoginActivity.class` 用于跳转。
- `SharedPreferences` 检测机制。

### 4. 测试策略
- 验证当清除登录状态（或者点击退出登录后），再次尝试加购或点击购买时，是否能精准弹出“请先登录账号！”并强行跳转至 `LoginActivity`。

### 5. 技术选型理由
- **为什么用这个方案**: 用户指出未登录状态下允许加购是不合规的。在业务关键分发处加上 SharedPreferences 判断与 Intent 跳转，能够有效在最底层拦截未授权加购。
