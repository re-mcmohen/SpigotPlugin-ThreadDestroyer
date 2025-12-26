# ThreadDestroyer （线程阻塞者）

这是一个用于 Spigot 及其下游（例如 Paper 等）服务器的插件，用于模拟线程阻塞以便测试或调试服务器在阻塞情况下的表现（或者偷偷往朋友服务器里塞一个）

- **适用及测试版本**: 1.21.7

**功能**

概要： 使得当玩家试图打开容器（包括：箱子，陷阱箱，末影箱，潜影盒，木桶）时，插件会直接阻塞服务器主线程对应游戏刻（默认20ticks），从而造成服务器卡顿，提升大家的血压（bushi

- 通过命令模拟/开启线程阻塞
- 可开启或关闭阻塞时的提醒
- 可开启或关闭随机tick阻塞
- 可设置阻塞的游戏刻（tick）
- 列出当前可阻塞的容器类型
- 热修改并重载插件配置
- 显示插件帮助信息

**可用指令**
- `/dstart` : 开启线程阻塞（权限：`threadDestroyer.op`）
- `/dstop` : 关闭线程阻塞（权限：`threadDestroyer.op`）
- `/dhelp` : 显示帮助信息（权限：`threadDestroyer.all`）
- `/dlist` : 显示当前阻塞的容器类型（权限：`threadDestroyer.all`）
- `/dcfg` : 修改配置并立即生效（权限：`threadDestroyer.op`）
- `/dreload` : 重载配置文件（权限：`threadDestroyer.op`）

**权限节点**
- `threadDestroyer.op` : 管理员/OP 级别权限，允许使用管理相关命令（如 `/dstart`, `/dstop`, `/dcfg`, `/dreload`）。
- `threadDestroyer.all` : 普通用户可用权限，允许使用查看/帮助类命令（如 `/dhelp`, `/dlist`）。

将生成的插件 jar 放入服务器 `plugins` 目录并重启或使用 `/reload` 加载。

