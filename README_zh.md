# TermuC

[![release](https://img.shields.io/github/release/RainbowC0/TermuC.svg)](https://github.com/RainbowC0/TermuC/releases/) [![license](https://img.shields.io/github/license/RainbowC0/TermuC.svg)](https://github.com/RainbowC0/TermuC/blob/master/LICENSE.md) ![CI](https://github.com/RainbowC0/TermuC/actions/workflows/build-debug.yml/badge.svg?event=push)

TermuC 是一个简单的 C/C++ IDE，采用 Termux 作为后台。项目基于 [MrIkso/CodeEditor](//github.com/MrIkso/CodeEditor)

[<img src="https://fdroid.gitlab.io/artwork/badge/get-it-on.png"
    alt="Get it on F-Droid"
    height="80">](https://f-droid.org/packages/cn.rbc.termuc)

## 下载

- Artfacts in [Github Actions](//github.com/RainbowC0/TermuC/actions)
- [F-Droid](//f-droid.org/packages/cn.rbc.termuc)

## 截图

![1](fastlane/metadata/android/en-US/images/phoneScreenshots/1.jpg)

## 技术原理

本应用利用 `com.termux.RUN_COMMAND` 调用 Termux 执行编译命令，并利用 `netcat` 运行 `clangd` 语言服务器，通过 TCP Socket 建立持续的 I/O 通道，提供代码诊断和补全功能。

## Python 支持 (pylsp)

`.py` 文件由 [python-lsp-server](https://github.com/python-lsp/python-lsp-server) 提供语言服务，方式与 `clangd` 处理 C/C++ 相同：通过 `netcat` 在 Termux 中启动，端口为所设服务器端口 **+1**（默认 `48456`），两个服务可同时运行。请在 Termux 中安装一次：

```sh
pkg install python
pip install "python-lsp-server[pyflakes,pycodestyle,autopep8,rope]"
# 若 pip 提示 externally-managed-environment：
pip install --break-system-packages "python-lsp-server[pyflakes,pycodestyle,autopep8,rope]"
```

补全、参数提示、代码诊断、跳转定义、光标处符号高亮和格式化 (autopep8/yapf) 均由 `pylsp` 提供；符号重命名需要 `rope`。若未安装 `pylsp` 或其意外退出，Python 文件将自动回退到内置的单词补全。

## 特性

- [x] 代码高亮
- [x] 自动补全
- [x] 格式化
- [x] 代码诊断
- [x] 编译选项
- [x] 暗主题
- [x] 调试
- [x] 项目管理
- [x] 代码操作
- [x] 语义高亮
- [x] 跳转定义
- [x] 符号重命名
- [ ] 工作空间

## Wiki

- [*初始化*(很重要)](//github.com/RainbowC0/TermuC/wiki/Setup)
- [使用方法](//github.com/RainbowC0/TermuC/wiki/Usage)
