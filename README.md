# 高考志愿填报系统

基于 Spring Boot + MyBatis-Plus + Thymeleaf 开发的高考志愿填报辅助系统，提供院校查询、专业查询、历年录取数据查看、智能推荐和志愿填报等功能。

## 技术栈

| 技术 | 版本 | 说明 |
|------|------|------|
| Java | 11 | JDK |
| Spring Boot | 2.7.6 | 基础框架 |
| MyBatis-Plus | 3.5.3 | ORM 框架 |
| MySQL | 5.7+ | 数据库 |
| Thymeleaf | 3.0.15 | 模板引擎 |
| Bootstrap | 5 | 前端 UI |
| Spring Security | 2.7.6 | 权限控制 |
| Druid | 1.2.15 | 数据库连接池 |
| Apache POI | 5.2.3 | Excel 导入导出 |
| iText | 7.2.5 | PDF 导出 |
| Lombok | - | 代码简化 |

## 功能模块

### 学生端
- **院校查询** — 按省份、层次（本科/专科）、类型（公办/民办）筛选院校，查看详细信息
- **专业查询** — 查询专业信息、选科要求、学制、学费、培养方向
- **历年录取数据** — 查看近三年录取最低分、最低位次、招生人数
- **智能推荐** — 基于高考分数和全省位次，结合历年录取数据，按"冲/稳/保"三档生成推荐方案
- **志愿填报** — 添加、删除、排序志愿，支持本科96个/专科45个志愿上限
- **志愿导出** — 将志愿方案导出为 PDF 文件

### 管理端
- **院校管理** — 增删改查院校信息
- **专业管理** — 增删改查专业信息
- **录取数据管理** — 增删改查历年录取分数、位次、招生人数
- **用户管理** — 查看、禁用用户
- **系统配置** — 调整志愿上限、推荐比例等参数

## 项目结构

```
src/main/java/com/example/zhiyuan/
├── config/                  # 配置类
│   ├── SecurityConfig.java       # Spring Security 权限配置
│   ├── CustomUserDetailsService.java  # 用户认证服务
│   ├── MyBatisPlusConfig.java    # MyBatis-Plus 分页配置
│   └── WebConfig.java            # MVC 配置
├── controller/              # 控制器
│   ├── IndexController.java      # 首页
│   ├── AuthController.java       # 登录/注册
│   ├── CollegeController.java    # 院校查询
│   ├── MajorController.java      # 专业查询
│   ├── AdmissionRecordController.java  # 录取数据
│   ├── RecommendController.java  # 智能推荐
│   ├── VolunteerController.java  # 志愿填报
│   └── AdminController.java      # 后台管理
├── entity/                  # 实体类
│   ├── SysUser.java              # 用户
│   ├── College.java              # 院校
│   ├── Major.java                # 专业
│   ├── AdmissionRecord.java      # 录取记录
│   ├── UserVolunteer.java        # 用户志愿
│   └── SysConfig.java            # 系统配置
├── mapper/                  # 数据访问层
├── service/                 # 服务接口
└── service/impl/            # 服务实现
```

## 数据库设计

| 表名 | 说明 |
|------|------|
| `sys_user` | 用户表（学生/管理员） |
| `college` | 院校表 |
| `major` | 专业表 |
| `admission_record` | 历年录取表 |
| `user_volunteer` | 考生志愿表 |
| `sys_config` | 系统配置表 |

## 快速开始

### 环境要求

- JDK 11+
- MySQL 5.7+
- Maven 3.6+

### 安装步骤

1. **克隆项目**

```bash
git clone https://github.com/wenruxuan75-cyber/zhiyuan.git
cd zhiyuan
```

2. **创建数据库并导入数据**

```bash
mysql -u root -p --default-character-set=utf8mb4 < sql/init.sql
mysql -u root -p --default-character-set=utf8mb4 zhiyuan < sql/insert_colleges.sql
mysql -u root -p --default-character-set=utf8mb4 zhiyuan < sql/insert_colleges2.sql
mysql -u root -p --default-character-set=utf8mb4 zhiyuan < sql/insert_colleges3.sql
mysql -u root -p --default-character-set=utf8mb4 zhiyuan < sql/insert_colleges4.sql
mysql -u root -p --default-character-set=utf8mb4 zhiyuan < sql/insert_majors.sql
mysql -u root -p --default-character-set=utf8mb4 zhiyuan < sql/insert_majors2.sql
mysql -u root -p --default-character-set=utf8mb4 zhiyuan < sql/insert_majors3.sql
mysql -u root -p --default-character-set=utf8mb4 zhiyuan < sql/insert_majors4.sql
mysql -u root -p --default-character-set=utf8mb4 zhiyuan < sql/insert_admissions.sql
mysql -u root -p --default-character-set=utf8mb4 zhiyuan < sql/insert_admissions2.sql
mysql -u root -p --default-character-set=utf8mb4 zhiyuan < sql/insert_admissions3.sql
mysql -u root -p --default-character-set=utf8mb4 zhiyuan < sql/insert_admissions4.sql
```

3. **修改数据库配置**（如需）

编辑 `src/main/resources/application.yml`，修改数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/zhiyuan?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true
    username: root
    password: 123456
```

4. **编译运行**

```bash
mvn clean package -DskipTests
java -jar target/zhiyuan-0.0.1-SNAPSHOT.jar
```

或使用 IDE 直接运行 `ZhiyuanApplication.java`。

5. **访问系统**

浏览器打开 http://localhost:8080

| 角色 | 用户名 | 密码 |
|------|--------|------|
| 管理员 | admin | admin123 |
| 学生 | 自行注册 | - |

## 智能推荐算法

推荐算法综合考虑**高考分数**和**全省位次**两个维度：

1. **分数硬过滤** — 录取均分与考生分数差超过 60 分的直接排除，避免推荐差距过大的院校
2. **加权位次计算** — 对同一院校+专业近三年录取位次按年份远近加权求均值（越近权重越高）
3. **三档分类**：
   - **冲** — 加权位次 > 考生位次 × 1.15（录取位次比考生靠后15%以上，有一定风险）
   - **稳** — 加权位次 ≥ 考生位次 × 0.85（录取位次与考生接近，录取概率较大）
   - **保** — 加权位次 < 考生位次 × 0.85（录取位次远低于考生，基本稳录）
4. **比例分配** — 默认冲:稳:保 = 3:4:3，可在系统配置中调整

## 数据规模

- **84 所院校** — 覆盖 985/211/普通本科/专科多个层次
- **443 个专业** — 涵盖理工、文史、医学等主要学科门类
- **357 条录取数据** — 2021-2023 年各院校专业录取分数和位次

## 许可证

MIT License
