# proj2a —— NGram 时间序列分析

## 任务概览

实现时间序列数据结构，并使用 Google NGram 数据构建查询系统，计算词语随时间的使用频率。

数据文件需从课程资源下载（`.csv` 文件已 gitignored），放置于 `data/` 目录。

## 需要完成的文件

### 1. `src/ngrams/TimeSeries.java`

实现时间序列的方法：

| 方法 | 说明 |
|------|------|
| `TimeSeries(ts, startYear, endYear)` | 带年份范围过滤的构造函数 |
| `years()` | 返回所有年份列表 |
| `data()` | 返回所有数据列表 |
| `plus(TimeSeries ts)` | 两个时间序列按年份相加 |
| `dividedBy(TimeSeries ts)` | 两个时间序列按年份相除 |

### 2. `src/ngrams/NGramMap.java`

实现查询方法：

| 方法 | 说明 |
|------|------|
| `NGramMap(wordsFile, countsFile)` | 构造函数，从 CSV 加载数据 |
| `countHistory(String word)` | 返回指定单词每年出现次数 |
| `countHistory(word, startYear, endYear)` | 带年份范围的版本 |
| `totalCountHistory(String word)` | 返回每年总词数 |
| `weightHistory(String word)` | 返回单词权重（次数/总数） |
| `weightHistory(word, startYear, endYear)` | 带年份范围 |
| `summedWeightHistory(List words, startYear, endYear)` | 多个单词的加权和 |

### 3. `tests/HistoryTextHandlerTest.java`
取消注释测试方法。

## 如何测试

```text
右键 tests/TimeSeriesTest.java → Run
右键 tests/NGramMapTest.java → Run
右键 tests/HistoryTextHandlerTest.java → Run
```

运行 `Main.java` 启动 Web 服务器，在浏览器中查询。

## 通过标准

所有单元测试通过。Web 服务能正确响应查询。
