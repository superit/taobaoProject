# 主题异常崩溃修复需求规格说明书 (PRD - Theme Crash Fix)

## 1. 概述
在仿淘宝 App 的开发与运行过程中，发生了由于 Android 样式继承错误导致应用在启动时发生崩溃的问题（`java.lang.IllegalStateException: You need to use a Theme.AppCompat theme (or descendant) with this activity`）。本需求规格说明书旨在明确修复该崩溃问题的具体配置需求。

---

## 2. 问题分析与设计方案
- **异常原因**: `SplashActivity` 继承了 `AppCompatActivity`，而在 `themes.xml` 中将自定义的主题名字命名为 `Theme.MaterialComponents.Light.NoActionBar` 且其 `parent` 也设定为 `Theme.MaterialComponents.Light.NoActionBar`，这在编译/运行时形成了自循环引用。这导致系统在解析该自定义主题时无法追踪并继承库底层的 `Theme.AppCompat`，因而触发了崩溃。
- **解决方案**:
  1. 重构 `themes.xml` 中的主题结构：
     - 将应用的基础主题命名修改为 `Theme.TaobaoApp`，继承官方成熟的 `Theme.MaterialComponents.Light.NoActionBar`。
     - 将欢迎界面专属主题命名为 `Theme.TaobaoApp.FullScreen`，继承 `Theme.TaobaoApp`。
  2. 同步更新 `AndroidManifest.xml` 中对应的引用：
     - `<application>` 节点的主题改为 `@style/Theme.TaobaoApp`。
     - `<activity android:name=".SplashActivity">` 节点的主题改为 `@style/Theme.TaobaoApp.FullScreen`。

---

## 3. 具体修改需求

### 3.1 资源文件 `themes.xml` 修改
- **文件路径**: `TaobaoApp/app/src/main/res/values/themes.xml`
- **修改内容**:
  ```xml
  <?xml version="1.0" encoding="utf-8"?>
  <resources>
      <!-- 基础应用主题 -->
      <style name="Theme.TaobaoApp" parent="Theme.MaterialComponents.Light.NoActionBar">
          <item name="colorPrimary">@color/colorPrimary</item>
          <item name="colorPrimaryDark">@color/colorPrimaryDark</item>
          <item name="colorAccent">@color/colorAccent</item>
          <item name="android:statusBarColor">@color/colorPrimaryDark</item>
      </style>

      <!-- 欢迎界面全屏主题 -->
      <style name="Theme.TaobaoApp.FullScreen" parent="Theme.TaobaoApp">
          <item name="android:windowFullscreen">true</item>
          <item name="android:windowContentOverlay">@null</item>
      </style>
  </resources>
  ```

### 3.2 配置文件 `AndroidManifest.xml` 修改
- **文件路径**: `TaobaoApp/app/src/main/AndroidManifest.xml`
- **修改内容**:
  - 更新全局 `<application>` 的 `android:theme` 属性为 `@style/Theme.TaobaoApp`。
  - 更新 `<activity android:name="com.taobao.mockapp.SplashActivity">` 的 `android:theme` 属性为 `@style/Theme.TaobaoApp.FullScreen`。

---

## 4. 验证要求与步骤
1. **本地编译验证**: 在 `TaobaoApp` 目录中，执行本地编译：
   ```bash
   ./gradlew assembleDebug
   ```
   验证项目能够顺利编译且不会报告找不到资源或主题的错误。
2. **运行验证**: 将 APK 部署至目标 Android 设备或模拟器，打开应用，验证 `SplashActivity` 能够顺利加载而不再发生闪退，并在展示 3 秒后正常切换至主页。
