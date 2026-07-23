# proj2b —— 下义词查询 (Hyponyms, k=0)

## 前提条件

需要完成 **proj2a** 的 `TimeSeries` 和 `NGramMap` 实现，并下载数据文件。

## 任务概览

实现下义词（hyponym）查询：给定一个词，找出它的所有下义词（更具体的词）。例如 "dog" 的下义词包括 "poodle"、"beagle" 等。本部分处理 k=0，即返回所有下义词。

## 需要完成的文件

### 1. `src/main/HyponymsHandler.java`
实现下义词查询处理逻辑：
- 加载 WordNet 同义词数据
- 加载下义词关系数据
- 根据输入词语构建下义词集合
- 返回按字母排序的下义词列表

### 2. `src/main/AutograderBuddy.java`
实现 `getHyponymsHandler()` 方法：
- 组装完整的处理管道
- WordNet → Hyponym Graph → Query Handler

### 3. 增加测试
两个测试文件有 TODO 标记需要添加测试：
- `tests/TestOneWordK0Hyponyms.java`
- `tests/TestMultiWordK0Hyponyms.java`

## 如何测试

```text
右键 tests/TestOneWordK0Hyponyms.java → Run
右键 tests/TestMultiWordK0Hyponyms.java → Run
```

## 通过标准

所有测试通过（包括自己添加的）。Web 服务能正确响应 k=0 的下义词查询。
