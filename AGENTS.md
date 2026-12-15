# AGENTS.md — ColorOSNative

## 1. 项目定位与唯一验收基准

- 本项目（`dev.nonlog.colorosnative`）是面向 ColorOS 17（Android 17，`libxposed API 102`）的轻量级系统原生化模块，推荐作用域为 `system`、`com.android.systemui`、`com.android.settings`。
- UI、毛玻璃模糊、圆角衔接、状态栏排版、手势物理曲线与 120 FPS 帧率的**唯一真实基准**是 `.local/device-testing.md` 中登记的 **Android 17 原生参考真机**，严禁凭想象拼凑颜色或单看目标机截图“差不多就行”。
- 允许将同类开源或已有模块（如 `ONextBox`、`coloros-mod`、`Amalor`、`Material-You-for-ColorOS`、`one.dot.couiexpressive`）作为定位 ColorOS 私有 Hook 点与资源映射的只读参考，但所有接入方案必须在目标 ColorOS 17 真机上跑通并对齐参考真机画面。

## 2. 构建、环境与断连熔断规则

- **仅允许 GitHub Actions CI 构建**：严禁在本地开发机执行 `./gradlew` 编译。每次发版验证须同步递增 `app/build.gradle.kts` 中的 `versionCode` 与 `versionName`，推送后通过 `.github/workflows/ci.yml` 获取 `ColorOSNative-release-apk` 安装测试。
- **严禁使用云端沙盒代跑本地工作**：所有代码读写、反编译核对、Git 与 ADB 操作仅在本地工作站执行。
- **断连与异常立即停机汇报**：一旦本地工作站离线、隧道中断、任一测试机 ADB 掉线、CI 构建失败或触发 `SystemUI` 崩溃 / LSPosed Safe Mode，**立即停止操作并向用户如实汇报**；严禁绕行远程服务器或借用其他设备中转跑跨网 ADB。
- **隐私与 `.local/` 隔离红线**：所有设备序列号、Tailscale/局域网 IP、工作站主机名、本地绝对路径、锁屏测试 PIN 及运行期状态文件只能存放在 `.local/`（已在 `.gitignore` 忽略）中，严禁提交到任何受 Git 跟踪的代码或文档。

## 3. 免中断本地双向沟通与反馈截图协议（针对 Web 端无法中途输出限制）

为解决 Web 会话在连续工具调用与等待 CI 期间无法向聊天框实时汇报、用户只能强行终止会话的问题，Agent 在整个执行周期内**必须维护并轮询 `.local/` 下的双向通道**：

1. **`.local/LIVE_STATUS.md`（Agent 写 → 用户实时查看）**：
   - 在任务启动、根因定位完成、代码提交推送、CI 每 10 秒轮询心跳、APK 安装、双机截图产出、定量检测完成等**每一个节点**立即更新。
   - 顶部固定保留：当前阶段、最后更新时间、当前 CI 状态、最新签收的用户指令/截图回执、双机最新对比截图路径（统一存放在 `.local/captures/`）；下方按时间戳追加简明进展日志。
2. **`.local/INBOX.md`（用户写 → Agent 必读）**：
   - Agent 在**每次关键工具步骤前**以及**等待 CI 的每 10 秒轮询间隙**（可调用 `.local/poll-ci-and-inbox.ps1`）必须检查 `.local/INBOX.md` 中是否存在非 `#` 注释的有效文本。
   - 一旦读到用户输入，立即将 `.local/INBOX.md` 重置回空白注释模板，并在 `.local/LIVE_STATUS.md` 顶部写入 `[已签收 HH:mm:ss] <原话> -> <响应动作>`：
     - **补充要求或提问**：在 `LIVE_STATUS.md` 中直接答复并动态调整后续执行步骤，不中断当前会话；
     - **`汇报` / `status`**：在 `LIVE_STATUS.md` 输出当前完整中间结论并继续执行；
     - **`暂停` / `停` / `回网页`**：安全收尾当前原子步骤（如执行 `cmd battery reset` 或清理临时通知），**主动结束当前工具循环回到网页聊天框回复用户**，无需用户点击网页强行停止按钮。
3. **`.local/feedback/`（用户投递反馈截图文件夹 → Agent 自动读图归档）**：
   - 用户随时可将问题截图或对比参考图直接放入 `.local/feedback/` 根目录（可配合 `.local/INBOX.md` 附言，也可单独放图）。
   - Agent 轮询发现 `.local/feedback/` 根目录存在新图片（`.png` / `.jpg` / `.jpeg` / `.webp`）时，必须立即读取原图逐像素核查，在 `.local/LIVE_STATUS.md` 写入读图结论，并将已处理的图片移入 `.local/feedback/processed/` 归档，防止重复触发且保留完整历史。

## 4. 强制双机同场景并排截图验收（未对比不得报完成）

任何涉及通知卡片、控制中心（QS）、媒体卡片、横幅（Heads-Up）、锁屏、状态栏、流体云避让、模糊或动画的改动，必须完成以下双机真机闭环后才允许汇报“已修复”：

1. **双机同场景构造**：在目标机（ColorOS 17）与参考机（Android 17）上同步构造**完全一致的测试场景**（例如：激活 + 未激活双宽/单格 QS 磁贴、正在播放的媒体卡片、前台常驻服务首卡 + 群组通知 + 普通单条通知、底部 `Silent` 分组与 `NotificationShelf` 折叠条，按需覆盖亮色与暗色模式）。
2. **并排原图落盘 `.local/captures/` 并逐项自检（严禁脑补画面）**：同时拉取双机 `screencap -p` 原图写入 `.local/captures/` 并在 `LIVE_STATUS.md` 登记路径，亲自逐区域比对，严禁只看单机指标或把专辑封面/通知正文误判为背景透底：
   - **底幕与卡片纯净度**：控制中心与通知栏底幕模糊必须彻底打散桌面图标与文字，卡片内部不得透出桌面图标色斑或脏块。
   - **相邻卡片圆角对称咬合**：同一连续列表内（含首张前台常驻服务 FGS 通知与下方通知），首卡必须为“上 `28dp` / 下 `4dp`”，中间卡“上下均 `4dp`”，末卡“上 `4dp` / 下 `28dp`”（间距 `2dp`），严禁出现上一张底边 `28dp` 配下一张顶边 `4dp` 的断裂缺口。
   - **抽屉托盘（`NotificationStackScrim`）与底部折叠架（`NotificationShelf`）**：通知抽屉须贴齐屏幕左右全宽并保持清晰的 Monet 色阶层次；溢出通知须干净收纳进底部胶囊形 `NotificationShelf`，不得直接贴底硬裁切尾卡。
   - **控件细节**：右上角展开胶囊 `( v )` / `( ^ )` 须扁平无残留阴影灰边；未激活与激活 QS 磁贴的外框胶囊/圆角矩形形态及双行主副标题须与参考机一致；`SmartReplyView` 操作芯片须为完整胶囊圆角。
3. **真实交互链路取证**：
   - **冷唤醒锁屏**：息屏后重新亮屏（不预先下拉通知栏），验证首帧即具备 `28dp/4dp` 分组圆角与真实毛玻璃模糊。
   - **群组展开与 `Show less` 收起**：在锁屏与通知栏分别点击群组左上角角标展开、点击右上角 `Show less` 收起，连拍过渡帧确认纯白像素 `pureWhite(>250) == 0` 且无崩溃。
   - **水平侧滑与上下滚动**：侧滑单张卡片过半时，确认仅被拖卡片（位移 `> 20dp`）圆角变为 `28dp`，被动磁吸邻卡保持 `4dp` 连接不断裂。
   - **高优横幅（`IMPORTANCE_HIGH`）**：在浅色/白色前台应用上触发真实弹出横幅，确认非 `#FFFFFF` 纯白、具备 M3 色调毛玻璃与胶囊动作按钮。
   - **流体云状态栏避让**：通过系统时钟秒表/倒计时触发流体云胶囊并配合多条通知，验证左侧图标 `0.95x` 缩放并折叠为原生溢出圆点 `•`、右侧图标 `0.85x` 连续避让不留孤立图标、电池样式不回退为绿底原生图标。
4. **帧率与稳定性量化指标**：
   - 全程核对 `pidof com.android.systemui` 前后一致，且 `logcat -b crash` 零新增异常。
   - 必须在确认 `mWakefulness=Awake`（亮屏交互态，严禁在 15 Hz AOD `Dozing` 态下测帧率）后检查 `dumpsys display`（`renderFrameRate 120.00001`）、`SurfaceFlinger`（`VRI-NotificationShade requestedFrameRate: 120.00 Hz`）与 `dumpsys gfxinfo com.android.systemui framestats`。

## 5. 真机操作安全与现场清理守则

- **无线 ADB 断网禁令**：对通过无线 ADB 连接的测试机，严禁切换或关闭 Wi-Fi、个人热点（SoftAP）、飞行模式或网络接口。触发流体云测试一律使用时钟秒表/倒计时。
- **电量模拟必还原**：凡使用 `cmd battery set ...` 测试 `100%` 电量宽度或充电状态，测试完必须立即执行 `cmd battery reset` 并核对已恢复真实电量。
- **测试脏数据必清理**：测试生成的临时通知（`cmd notification post`）、秒表/倒计时及临时亮暗色切换，在验收结束前必须全部清理还原。
- **ColorOS 17 锁屏解锁方式**：`input text` 与 `wm dismiss-keyguard` 在 ColorOS 17 数字密码页无效；需先确认 `mWakefulness=Awake`，上滑唤出密码键盘后按 `.local/device-testing.md` 中的 PIN 点击对应数字键坐标解锁。

## 6. 跨模块兼容与视觉/性能红线

- **与 `Pixel AOD`（`dev.codex.pixelaod`）零冲突契约**：
  - 严禁 Hook 或修改 `stackScrollerPadding` 与 `getMaxVerticalSpaceForLockScreenNotification`。
  - 严禁在 `PowerManager.isInteractive == false`（息屏 / AOD `Dozing` 态）时对 `NotificationShadeWindowView` 投 `120 Hz` 刷新率票，确保 AOD 维持 15 Hz 低功耗。
- **保留应用原生彩色图标**：严禁把 Google 系应用的彩色通知图标或 `SmartReplyView` / 通知动作按钮上的彩色左侧图标（如 Gmail 的彩色 `M`）染成单色或覆盖清除。
- **零空转与高帧率预算**：
  - 严禁添加后台轮询、每帧跨进程/磁盘读取或在 `NotificationShadeWindowView.dispatchDraw` 与 `onPreDraw` 中重复遍历同一棵视图树。
  - 当 `NotificationStackScrollLayout` 处于隐藏态（`visibility != VISIBLE || alpha <= 0.01f`，如纯展开控制中心）时，必须跳过 `NotificationCards.update`。
  - 严禁对高频重组的 Compose 磁贴绘制函数（如 `LargeStaticTile`、`SmallStaticTile`）做多余的 `deoptimize`。

## 7. 已验证的 ColorOS 17 架构铁律（严禁回退）

1. **先查反编译源码再写反射/Hook**：修改 `SystemUI`、`framework` 或 `app/src/aospPanels/*.smali` 前，必须先核对目标 ROM 反编译出的真实类名、字段类型与方法签名，严禁盲猜。
2. **ColorOS 17 硬件模糊机制（`com.oplus.posteffect.BlurDrawable`）**：
   - ColorOS 17 未设置 `ro.surface_flinger.supports_background_blur`，`WindowManager.isCrossWindowBlurEnabled` 恒为 `false`，AOSP `BackgroundBlurDrawable` 与 `BlurUtils` 在 `VRI-NotificationShade` 上不会产生实际模糊。
   - 必须通过**宿主 `hostView.context.classLoader`**（位于 `SystemUI` `classes3.dex`，不在模块 ClassLoader）加载 `com.oplus.posteffect.BlurDrawable`，并绑定向上传递到父容器（直至 `NotificationStackScrollLayout`）的 `Drawable.Callback`（`postInvalidateOnAnimation`），否则静态锁屏在 `BlurService` 异步回调 `onBlurReady` 交付 `HardwareBuffer` 后不会重绘。
   - **严禁在通知中心（Shade）的通知卡片内二次叠加采样底层桌面的 `BlurDrawable`**：通知中心已有全屏模糊底幕 `ShadeBackdrop` 与 `NotificationStackScrim`，卡片内二次绘制 `BlurDrawable` 会绕过中间遮罩把桌面图标色块直接抠回卡片表面造成色斑；卡片级独立 `BlurDrawable` 仅用于背后无模糊底幕的原始锁屏（Keyguard）与独立弹出横幅（Heads-Up Banner）。
3. **`NotificationBackgroundView` 强转安全**：
   - `NotificationBackgroundView.updateBackgroundRadii()` 与 `setExpandAnimationRunning()` 会将 `((LayerDrawable) mBackground).getDrawable(i)` 直接强转为 `GradientDrawable`。任何挂载到横幅或 `NotificationShelf` 的自定义背景 Drawable **必须继承 `GradientDrawable`**，否则弹出横幅即触发 `ClassCastException` 导致 `SystemUI` 崩溃。
4. **`GroupOverlayContainerView` 非空透明背景与 Kotlin 反射可变参**：
   - `OplusNotificationChildrenContainerOverlayExImpl.updateOverlayClipping()` 会直接调用 `overlayContainer.getBackground().setBounds(...)` 且无空指针检查。消除群组展开/收起闪白时，必须将 `GroupOverlayContainerView` 与 `oplusExpandHeader` 的背景设为 `ColorDrawable(Color.TRANSPARENT)`（严禁设为 `null`）。
   - 用 Kotlin 反射向单参数 Java 方法传 `null`（如清空 `setOverlayMaskDrawer` / `setStackMaskDrawer` / `setAodMaskDrawer`）时，必须写 `method.invoke(target, *arrayOf<Any?>(null))`，严禁写 `method.invoke(target, null)`。
5. **锁屏平铺卡片与屏下指纹（UDFPS）避让**：
   - 严禁把 `KeyguardNotificationStackedRuler` 强行改为 `false`（会导致锁屏第 2..N 张通知被塞进 `NotificationShelf` 消失）；应通过 `LockScreenNotificationEnableSinkingObserver -> false`、`LockScreenNotificationStyleObserver -> 0`、`requestStackedScale -> 1.0f` 及 `TopStackUpdater` / `SinkingStackUpdater`（`NOT_STACK`）实现平铺，并通过 `isNeedNotificationOverlayFingerPrint -> false` 自然避让屏下指纹图标。
6. **启动期静态初始化与局部模糊拦截边界**：
   - 严禁在 `install(loader)` 阶段（`SystemUIApplication.onCreate()` 初始化 `DependencyEx` 之前）对 `NotificationMaterialColorConfig` 执行静态字段读取（`Field.get(null)`），否则会直接把 LSPosed 打进 Safe Mode。
   - 拦截 `ViewBlurProxy` 本地白雾玻璃时必须严格限定在已确认的通知行、`HeadsUpLayout` 与 `GroupOverlayContainerView` 目标上，严禁对无关系统视图做宽泛类名匹配。
