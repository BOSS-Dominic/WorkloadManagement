# WorkloadManagement

> 教学工作量计算软件 —— 上海工程技术大学本科毕业设计（2021）
> 作者：马邦杰（Jeff Ma）　指导教师：陈珏

一个基于 **Spring + Spring MVC + MyBatis（SSM）** 的教学工作量计算与管理系统：录入/导入课程信息，按学校《教学工作量计算管理办法》自动计算教师教学工作量，并支持按学院、教师、课程类型汇总与 Excel 导出。

本项目正在持续重构与优化，重构过程通过提交历史完整保留，路线图见下文。

## 功能模块

| 模块 | 说明 |
| --- | --- |
| 登录注册 | 学生（只读）/ 教师 / 管理员三种身份；注册仅开放教师与学生 |
| 首页概览 | 用户数、教师数、学院数、课程类型数统计；按学院 / 课程类型的工作量图表；最近课程 |
| 课程管理 | 课程信息增删改查、分页、关键字搜索 |
| 用户管理 | 学生 / 教师 / 管理员账号的增删改查 |
| 工作量计算 | 按学校办法计算单门课程工作量 `WL = JZ1 + S`，支持按学院、按教师、按课程类型汇总 |
| Excel 管理 | 导入课程 Excel、导出全部课程及各类汇总表（xls） |

## 技术栈

- Java 8、Servlet 3.0（WAR 部署）
- Spring 4.0.2、Spring MVC、MyBatis 3.2.6、PageHelper 4.0.0
- MySQL 8、DBCP 连接池
- JSP + JSTL + Bootstrap + jQuery + Chart.js
- Apache POI 3.17（Excel 导入导出）
- Maven 构建

## 目录结构

```
├── sql/schema.sql                 数据库初始化脚本
├── src/main/java/com/mbj/workload
│   ├── bean/                      实体与返回结构
│   ├── controller/                Spring MVC 控制器
│   ├── dao/                       MyBatis Mapper 接口
│   ├── mapper/                    MyBatis XML 映射
│   ├── poi/excel/                 Excel 导入导出工具
│   └── service/                   业务接口与实现
├── src/main/resources             Spring / MyBatis / Log4j 配置
├── src/main/webapp                JSP 页面、静态资源、web.xml
└── src/test/java                  测试代码
```

## 快速开始

1. **准备数据库**：MySQL 8 执行 `sql/schema.sql`（默认库名 `station`）。
2. **配置连接**：复制 `src/main/resources/jdbc.properties.example` 为同目录 `jdbc.properties`，填写自己的账号密码（该文件已被 `.gitignore` 忽略，不会入库）。
3. **构建**：`mvn clean package -DskipTests`，产物为 `target/Workload-1.0-SNAPSHOT.war`。
4. **部署**：将 WAR 包放入 Tomcat 8.5 / 9 的 `webapps` 目录，访问 `http://localhost:8080/Workload-1.0-SNAPSHOT/login.html`。
5. **登录**：管理员示例账号见 `sql/schema.sql` 末尾（`admin / 123456`，请登录后立即修改）。

## 工作量计算规则（现行版本）

教师教学工作量 `WL = JZ1 + S`：

- **教学折合学时数 JZ1**：选课人数 1–40 ×1.0；41–75 ×1.4；76–115 ×1.7；≥116 ×1.9。
- **实践教学工作量 S**：实验课按学时 ×0.038（超过 80 部分 ×0.013）；课程设计 / 综合实验 `学分×0.7×人数`；实习 `学分×0.5×人数`；毕业设计（论文）`学分×1.2×人数`；其余课程按人数计。
- **校外实习类**：校外集中 `M2 = 10×W×T×G×R3`；校外分散 `M2 = 3×W×G×R3`；校内 `M2 = 12×W×R3`。
- **课程设计**：`M2 = 8×W×R4`；**毕业设计（论文）**：`M2 = R5×n`（本科毕业设计 15 / 论文 12，专科 6 / 5）。

> 详细推导与源码对照见毕业论文第 5.2 节。重构中会把计算逻辑抽取为独立、可测试的领域类，并修正与原规则不一致的实现。

## 重构路线图

- [x] 仓库初始化：`.gitignore`、`README`、数据库脚本、数据库密码脱敏
- [x] 构建与测试规范化：整理 `pom.xml`、启用并补充单元测试（21 个用例）
- [x] 工作量计算核心重构：抽取纯函数 `WorkloadCalculator`，对齐论文公式并修复计算缺陷
- [x] 聚合统计去重：`WorkloadServiceImpl` 改为 `LinkedHashMap` 分组，统一走 `WorkloadCalculator`
- [x] 清理历史原型代码：删除未使用的 Student/Dao/Station 旧表代码与手工脚本
- [x] Excel 使用体验：导出改为浏览器流式下载、导入改为页面上传文件，表头中文化
- [x] SQL 修复：课程更新补齐集中/分散、实习基地字段，模糊查询改为 `CONCAT` 参数绑定
- [x] 登录流程修复：校验账号密码与身份，修复 `/api/login` 忽略密码的问题
- [ ] 安全加固：登录鉴权拦截器、BCrypt 密码存储、敏感操作改为 POST、CSRF/参数校验
- [ ] 查询下推：课程搜索与分页下推到 SQL；`WorkloadServiceImpl` 当前仍为全表加载后分组
- [ ] 工程化完善：Maven Wrapper、数据库集成测试（H2/Testcontainers）、GitHub Actions CI

## 许可证

[MIT](LICENSE)