# Copy Selection Reference

在 WebStorm 和 IntelliJ IDEA 编辑器中选中一段代码，右键选择 **Copy Selection Reference**，即可复制文件路径和起止行号。选中单行时，行号部分为 `#L103`。

## 路径格式

打开 **Settings → Tools → Copy Selection Reference**。

- 默认使用绝对路径，输出如 `@/Users/me/project/src/file.ts#L103-107`。
- 勾选 **Use paths relative to the project root** 后，输出如 `@src/file.ts#L103-107`。项目外的文件仍使用绝对路径。

设置应用于当前 IDE 的所有项目，每次复制都以当前项目的根目录计算相对路径。

## 安装与快捷键

1. 从 [GitHub Releases](https://github.com/isamoye/jetbrains-copy-selection-reference/releases) 下载插件 ZIP。
2. 在 IDE 打开 **Settings → Plugins → 齿轮 → Install Plugin from Disk…**，选择 ZIP。IDE 提示时重启。
3. macOS 默认快捷键是 `Control + Option + Command + C`。在 **Settings → Keymap** 搜索 **Copy Selection Reference** 可以自行绑定快捷键。

插件依赖 JetBrains 的通用编辑器平台，安装包要求 2024.3（构建号 243）或更新版本。

## 更新

当前安装包通过 GitHub Releases 提供，可以下载新版 ZIP 并从磁盘覆盖安装。JetBrains IDE 从磁盘安装时可能提示尚未配置更新来源。

如果要在 IDE 内检查更新，可以在 **Settings → Plugins → 齿轮 → Manage Plugin Repositories** 添加可访问的 `updatePlugins.xml`，再在插件详情 **Additional Info → Updates from** 选择该仓库。自定义仓库和安装包都需要允许 IDE 访问。私有 GitHub Release 需要另外提供认证或可访问的下载地址。[JetBrains 自定义插件仓库文档](https://plugins.jetbrains.com/docs/intellij/custom-plugin-repository.html)

## 构建与测试

使用 JDK 21。在项目目录运行下面的命令，安装包生成在 `build/distributions/`。

```bash
./gradlew test buildPlugin
```

Windows 用 `gradlew.bat test buildPlugin`。
