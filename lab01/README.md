# lab01 —— 调试入门

## 任务概览

学习使用 IntelliJ IDEA 的调试器（Debugger）来找到并修复代码中的 bug。

## 需要完成的文件

### `src/Arithmetic.java`

文件中 `sum()` 方法存在一个**故意植入的 bug**：

- `product()` 方法正确返回 `a * b`
- `sum()` 方法**错误地**也返回了 `a * b`（应该是 `a + b`）

**你的任务**：使用断点调试发现这个 bug，然后将 `sum()` 方法修复为正确的加法。

## 如何测试

```text
右键 tests/ArithmeticTest.java → Run
```

- 修复前：`testSum` 失败，`testProduct` 通过
- 修复后：两个测试都应通过

## 学习目标

- 学会设置断点
- 学会单步执行（Step Over / Step Into）
- 学会观察变量值
