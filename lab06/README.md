# lab06 —— 二叉搜索树映射 (BSTMap)

## 任务概览

从头实现一个基于二叉搜索树（BST）的 Map，实现 `Map61B<K, V>` 接口。

## 需要完成的文件

### `src/BSTMap.java`（需自行创建）

创建一个类 `BSTMap<K extends Comparable<K>, V>` 实现 `Map61B<K, V>` 接口。

需要实现以下方法：

| 方法 | 说明 |
|------|------|
| `put(K key, V value)` | 向 BST 中插入键值对 |
| `get(K key)` | 根据键查找值 |
| `containsKey(K key)` | 判断是否包含某个键 |
| `size()` | 返回键值对的数量 |
| `clear()` | 清空所有键值对 |

**提示**：
- 参考 `ULLMap.java`（链表实现）理解接口语义
- 需要设计一个内部 `Node` 类来存储键、值和左右子树引用
- `put` 和 `get` 都应使用递归实现

## 如何测试

```text
右键 tests/TestBSTMap.java → Run
右键 tests/TestBSTMapExtra.java → Run
右键 tests/InsertRandomSpeedTest.java → Run（对比 BSTMap 与 ULLMap 的性能）
```

## 通过标准

- 所有基础测试通过
- `InsertRandomSpeedTest` 中 BSTMap 的性能应远优于 ULLMap
