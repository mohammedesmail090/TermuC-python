# TermuC

[![release](https://img.shields.io/github/release/RainbowC0/TermuC.svg)](https://github.com/RainbowC0/TermuC/releases/) [![license](https://img.shields.io/github/license/RainbowC0/TermuC.svg)](https://github.com/RainbowC0/TermuC/blob/master/LICENSE.md) ![CI](https://github.com/RainbowC0/TermuC/actions/workflows/build-debug.yml/badge.svg?event=push)

[中文 README](./README_zh.md)

TermuC is a simple C/C++ IDE backed on Termux. Based on [MrIkso/CodeEditor](//github.com/MrIkso/CodeEditor)

[<img src="https://fdroid.gitlab.io/artwork/badge/get-it-on.png"
    alt="Get it on F-Droid"
    height="80">](https://f-droid.org/packages/cn.rbc.termuc)

## Download

- Artifacts in [Github Actions](//github.com/RainbowC0/TermuC/actions)
- [F-Droid](//f-droid.org/packages/cn.rbc.termuc)

## Screenshot

![1](fastlane/metadata/android/en-US/images/phoneScreenshots/1.jpg)

## Technology

This app uses `com.termux.RUN_COMMAND` to call Termux to run command, and run `clangd` language server with `netcat`, which builds an insistent I/O channel, offering functions as diagnosing and compilation.

## Python support (pylsp)

`.py` files are served by the [python-lsp-server](https://github.com/python-lsp/python-lsp-server) the same way C/C++ files are served by `clangd`: it is started in Termux through `netcat` on **port + 1** of the configured server port (default `48456`), so both servers can run at the same time. Install it in Termux once:

```sh
pkg install python
pip install "python-lsp-server[pyflakes,pycodestyle,autopep8,rope]"
# if pip refuses (externally-managed-environment):
pip install --break-system-packages "python-lsp-server[pyflakes,pycodestyle,autopep8,rope]"
```

Completion, signature help, diagnostics, goto definition, highlighting of the symbol under the cursor and formatting (autopep8/yapf) come from `pylsp`; symbol renaming needs the `rope` extra. If `pylsp` is not installed or stops, the built-in word completion is used for Python files again.

## Features

- [x] Highlighting
- [x] Autocompletion
- [x] Formatting
- [x] Diagnosing
- [x] Compile flags
- [x] Dark mode
- [x] Debugging
- [x] Project management
- [x] Code action
- [x] Semantic highlighting
- [x] Goto definition
- [x] Symbol renaming
- [ ] Workspace

## Wiki

- [*Setup* (Critical)](//github.com/RainbowC0/TermuC/wiki/Setup)
- [Usage](//github.com/RainbowC0/TermuC/wiki/Usage)
