# hw2 —— 渗透问题 (Percolation)

## 任务概览

使用并查集（WeightedQuickUnionUF）来解决物理中的渗透问题——判断一个多孔材料中水能否从顶部流到底部。

## 需要完成的文件

### `src/Percolation.java`

实现以下方法：

| 方法 | 说明 |
|------|------|
| `Percolation(int N)` | 构造函数，创建 N×N 网格 |
| `open(int row, int col)` | 打开指定位置的格子 |
| `isOpen(int row, int col)` | 判断格子是否打开 |
| `isFull(int row, int col)` | 判断格子是否充满（与顶部连通） |
| `numberOfOpenSites()` | 返回已打开的格子数 |
| `percolates()` | 判断系统是否渗透（底部与顶部连通） |

**提示**：
- 使用 `WeightedUnionFind`（来自 `algs4.jar`）
- 需要两个虚拟节点：顶部源节点和底部汇节点
- 注意处理"反灌"(backwash)问题——可创建两个 UF 对象，一个带底部虚拟节点用于判断渗透，一个不带用于判断 isFull

### `src/PercolationStats.java`
此类已完整提供，无需修改。用于蒙特卡洛模拟计算渗透阈值。

## 如何测试

```text
右键 tests/PercolationTest.java → Run
```

测试数据文件在 `inputFiles/` 目录中。

## 通过标准

- `PercolationTest` 全部通过
- 可视化程序 `InteractivePercolationVisualizer` 能正常运行
