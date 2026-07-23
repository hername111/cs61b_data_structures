# proj0 —— 2048 游戏

## 任务概览

实现 2048 游戏的核心逻辑，包括空格检测、最大方块检测、移动可能性判断、以及最核心的倾斜（tilt）操作。

## 需要完成的文件

### `src/game2048logic/Model.java`

按以下顺序实现 6 个方法：

| 任务 | 方法 | 说明 |
|------|------|------|
| Task 2 | `emptySpaceExists()` | 判断棋盘上是否存在空格 |
| Task 3 | `maxTileExists()` | 判断是否存在值为 2048 的方块 |
| Task 4 | `atLeastOneMoveExists()` | 判断是否至少存在一个有效移动 |
| Task 5/6/10 | `moveTileUpAsFarAsPossible()` | 将某个方块尽可能向上移动（不合并） |
| Task 7 | `tiltColumn()` | 对单列执行完整的倾斜操作（含合并） |
| Task 8/9 | `tilt(Side side)` | 对整个棋盘向指定方向执行倾斜操作 |

**注意**：
- Task 1 是理解代码结构，不需要写代码
- `tilt()` 是核心方法，需要正确处理移动和合并逻辑
- 合并规则：相邻相同值的方块合并，每列中每个方块每回合只能参与一次合并

## 如何测试

测试按功能分组，逐步验证：

```text
右键 tests/game2048logic/TestEmptySpace.java → Run
右键 tests/game2048logic/TestMaxTileExists.java → Run
右键 tests/game2048logic/TestAtLeastOneMoveExists.java → Run
右键 tests/game2048logic/TestMoveTileUp.java → Run
右键 tests/game2048logic/TestTiltColumn.java → Run
右键 tests/game2048logic/TestTiltMerge.java → Run
右键 tests/game2048logic/TestTiltNoMerge.java → Run
右键 tests/game2048logic/TestUpOnly.java → Run
右键 tests/game2048logic/TestModel.java → Run
右键 tests/game2048logic/TestMultipleMoves.java → Run
右键 tests/game2048logic/TestNbyN.java → Run
```

也可右键 `tests/` 目录一次性运行全部。

## 通过标准

所有测试通过。同时可运行 `Main.java` 试玩 2048 游戏。
