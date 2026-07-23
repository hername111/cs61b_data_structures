# hw0b —— Java 基础热身

## 任务概览

本作业帮助你复习 Java 基本语法，包括数组、List、Map、类和静态变量。

## 需要完成的文件

### 1. `src/JavaExercises.java`
实现以下 4 个方法：

| 方法 | 说明 |
|------|------|
| `makeDice()` | 返回数组 `[1, 2, 3, 4, 5, 6]` |
| `takeOrder(String customer)` | 根据顾客名字返回点单 |
| `findMinMax(int[] array)` | 返回数组最大值与最小值的差 |
| `hailstoneHelper(int x, List<Integer> list)` | 递归生成冰雹序列 |

### 2. `src/ListExercises.java`
实现以下 4 个方法：

| 方法 | 说明 |
|------|------|
| `sum(List<Integer> L)` | 求列表元素之和 |
| `evens(List<Integer> L)` | 筛选列表中的偶数 |
| `common(List<Integer> L1, List<Integer> L2)` | 找出两个列表的交集 |
| `countOccurrencesOfC(List<String> words, char c)` | 统计字符出现次数 |

### 3. `src/MapExercises.java`
实现以下 3 个方法：

| 方法 | 说明 |
|------|------|
| `letterToNum()` | 创建字母到数字的映射（a→1, b→2, ..., z→26） |
| `squares(List<Integer> nums)` | 创建数字到其平方的映射 |
| `countWords(List<String> words)` | 统计单词出现次数 |

### 4. `src/Dessert.java`（需自行创建）
按照以下规格创建一个 `Dessert` 类：
- 两个**实例变量**：`int flavor` 和 `int price`
- 一个**静态变量**：`int numDesserts`
- 构造函数需同时递增 `numDesserts`
- `printDessert()` 方法：打印 `flavor price numDesserts`（空格分隔）
- `main` 方法：打印 `"I love dessert!"`

对照测试 `tests/DessertTest.java` 确认输出格式。

## 如何测试

在 IntelliJ IDEA 中：

```text
右键 tests/ 目录 → Run 'All Tests'
```

或分别运行：
- `tests/JavaExercisesTest.java`
- `tests/ListExercisesTest.java`
- `tests/MapExercisesTest.java`
- `tests/DessertTest.java`（完成 Dessert 类后，按提示删除第 24 和 60 行的注释保护代码）

## 通过标准

所有测试用例全部通过。
