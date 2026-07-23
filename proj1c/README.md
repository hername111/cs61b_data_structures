# proj1c —— 吉他英雄 (Guitar Hero)

## 任务概览

使用前两个项目实现的 Deque 来模拟吉他弦的音效（Karplus-Strong 算法），并创建带最大值的双端队列。

## 前提条件

需要先完成 **proj1a** 和 **proj1b** 的 Deque 实现。

## 需要完成的文件

### 1. `src/deque/LinkedListDeque61B.java` 和 `src/deque/ArrayDeque61B.java`
将 proj1a 和 proj1b 中完成的实现复制过来（空壳已存在）。

### 2. `src/deque/MaxArrayDeque61B.java`（需自行创建）
创建一个继承或复用 `ArrayDeque61B` 的类，额外提供 `max()` 方法：
- 接受一个 `Comparator<T>` 参数
- 返回队列中的最大元素
- 如果队列为空，返回 `null`

### 3. `src/gh2/GuitarString.java`
实现 Karplus-Strong 算法的方法：

| 方法 | 说明 |
|------|------|
| `GuitarString(double frequency)` | 构造函数，创建长度为 `44100/freq` 的 Deque，初始填充随机值 |
| `pluck()` | 拨弦：将 Deque 中所有值替换为随机双精度数（-0.5 ~ 0.5） |
| `tic()` | 时间步进：移除队首，将队首和新的队首求均值（乘以衰减因子 0.996）后添加到队尾 |
| `sample()` | 返回队首元素（当前振幅） |

**Karplus-Strong 算法原理**：
1. 初始时用白噪声填充缓冲区（pluck）
2. 每个时间步，移除缓冲区第一个样本，将前两个样本的平均值（乘以衰减因子 0.996）追加到末尾（tic）
3. 当前声音振幅 = 缓冲区的第一个样本（sample）

## 如何测试

```text
右键 tests/TestGuitarString.java → Run
右键 tests/MaxArrayDeque61BTest.java → Run
```

通过后，运行 `GuitarHeroLite.java` 试玩简易版，或运行 `TTFAF.java` 自动播放音乐。

## 通过标准

- 所有测试通过
- `GuitarHeroLite` 可以通过键盘演奏音符
- `MaxArrayDeque61B` 的 `max()` 正确工作
