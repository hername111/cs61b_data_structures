# lab03 —— 冒险游戏与谜题调试

## 任务概览

在冒险游戏中修复多个 bug，并解决一个需要异常断点的谜题。

## 需要完成的文件

### 1. `src/adventure/BeeCountingStage.java` —— 修复 Bug
- **Bug 1**：`sumInput()` 方法中循环条件 `i <= this.input.size()` 应改为 `i < this.input.size()`（越界）
- **Bug 2**：`this.input` 从未初始化，调用 `this.input.size()` 会抛出 NullPointerException

### 2. `src/adventure/PalindromeStage.java` —— 修复 Bug
- **Bug**：`digitsToIntList()` 中 `s.charAt(i)` 应改为 `s.charAt(i - 1)`（索引偏移错误）

### 3. `src/adventure/SpeciesListStage.java` —— 修复 Bug
- **Bug**：`arraySimilarity()` 返回类型为 `int`，但需要 double 精度（整数除法导致精度丢失）

### 4. `src/puzzle/answer.txt`
- 将文件中的占位符替换为通过异常断点调试找到的正确 `guessThis` 值
- 提示：在 `Puzzle` 类中设置**异常断点**来捕获运行时异常

## 如何测试

```text
右键 tests/adventure/AdventureGameTests.java → Run
右键 tests/puzzle/PuzzleTest.java → Run
```

## 学习目标

- 修复常见的 Java bug（越界、空指针、类型精度）
- 使用异常断点
- 理解测试数据的输入输出格式
