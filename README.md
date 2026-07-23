# CS61B 数据结构 —— 自学笔记

UC Berkeley CS61B Data Structures (Spring 2024) 自学代码仓库。

## 环境要求

- **JDK**：24 或更高版本
- **IDE**：IntelliJ IDEA（推荐，项目已包含 `.iml` 配置文件）
- **依赖库**：
  - `lib/algs4.jar`（Princeton 算法库，根目录共享，已为 13 个模块配置）
  - `hw0b/lib/`（JUnit 5、Google Truth、Guava，仅 hw0b）
- **proj2 额外数据**：project2 需要 NGram CSV 数据文件，需从课程资源下载，放至 `data/ngrams/`

## 项目结构

```
├── hw0b/         作业0b —— Java 基础热身
├── hw2/          作业2  —— 渗透问题 (Percolation)
├── lab01/        实验1  —— 调试入门
├── lab02/        实验2  —— Bomb 调试
├── lab03/        实验3  —— 冒险游戏调试
├── lab04/        实验4  —— Git 练习
├── lab05/        实验5  —— 并查集 (Union-Find)
├── lab06/        实验6  —— 二叉搜索树映射 (BSTMap)
├── lab07/        实验7  —— 红黑树 (LLRB)
├── lab08/        实验8  —— 哈希表 (MyHashMap)
├── lab09/        实验9  —— 生命游戏 (Game of Life)
├── lab10/        实验10 —— 俄罗斯方块 (Tetris)
├── proj0/        项目0  —— 2048 游戏
├── proj1a/       项目1a —— 链表双端队列 (LinkedListDeque61B)
├── proj1b/       项目1b —— 数组双端队列 (ArrayDeque61B)
├── proj1c/       项目1c —— 吉他英雄 (Guitar Hero)
├── proj2a/       项目2a —— NGram 时间序列分析
├── proj2b/       项目2b —— 下义词查询 (k=0)
├── proj2c/       项目2c —— 下义词与祖先查询
├── proj3/        项目3  —— 构建你自己的世界 (BYOW)
```

## 如何使用

### 导入项目

1. 用 IntelliJ IDEA 打开本仓库根目录
2. IDEA 会自动识别各模块的 `.iml` 文件，将 `src/` 设为源代码目录，`tests/` 设为测试目录
3. 各模块的 `lib/` 目录中的 JAR 包会自动加入 classpath

### 运行测试

在 IntelliJ IDEA 中：
- 右键点击 `tests/` 目录 → **Run 'All Tests'** 运行该模块所有测试
- 右键点击单个测试文件 → **Run** 运行特定测试类

### 学习顺序建议

| 阶段 | 内容 | 主题 |
|------|------|------|
| 1 | hw0b, lab01–lab04 | Java 基础、调试技巧、Git |
| 2 | lab05–lab08 | 并查集、BST、红黑树、哈希表 |
| 3 | lab09–lab10 | 综合练习（生命游戏、俄罗斯方块） |
| 4 | proj0 | 2048 游戏逻辑 |
| 5 | proj1a–proj1c | 双端队列与 Karplus-Strong 算法 |
| 6 | proj2a–proj2c | NGram 数据分析与图算法 |
| 7 | proj3 | 开放项目：构建交互式世界 |

每个子目录内有详细的 `README.md` 说明具体任务和测试方法。
