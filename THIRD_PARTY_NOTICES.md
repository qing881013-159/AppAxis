# 第三方代码与组件声明

AppAxis 以 **AGPL-3.0** 许可证发布（见根目录 `LICENSE`）。本仓库包含或依赖以下第三方项目，它们继续按各自的原始许可证分发。

## StarRailAxis

- 项目地址：<https://github.com/qing881013-159/StarRailAxis>
- 许可证：AGPL-3.0
- 关系：AppAxis 从 StarRailAxis 的 Android 外壳与用户任务编辑器演化而来，去掉了星铁专用目标和游戏任务；本仓库是通用化分支。

## MaaFwApp

- 项目地址：<https://github.com/Aliothmoon/MaaFwApp>
- 许可证：AGPL-3.0
- 关系：StarRailAxis 的 Android 外壳来源；AppAxis 继续使用其虚拟屏、Shizuku 提权、任务运行与项目接口外壳。

## MaaMeow

- 项目地址：<https://github.com/Aliothmoon/MAA-Meow>
- 许可证：AGPL-3.0；其中 `third/` 的 scrcpy 衍生代码为 Apache-2.0
- 位置：运行通知/焦点岛、XMSF 网络控制、进程看活、i18n 检查脚本、`third/` 等代码移植自 MaaMeow，并已按 AppAxis 修改。主要目录：
  - `app/src/main/java/com/aliothmoon/maafw/notification/live/`
  - `app/src/main/java/com/aliothmoon/maafw/remote/internal/`
  - `app/src/main/java/com/aliothmoon/maafw/third/`
  - `scripts/check_i18n_strings.py`
- 移植文件已保留“移植自 MaaMeow”等来源说明。

## MaaFramework / maafw

- 项目地址：<https://github.com/MaaXYZ/MaaFramework>
- 许可证：LGPL-3.0（见 `LICENSE-LGPL-3.0.md`，并附 GPL-3.0 文本 `LICENSE-GPL-3.0.md`）
- 使用方式：Android 端通过预编译动态库（`libMaaFramework.so` 等）使用，不修改其源码。对应源码请到上游获取；分发包含其二进制的安装包时请遵守 LGPL-3.0 的声明与可替换要求。

## scrcpy

- 项目地址：<https://github.com/Genymobile/scrcpy>
- 版权：Copyright 2018 Genymobile
- 许可证：Apache-2.0（见 `LICENSE-APACHE-2.0`）
- 位置：`app/src/main/java/com/aliothmoon/maafw/third/`，经 MaaMeow 导入并修改。

## Shizuku

- 项目地址：<https://github.com/RikkaApps/Shizuku>
- 许可证：Apache-2.0（见 `LICENSE-APACHE-2.0`）
- 用途：`app/src/main/assets/shizuku.apk` 随应用分发，未修改。

## Semi Design Icons

- 项目地址：<https://github.com/DouyinFE/semi-design>
- 许可证：MIT
- 用途：`semi-icons` 模块中的图标资源来自 `@douyinfe/semi-icons` / `semi-icons-lab`。

## 说明

AppAxis 的图标与启动图为原创设计；仓库不包含任何游戏官方美术素材。本项目与任何游戏或应用厂商均无关联，非官方项目。
