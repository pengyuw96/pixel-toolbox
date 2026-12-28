# v1.1.7-m3-fix2 (预发布 / pre-release)

非官方 Android 17 Material 3 移植，基于上游 Pixel Toolbox v1.1.7 的提交 2f81303e4828a3d88bbc8d17dd854cd10c5ebbd2。

## 修复
- Android 17 Shell 委派释放方法兼容，无参/UID 签名探测及异常保留。
- 修复 M3 独立包名下三项 instrumentation 的完整类名，处理系统拒绝启动时的返回值。
- 通过 getConfigForSubId 读取所选 SIM、解析布尔字段并处理空值。
- 更新 Material 3 布局、动态取色、明暗模式与交互样式。

## 实机验证
Pixel 10 Pro / Android 17 API 37：构建、安装、启动、Shizuku 授权与配置读取成功；未逐项实机验证全部 IMS/基带配置写入。用户应自行确认注入选项。一键注入可能短暂切换飞行模式。此 APK 为本地 debug 签名测试版，应避免作为生产分发方案。不会公开私钥，重签或使用不同签名证书的构建不能直接覆盖同包名安装。

包名：com.example.pixeltoolbox.m3
版本：1.1.7-m3-fix2 (10)

APK SHA-256:
88a82e20638e56a590a9ef221b1d110235c78692f67205dc4c41b10f84a11ff1

上游作者：abc1812645224-alt；许可证：GPL-3.0。源代码在同一 Tag 中。
