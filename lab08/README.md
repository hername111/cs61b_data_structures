# lab08 —— 哈希表 (MyHashMap)

## 任务概览

实现一个基于链地址法（Separate Chaining）的哈希表，支持泛型键值对。

## 需要完成的文件

### `src/hashmap/MyHashMap.java`

实现以下方法：

| 步骤 | 方法 | 说明 |
|------|------|------|
| 1 | `createBucket()` | 返回一个新的桶（bucket），默认为 ULLMap |
| 2 | `MyHashMap()` | 构造函数，初始化桶数组 |
| 3 | `put(K key, V value)` | 插入键值对，根据 hash 找到对应桶 |
| 4 | `get(K key)` | 根据键查找值 |
| 5 | `containsKey(K key)` | 判断是否包含某个键 |
| 6 | `size()` | 返回键值对的总数 |
| 7 | `clear()` | 清空所有键值对 |
| 额外 | resize | 当负载因子过高时扩容（可选但推荐） |

**提示**：
- `Map61B<K, V>` 接口定义了所有需要实现的方法
- 参考 `ULLMap.java` 理解桶的实现
- 哈希码通过 `key.hashCode()` 获取
- 使用 `Math.floorMod(hashCode, numBuckets)` 计算桶索引

## 如何测试

```text
右键 tests/hashmap/TestMyHashMap.java → Run
右键 tests/hashmap/TestMyHashMapBuckets.java → Run
右键 tests/hashmap/TestMyHashMapExtra.java → Run
右键 tests/speed/ → Run（性能对比测试）
```

## 通过标准

所有测试通过。负载因子和扩容行为正确。
