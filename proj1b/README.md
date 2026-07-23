# proj1b —— 数组双端队列 (ArrayDeque61B)

## 任务概览

从零实现一个基于循环数组的双端队列（Deque）。

## 需要完成的文件

### 1. `src/ArrayDeque61B.java`（需自行创建）

实现 `Deque61B<T>` 接口的所有方法：

| 方法 | 说明 |
|------|------|
| `addFirst(T item)` | 在队首添加元素 |
| `addLast(T item)` | 在队尾添加元素 |
| `toList()` | 将队列转换为 List |
| `isEmpty()` | 判断队列是否为空 |
| `size()` | 返回元素数量 |
| `removeFirst()` | 移除并返回队首元素 |
| `removeLast()` | 移除并返回队尾元素 |
| `get(int index)` | 返回指定索引的元素 |
| `getRecursive(int index)` | 返回指定索引的元素（递归） |

**关键要求**：
- 使用**循环数组**（circular array），利用数组的环绕来高效利用空间
- 当数组满时，需要**扩容**（resize）
- 当使用率过低时，需要**缩容**以节省内存
- `nextFirst` 和 `nextLast` 两个指针追踪队首和队尾位置
- 所有操作摊销复杂度为 O(1)

**提示**：
- 注意取模运算（使用 `Math.floorMod` 处理负数索引）
- 缩容的触发条件是使用率低于 25%（典型的时空权衡）

### 2. `tests/ArrayDeque61BTest.java`（需自行编写测试）

测试方法被注释掉了。取消注释并添加额外测试。

## 如何测试

```text
右键 tests/ArrayDeque61BTest.java → Run
右键 tests/ArrayDeque61BPreconditionTest.java → Run
```

## 通过标准

- 所有测试通过
- 循环数组和扩容/缩容逻辑正确
- 没有数组越界错误
