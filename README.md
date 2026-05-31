# SouthKillSay

SouthKillSay 是一个轻量级 Fabric 客户端 Mod，目标是提供轻量化的类Southside-NextGen客户端的killsay模块体验。

它会在你攻击过的玩家实体被移除时，自动从自定义文本列表中取出一条消息发送到聊天，并支持使用 `{name}` 占位符替换目标玩家名。

> 本mod并不包含任何作弊功能，仅提供击杀喊话功能

## 功能

- 自动记录被攻击过的玩家，并在目标实体移除时触发 KillSay。
- 支持自定义 KillSay 文本，按顺序轮换发送。
- 支持 `{name}` 占位符，发送前会替换为目标玩家名。
- 支持普通聊天发送模式和发包发送模式切换。

## 环境要求

- Minecraft `1.21.4`
- Fabric Loader `>=0.16.9`
- Fabric API `0.111.0+1.21.4`
- Java `21`

## 构建

Windows:

```powershell
.\gradlew.bat build
```

Linux / macOS:

```bash
./gradlew build
```

构建完成后，Mod 文件会生成在 `build/libs/` 目录下。

## 安装

1. 安装对应版本的 Fabric Loader 和 Fabric API。
2. 将构建出的 `southkillsay-*.jar` 放入 Minecraft 的 `mods` 目录。
3. 启动游戏。
4. 首次运行后会自动释放默认文本文件到游戏目录下的 `Southside-nextgen/killsay.txt`。

## 使用

默认快捷键：

| 按键 | 功能 |
| --- | --- |
| `I` | 开关 KillSay |
| `O` | 重载 `killsay.txt` |
| `K` | 切换聊天发送 / 发包发送模式 |

## 自定义文本

KillSay 文本文件位置：

```text
<游戏目录>/Southside-nextgen/killsay.txt
```

文本规则：

- 每一行是一条 KillSay 消息。
- 空行会被忽略。
- 以 `#` 开头的行会被当作注释忽略。
- `{name}` 会被替换为被击杀玩家的名字。

示例：

```text
# KillSay新建文本文档。{name} 是击杀玩家名称占位符
@{name} 一破！卧龙出山 你已被 XinXin 客户端击毙
@{name} 双连！一战成名 你已被 XinXin 客户端击毙
@{name} 三连！举世皆惊 你已被 XinXin 客户端击毙
@{name} 四连！天下无敌 你已被 XinXin 客户端击毙
@{name} 五连！诛天灭地 你已被 XinXin 客户端击毙
```

修改完成后，按 `O` 即可在游戏内重载文本。

## License

详见 [LICENSE](LICENSE)。
