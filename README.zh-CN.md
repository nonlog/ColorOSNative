# ColorOS Native

[English](README.md)

面向 ColorOS 17 的原生 Android 17 Material 3 Expressive UI 还原与全系统字体排印引擎，基于现代 Xposed（`libxposed` API 102）构建。

## 功能特性

### 状态栏
- **堆叠式双 SIM 卡信号**：紧凑的 Android 17 双行堆叠移动信号条，并在双卡并行设备上支持响应式 `isStackableMode` 覆写。
- **网络制式位置与矢量图标**：可选将 `5G` / `LTE` 置于信号图标左侧，并使用清晰的矢量网络指示符（或隔离的圆角无衬线字体渲染），不受自定义系统字体影响。
- **原生状态栏图标与图标包**：内置 Android 17 矢量图标，涵盖 Wi-Fi、蓝牙、勿扰模式、闹钟和耳机电池，并支持实时导入 `.apk` / `.zip` 图标包。
- **胶囊式电池**：Android 17 横向电池胶囊，内嵌电量百分比，并具备感知相邻元素的光学间距。
- **实时更新**：Android 17 状态栏持续活动胶囊，适用于通话、录屏以及提升为持续显示的通知，支持纯原生或智能流体云回退模式。
- **单色通知图标**：带 Material 色调的状态栏小图标。

### 快捷设置与通知
- **Android 17 快捷设置**：基于 Compose 的快捷设置面板，具备硬件磨砂背景模糊、120 Hz 惯性滑动，以及可展开的 Internet、蓝牙、音频输出、模式、手电筒和隐私内联详情面板。
- **Material 3 Expressive 通知卡片**：在通知栏、扁平非堆叠锁屏列表和 Heads-Up 横幅中提供 `28dp` / `4dp` 分组衔接通知卡片，支持磁吸式滑动清除、M3 操作胶囊和动态溢出 `NotificationShelf`。
- **原生锁屏媒体与波形进度条**：锁屏上的原生 Android 17 Compose 媒体播放器，可选动态波浪形进度条，并支持多音源左右切换。
- **通知渠道面板与气泡**：原生 Android 长按通知渠道控制，以及系统框架会话气泡支持。

### 系统交互与充电
- **返回手势胶囊**：Android 17 Material 3 Expressive 悬浮边缘返回手势箭头和到达阈值时的触感反馈，且不干扰 OEM 导航的最终提交。
- **音量对话框、电源菜单与浮层**：原生 Android 悬浮音量对话框（带缩放控制与 QS 自动隐藏）、`GlobalActions` 电源面板、左下角剪贴板预览浮层、`FloatingToolbar` 文本选择菜单、`ChooserActivity` 分享面板，以及原生输入法切换器。
- **设置动态取色**：在设置以及系统蓝牙/权限面板中保留 Material You 动态 Monet 配色。
- **充电反馈**：原生有线充电表面涟漪动画与充电提示音。

### 系统字体
- **统一或分槽位字体替换**：使用单个全字库或可变字体（最大 256 MB）同时替换中文与拉丁字体，也可分别配置中文、拉丁、等宽和 Emoji 槽位。
- **抑制 OEM 字体劫持**：阻止 ColorOS 强制字体覆盖和伪粗体字重合成，同时保留原生回退链。
- **隔离命名空间与系统挂载**：可选为隔离的 WebView/浏览器进程绑定挂载 `fonts.xml`，同步 KernelSU / Magisk `/system/fonts` 叠加层，并支持原生 `libcoloros_font_bridge.so` 运行时。

## 环境要求与 LSPosed 作用域

- **系统**：ColorOS 17（Android 17，`arm64-v8a`）
- **框架**：Root（KernelSU / Magisk）+ 支持 `libxposed` API 102 的 LSPosed
- **推荐作用域**：
  - `android`（系统框架）
  - `com.android.systemui`（系统界面）
  - `com.android.settings`（设置）
  - `com.oplus.wirelesssettings`（无线设置）
  - `com.android.intentresolver`（分享面板）

## 构建

本地构建的 Release APK 未签名。只有 `main` 分支的 CI 会签署 `ColorOSNative-release-apk`，正式签名证书的 SHA-256 指纹为 `996462305ace4be3de7551d522fa3cfd72a0bf2ae9d0c85a1aed529a70fb0a02`。

```bash
./gradlew :app:assembleRelease
```

需要 JDK 17 和 Android SDK 37。当 Android SDK 目录中存在 Android NDK 与 CMake 时，会自动为 `arm64-v8a` 编译原生字体桥接库（`libcoloros_font_bridge.so`）。

### KernelSU / Magisk RRO 配套模块

`ksu-rro/` 包含静态运行时资源叠加层（`oplus`、`com.android.settings`、`com.oplus.wirelesssettings`），打包为 KernelSU / Magisk 配套模块，用于系统 Material You 调色板以及浮动工具栏/Toast 样式：

```powershell
# Windows
./ksu-rro/build-ksu-rro.ps1
```

```bash
# Linux / macOS / CI
./ksu-rro/build-ksu-rro.sh
```

构建生成的模块归档输出到 `ksu-rro/dist/ColorOSNative-RRO-*.zip`。

## 致谢

感谢以下开源项目提供的思路与灵感：

- [ONextBox](https://github.com/MiToverG422/ONextBox)
- [coloros-mod](https://github.com/rikumi/coloros-mod)
- [Amalor](https://github.com/AcardiaX/Amalor)

## 许可证

基于 [GNU General Public License v3.0](https://www.gnu.org/licenses/gpl-3.0.html) 发布。
