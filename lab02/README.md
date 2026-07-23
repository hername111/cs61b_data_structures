# lab02 —— Bomb 调试

## 任务概览

通过调试器破解三道"密码门"，学习使用条件断点和表达式求值。

## 需要完成的文件

### `src/bomb/BombMain.java`

**重要**：**不要修改** `src/bomb/Bomb.java` 和 `tests/bomb/BombTest.java`！

Bomb 类有三个阶段（phase），每个阶段需要你找到正确的输入密码。你的任务是：

1. **Phase 1**：在 `Bomb.java` 相应位置设置断点，通过单步执行找到 `BombMain` 中 `phase1` 应该填入的正确密码
2. **Phase 2**：使用条件断点，找到满足条件的 IntList
3. **Phase 3**：找到正确的密码字符串

将找到的密码填入 `BombMain.java` 中的对应变量，替换掉 `"Figure this out..."` 等占位符。

## 如何测试

```text
右键 tests/bomb/BombTest.java → Run
```

测试通过哈希校验你的答案是否正确（并非直接比较字符串）。

## 学习目标

- 条件断点：在特定条件满足时才停下来
- 表达式求值：在调试时计算表达式
- 理解程序控制流
