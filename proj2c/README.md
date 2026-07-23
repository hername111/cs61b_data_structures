# proj2c —— 下义词排序与祖先查询 (k≠0)

## 前提条件

需要完成 **proj2a** 和 **proj2b** 的实现。

## 任务概览

在 proj2b 基础上扩展查询功能：

1. **k≠0 的下义词查询**：返回前 k 个最受欢迎的下义词（按 NGram 使用频率排序）
2. **共同祖先查询**：找出两个词的共同祖先（上位词/hypernym）

## 需要完成的文件

### `src/main/AutograderBuddy.java`
更新 `getHyponymsHandler()` 方法以支持：
- k≠0 时按词频排序和取前 k 个
- 祖先查询路径（查找上位词关系）

### 增加测试
测试文件有 TODO 标记需要添加更多测试：
- `tests/TestOneWordKNot0Hyponyms.java`
- `tests/TestCommonAncestors.java`

## 如何测试

```text
右键 tests/TestOneWordKNot0Hyponyms.java → Run
右键 tests/TestCommonAncestors.java → Run
```

## 通过标准

所有测试通过（包括自己添加的）。Web 服务正确响应 k≠0 下义词查询和祖先查询。
