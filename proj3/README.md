# proj3 —— 构建你自己的世界 (BYOW)

## 任务概览

这是整个课程最开放的项目。你需要从零构建一个交互式的 tile-based 世界，玩家可在其中探索和互动。

## 需要完成的文件

### 1. `src/core/World.java`
从头设计并实现你的世界：
- **世界生成**：使用伪随机数（给定种子）生成确定性的地图，包括房间、走廊等结构
- **玩家移动**：键盘控制角色在地图上移动
- **HUD（抬头显示）**：显示当前信息（如鼠标悬停的 tile 描述）
- **保存与加载**：支持游戏存档

### 2. `src/core/AutograderBuddy.java`
实现 `getWorldFromInput(String input)` 方法：
- 解析输入字符串（格式：`N` + 数字 + `S` + 按键序列）
- 使用种子生成可复现的世界
- 执行按键序列后返回 `World` 对象

### 3. 扩展测试（可选）
`tests/WorldGenTests.java` 中有两个 TODO 可挑战：
- `basicInteractivityTest` —— 测试交互功能
- `basicSaveTest` —— 测试存档功能

## 项目阶段

CS61B 课程建议分阶段完成：
1. **Phase 1**：世界生成（随机房间和走廊）
2. **Phase 2**：交互（玩家移动、视野）
3. **Phase 3**：保存/加载、HUD、额外特性

## 如何测试

```text
右键 tests/WorldGenTests.java → Run
右键运行 Main.java → 在游戏窗口中操作
```

## 通过标准

- 基本世界生成测试通过
- 输入相同种子能生成相同的世界
- 玩家能在世界中移动
- 保存和加载功能正常
