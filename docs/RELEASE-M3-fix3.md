# v1.1.7-m3-fix3 (预发布 / pre-release)

基于 fix2，移除项目主页及工具页面上的上游募捐入口、专用付款码资源和不再使用的源码备份；保留原作者署名、项目链接、致谢、GPL-3.0 许可证和其他工具功能。保留原先的设备重启后检查功能状态提示。未改变 Android 17 IMS 兼容实现。

## Test matrix / 真实验证范围

| Device | Codename | OS / SDK | Build | Security patch |
| :--- | :--- | :--- | :--- | :--- |
| Google Pixel 10 Pro | blazer | Android 17 / API 37 | CP4A.261205.008.B3 | 2026-12-05 |

上表是 fix2 真机验证环境：安装/冷启动、同签名升级、Shizuku 授权保留、三项 instrumentation 注册、配置只读回显两次成功（82ms、12ms），五项模拟释放接口测试通过。其他设备、系统版本及全部 IMS/基带写入尚未逐项验证。

## Build notes

| Item | Verified configuration |
| :--- | :--- |
| Upstream baseline | `2f81303e4828a3d88bbc8d17dd854cd10c5ebbd2` |
| Version | `1.1.7-m3-fix3` (versionCode 11) |
| Toolchain | JDK 21, Gradle 8.13, AGP 8.2.0, compile SDK 34 |
| Application ID | `com.example.pixeltoolbox.m3` |
| Signature | APK v2, local debug signing, same signer as fix2 |
| fix3 verification | 49 build tasks successful; static checks found no donation component, dedicated QR resources or original QR binaries |

fix3 未重新安装手机或执行注入；它是同包名同证书的测试升级版。APK 使用本地 debug 签名，不是官方生产发布。注入可能短暂影响连接/通话，请自主选择功能，勿盲目还原配置。

**APK SHA-256**: `be956a8bc84328c45f5e8fcdeae6204c4960a4e16f487fd45e9e02c8b5d227c2`

源代码与 APK 对应版本一致；保留上游 Pixel Toolbox GPL-3.0 许可与作者版权。
