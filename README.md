# Copy Selection Reference

在 WebStorm 和 IntelliJ IDEA 编辑器中选中一段代码，右键选择 **Copy Selection Reference**，即可复制文件的绝对路径和起止行号。剪贴板里的格式为 `@/path/to/file.ts#L103-107`，选中单行时为 `@/path/to/file.ts#L103`。

## 安装与快捷键

1. 从 [GitHub Releases](https://github.com/isamoye/jetbrains-copy-selection-reference/releases) 下载插件 ZIP。
2. 在 IDE 打开 **Settings → Plugins → 齿轮 → Install Plugin from Disk…**，选择 ZIP。IDE 提示时重启。
3. macOS 默认快捷键是 `Control + Option + Command + C`。在 **Settings → Keymap** 搜索 **Copy Selection Reference** 可以自行绑定快捷键。

插件依赖 JetBrains 的通用编辑器平台，安装包要求 2024.3（构建号 243）或更新版本。

## 构建与测试

使用 JDK 21。在项目目录运行下面的命令，安装包生成在 `build/distributions/`。

```bash
./gradlew test buildPlugin
```

Windows 用 `gradlew.bat test buildPlugin`。
