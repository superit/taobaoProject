## 项目上下文摘要（登录页面高仿与美化）
生成时间：2026-06-06 15:44:00

### 1. 相似实现分析
- **实现**: `activity_login.xml` 原为普通输入框和硬板橙色按钮。现根据用户截图，重构为高精度淘宝扁平风：
  - 输入框变更为无框下划线风格。
  - 密码框融入“眼睛”标签和“忘记密码”侧边文字。
  - 登录按钮重构为精美的橙色渐变胶囊按钮。
  - 底部支付宝按钮重构为淡灰色底色与标准支付宝蓝色图标拼接。

### 2. 项目约定
- **命名约定**: 新增 `bg_login_input.xml`、`bg_login_button.xml`、`bg_alipay_button.xml`、`ic_alipay_logo.xml`。
- **文件组织**: 布局在 `res/layout`，背景和图标样式在 `res/drawable`。

### 3. 可复用组件清单
- `ic_launcher_round.png` 圆角 Logo。

### 4. 测试策略
- 验证界面重写后，所有的输入框 ID （`et_username`, `et_password`, `et_sms_code`）与按钮 ID （`btn_get_code`, `btn_login`, `btn_alipay_login`）依然能与 `LoginActivity.java` 正确对应，并处理新绑定的返回键。

### 5. 技术选型理由
- **为什么用这个方案**: 根据用户真实截图进行像素级对照设计，用底边 Peach 细实线代替原有的沉重框线，符合淘宝官方的现代化简雅风格。
