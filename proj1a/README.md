# proj1a —— 链表双端队列 (LinkedListDeque61B)

## 任务概览

从零实现一个基于双向链表的双端队列（Deque），并自行编写测试。

## 需要完成的文件

### 1. `src/LinkedListDeque61B.java`（需自行创建）

实现 `Deque61B<T>` 接口的所有方法：

| 方法 | 说明 |
|------|------|
| `addFirst(T item)` | 在队首添加元素 |
| `addLast(T item)` | 在队尾添加元素 |
| `toList()` | 将队列转换为 List（从队首到队尾） |
| `isEmpty()` | 判断队列是否为空 |
| `size()` | 返回队列中的元素数量 |
| `removeFirst()` | 移除并返回队首元素 |
| `removeLast()` | 移除并返回队尾元素 |
| `get(int index)` | 返回指定索引的元素（迭代实现） |
| `getRecursive(int index)` | 返回指定索引的元素（递归实现） |

**关键要求**：
- 使用**双向链表**（每个节点有 prev 和 next 引用）
- 使用**哨兵节点**（sentinel node）简化边界处理
- `add` 和 `remove` 操作必须是 O(1)
- `get` 和 `getRecursive` 使用两种不同方式实现相同功能

### 2. `tests/LinkedListDeque61BTest.java`（需自行编写测试）

测试文件中的测试方法默认被注释掉了。你需要：
- 取消注释已有测试并确保通过
- 自行新增额外的测试用例，覆盖边界条件和特殊情况

## 如何测试

```text
右键 tests/LinkedListDeque61BTest.java → Run
右键 tests/PreconditionTest.java → Run
```

## 通过标准

- 所有测试通过
- 你自己写的测试覆盖了足够多的场景
- 所有操作满足 O(1) 时间复杂度要求
