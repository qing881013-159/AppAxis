# AppAxis · 应用轴

[![Android](https://img.shields.io/badge/Android-9%2B-3DDC84?logo=android&logoColor=white)](#运行要求)
[![License](https://img.shields.io/badge/License-AGPL--3.0-8B5CF6)](#许可证)

基于 [MaaFramework](https://github.com/MaaXYZ/MaaFramework) 的通用 Android 应用自动化工具：**把任意已安装应用当作目标**，用截图裁剪生成模板，再编排“识别模板并点击 / 等待 / 滑动”步骤。手机优先；沿用 MaaFwApp 外壳的虚拟屏、Shizuku 提权、任务编辑器与运行管线。

<sub>它是 StarRailAxis 的通用化分支：去掉游戏专用目标、启动资源和美术素材，把目标改成任意已安装应用。桌面端暂不在此仓库。</sub>

## 功能（当前 MVP）

- **目标应用选择**：首页选择默认目标；任务编辑页可以为单个任务换目标
- **虚拟屏预览**：在后台虚拟屏里启动目标应用，可虚拟屏/全屏预览
- **截图裁剪**：在当前虚拟屏画面上框选区域，保存为模板图片
- **任务步骤**：识别模板并点击（带阈值）、等待、录制滑动（归一化坐标）
- **我的任务**：保存、运行、重命名、删除；任务数据在 `user_task/data.json`
- **虚拟屏预览与触摸**：Shizuku 或 root 驱动；沿用 MaaFwApp 的特权服务
- 自动任务页保留“我的任务”入口；第一版没有内置 PI 任务

## 运行要求

- Android 9（API 28）及以上，arm64 设备
- 已启动并授权 Shizuku（或 root）
- 目标应用有启动入口（桌面能打开的应用）
- 首次运行按提示授予通知、电池白名单等权限

> 第一版的目标选择器只列出**带启动入口**的已安装应用。无桌面图标的应用、系统应用等暂不能在选择器里出现。

## 构建

需要：

- JDK 17
- Android SDK 37 平台与 build-tools
- MaaFramework Android 产物：`python scripts/setup_maa_framework.py`
- arm64 预编译 native：`libbridge.so`、`liblauncher.so`、`libagentexec.so`、`libc++_shared.so`
- 在 arm64 主机上，x86_64 的 AAPT2/AIDL 通过 QEMU shim 运行

```bash
./gradlew :app:assembleDebug \
  -Pandroid.aapt2FromMavenOverride=/path/to/aapt2
```

`local.properties` 需要：

```properties
sdk.dir=/path/to/android-sdk
build.debugAbi=arm64-v8a
pi.profile=/absolute/path/to/app-axis/pi-profile.yaml
build.versionName=0.1.0
```

`pi-profile.yaml` 指向仓库根的 `pi/` 极简 Project Interface（只负责序列化 MaaFramework 的公共资源，不含游戏任务）。更详细的资源接入规则见 [INTEGRATION.md](INTEGRATION.md)。

## 使用

1. 启动 App，完成 Shizuku 授权与首次权限引导。
2. 首页「目标应用」点「选择目标应用」，选一个已安装应用。
3. 进入「编辑」，新建任务，确认目标应用；点「启动虚拟屏」。
4. 虚拟屏出现后点「截图裁剪」，在截图上拖拽选区、填写模板名保存，会自动添加一个“识别模板并点击”步骤。
5. 可以添加「等待」，或在全屏预览里打开「录制滑动」拖出滑动步骤。
6. 点「运行任务」执行；在「自动任务 → 我的任务」或「编辑」页可以管理任务。
7. 如果应用不是游戏，很多界面只是普通按钮；模板尽量选有纹理、稳定的区域。

## 已知限制

- 只能选择带启动入口的应用；应用是否能在虚拟屏中正常运行取决于它自身（部分应用会检测虚拟屏或阻止截屏）。
- 带 `FLAG_SECURE` 的页面截图会黑屏/失败；系统级输入和某些受保护界面不能自动化。
- 不同 ROM 的虚拟屏、Shizuku、后台保活行为有差异。
- 步骤支持模板条件（与、或、非、与非、或非）和坐标录入。可选的视觉 API 会在确认后发送当前虚拟屏截图；支持预览、保存或执行本轮，不提供无人值守循环。详见[任务编辑器](docs/editor.md)。
- 任务编辑器的目标是“包名”级别，不处理多 Activity 或应用内不同窗口；应用启动后的页面需靠等待和模板步骤。
- 只支持 Android；桌面端以后再考虑。

## 工程结构

```text
app/                 Android 应用（MaaFwApp 外壳、任务编辑、用户任务、特权服务）
desktop/             （本仓库暂不包含）
hidden-api/          Android 隐藏 API 桥接
pi/                  极简 Project Interface（公共资源占位，无内置任务）
pi-profile.yaml      应用身份与资源打包配方
semi-icons/          Semi Design 图标模块
scripts/             构建辅助脚本
docs/                设计文档
```

## 许可证与声明

代码以 **AGPL-3.0** 发布，见 [LICENSE](LICENSE)。本仓库从 StarRailAxis / MaaFwApp（AGPL-3.0）的 Android 外壳演化而来。主要第三方：

- MaaFwApp、StarRailAxis、MaaMeow：AGPL-3.0
- MaaFramework / maafw：LGPL-3.0（[LICENSE-LGPL-3.0.md](LICENSE-LGPL-3.0.md)、[LICENSE-GPL-3.0.md](LICENSE-GPL-3.0.md)）
- scrcpy、Shizuku：Apache-2.0（[LICENSE-APACHE-2.0](LICENSE-APACHE-2.0)）
- 其他见 [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md)

应用图标与启动图为本项目原创素材，不含米哈游游戏美术素材。

## 名称

`AppAxis` = App + Axis，中文副标题「应用轴」。Axis 保留自项目原有命名方式，表示把应用的操作编排成一条可重复执行的“轴”。

非官方项目；请遵守目标应用的用户协议与所在地法律。自动化操作可能违反部分应用的条款，使用风险由使用者自行承担。
