# 07 Deployment Engineering

## 目标

把 AI Demo 工程化：配置管理、容器化、环境隔离、发布回滚。

## 最小 Demo

做一个「可部署应用包」：本地运行 + 容器运行 + 一键配置切换。

## OpenSpec 产物

- `openspec/proposal.md`：部署目标和运行环境
- `openspec/design.md`：配置策略、镜像结构、发布流程
- `openspec/tasks.md`：打包、部署、回滚演练

## 验收标准

- 在新环境可快速拉起
- 关键配置可外置并可回滚

