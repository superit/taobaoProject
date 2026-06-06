# 底部导航栏设计优化与图标重构需求规格说明书 (PRD - Bottom Nav Optimization)

## 1. 概述
在仿淘宝 App 中，当前的底部导航栏界面存在两点设计缺陷：
- **可读性问题**: 未点击的底部菜单项字体的颜色完全看不见或与背景融为一体，导致用户无法辨识未选中的 Tab。
- **美观度问题**: 图标使用的是极其陈旧的系统自带图标，视觉风格简陋粗糙，与“精致淘宝”的定位极其不协调。

本规格说明书明确了针对以上两个问题的视觉提升与技术修复需求。

---

## 2. 详细优化方案

### 2.1 状态颜色选择器（Color State List）
- **选中状态**: 淘宝经典橙色（Hex: `#FF5000`）。
- **未选中状态**: 精致深灰色（Hex: `#7A7E83`）。
- **技术实现**: 创建颜色选择器，使底部菜单的图标和文字同时引用该选择器。同时，保证未选中项的文字也能永久可见。

### 2.2 图标库重构
引入 5 个符合 Material Design 规范、高保真的现代化矢量图标（Vector Drawable），替代目前系统的旧图标。

- **首页 (淘宝)**: 现代扁平化小木屋图标。
- **微淘**: 圆滑指针的发现指南针图标。
- **消息**: 简约优雅的对话气泡图标。
- **购物车**: 清晰利落的购物篮手推车图标。
- **我的淘宝**: 柔和的个人中心账户头像图标。

---

## 3. 具体修改方案

### 3.1 颜色选择器文件
- **路径**: `TaobaoApp/app/src/main/res/color/selector_bottom_nav.xml`
- **内容**:
  ```xml
  <?xml version="1.0" encoding="utf-8"?>
  <selector xmlns:android="http://schemas.android.com/apk/res/android">
      <item android:state_checked="true" android:color="#FF5000" />
      <item android:color="#7A7E83" />
  </selector>
  ```

### 3.2 布局优化 `activity_main.xml`
- **路径**: `TaobaoApp/app/src/main/res/layout/activity_main.xml`
- **关键修改**:
  - `app:itemIconTint="@color/selector_bottom_nav"`
  - `app:itemTextColor="@color/selector_bottom_nav"`
  - `app:labelVisibilityMode="labeled"`（始终显示菜单文字）
  - 调整底部栏高度为 `60dp`。

---

## 4. 验证计划
- 确保项目通过编译。
- 部署并在屏幕上预览：
  - 未点击时：文字与图标统一显示为雅致的灰色。
  - 点击选中时：文字与图标统一高亮显示为淘宝橙。
  - 整体版面视觉一致，高档且协调。
