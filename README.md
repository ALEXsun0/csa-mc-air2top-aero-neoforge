# CSA Air2Top Aero Bridge

这是 Air2Top / Create Aeronautics 题目的航空学附属 NeoForge 1.21.1 模组仓库。

仓库包含两个可发布模组：

- `aero`：客户端和服务端都需要安装，提供 `csa_aero_bridge:flight_recorder` 飞行记录仪方块。
- `aero-server`：仅服务端安装，提供 `/csaero` 命令、多路线飞行认证、开局物资、羊毛产出增强，以及调用主桥接模组发放 flag。

运行时仍依赖主仓库发布的 `csa_flag_bridge_server`：

- GitHub: https://github.com/ALEXsun0/csa-mc-flag-bridge-neoforge
- 服务端必须安装 `csa_flag_bridge_server-0.2.0.jar`
- 客户端不要安装 `csa_aero_bridge_server-*.jar` 或 `csa_flag_bridge_server-*.jar`

## 构建

要求：

- JDK 21
- Gradle 8.x 或 9.x
- 本地 `../dist/mc-air2top-server/mods/sable-neoforge-1.21.1-1.2.2.jar` 用于编译 `aero-server` 的 Sable API

```bash
gradle :aero:build :aero-server:build
```

构建产物：

```text
aero/build/libs/csa_aero_bridge-0.2.0.jar
aero-server/build/libs/csa_aero_bridge_server-0.2.0.jar
```

`flag-bridge-api` 是编译期 stub，只提供 `aero-server` 调用主桥接模组所需的 Java 签名，不会作为运行时模组发布。

## 服务端配置

第一次启动 `aero-server` 后生成：

```text
config/csa_aero_bridge/config.json
```

默认条件：

- 稳定路线：连续 `stableCruiseTicks` 达标；水平速度不低于 `minHorizontalSpeed`，垂直速度、角速度、水平速度波动分别不超过配置阈值。
- 极速路线：`highSpeedClaimEnabled=true` 时，水平速度达到 `highSpeedHorizontalSpeed` 并连续保持 `highSpeedTicks`。
- 高度路线：`altitudeClaimEnabled=true` 时，飞行器高度达到 `altitudeY`，水平速度不低于 `altitudeMinHorizontalSpeed`，并连续保持 `altitudeTicks`。

玩家流程：

```text
/csa bind <CSA_TOKEN>
/csaero requirements
/csaero route stable|speed|altitude|auto
/csaero recorder
```

记录仪安装到航空学飞行器后，满足任一路线即可触发主桥接模组按放置者 UUID 发放 flag。同一架飞行器可以安装多个记录仪，每个记录仪只给放置它的玩家发放 flag。
