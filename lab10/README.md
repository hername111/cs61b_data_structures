# lab10 —— 俄罗斯方块 (Tetris)

## 任务概览

实现俄罗斯方块的交互逻辑、分数系统和行消除功能。

## 需要完成的文件

### `src/tetris/Tetris.java`

实现以下 5 个功能（均在 TODO 标记处）：

| 功能 | 方法/位置 | 说明 |
|------|-----------|------|
| 键盘交互 | `updateBoard()` | 响应 ← → 移动、↑ 旋转、↓ 加速下落、空格硬降 |
| 分数递增 | `incrementScore(int linesCleared)` | 根据消除行数增加分数 |
| 行消除 | `clearLines(TETile[][] tiles)` | 检测并清除填满的行，支持连锁消除 |
| 游戏主循环 | `runGame()` | 生成方块 → 下落 → 消除 → 计分 → 循环，直到游戏结束 |
| 分数渲染 | `renderScore()` | 使用 StdDraw 在界面显示当前分数 |

**提示**：
- `Movement` 类提供了移动辅助方法
- `Tetromino` 枚举包含了所有方块类型
- `BagRandomizer` 用于随机生成方块
- 参考 `lab09` 中的 `TERenderer` 和 `StdDraw` 用法

## 如何测试

```text
右键运行 Tetris.main() → 在游戏窗口中操作
```

本实验主要以手动交互测试为主。

## 通过标准

- 方块能响应键盘操作
- 满行能正确消除并计分
- 游戏结束条件正确（顶部堆积到极限）
- 分数正确渲染在界面上
