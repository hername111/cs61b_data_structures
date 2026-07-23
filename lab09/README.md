# lab09 —— 生命游戏 (Conway's Game of Life)

## 任务概览

实现康威生命游戏的核心逻辑，包括演化规则、存档和读档功能。

## 需要完成的文件

### `src/gameoflife/GameOfLife.java`

实现以下 3 个方法：

| 方法 | 说明 |
|------|------|
| `nextGeneration(TETile[][] tiles)` | 根据康威规则计算下一代状态 |
| `saveBoard()` | 将当前棋盘保存到 `src/save.txt` |
| `loadBoard(String filename)` | 从文件加载棋盘状态 |

### 康威生命游戏四条规则

1. 活细胞周围活邻居少于 2 个 → 死亡（人口不足）
2. 活细胞周围有 2 或 3 个活邻居 → 存活到下一代
3. 活细胞周围活邻居超过 3 个 → 死亡（过度拥挤）
4. 死细胞周围恰好有 3 个活邻居 → 变为活细胞（繁殖）

### 文件格式说明

**saveBoard**：
- 第一行：宽度 + 空格 + 高度 + 换行
- 后续每行：用 0（NOTHING）和 1（CELL）表示棋盘，每行以换行结尾

**loadBoard**：
- 读取第一行获取宽度和高度
- 读取后续行还原棋盘，注意需要翻转和转置（参考已有的 `flip()` 和 `transpose()` 方法）

`FileUtils` 提供了文件读写的辅助方法。

## 如何测试

```text
右键 tests/GameOfLifeTests.java → Run
```

## 通过标准

- 所有测试通过
- 可视化运行：`main` 方法可直接运行查看演化效果
- 按空格键暂停/继续，按 S 键存档
