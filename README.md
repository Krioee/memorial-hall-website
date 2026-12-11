# 新四军军部旧址纪念馆官网与管理后台

纪念馆的官网和管理后台，Spring Boot 3.2.3 + Thymeleaf 服务端渲染。4 人团队作品，我任技术组组长。

6 个模块：用户管理、管理员管理、留言板、红色文萃、政要通知、最新活动，共 35 个页面、68 个 Java 类。前台给游客看展览信息和活动，后台给管理员做内容维护、留言审核、图片上传。

## 技术栈

- Spring Boot 3.2.3、MyBatis-Plus、MySQL、Thymeleaf
- JWT（jjwt，HS512）+ `HandlerInterceptor` + `ThreadLocal`
- 阿里云 OSS（aliyun-sdk-oss）、Knife4j（OpenAPI 3）、Hutool

## 我做的部分

后端业务接口、鉴权机制和前后端联调都由我负责，另外负责 4 个人的分工协调。

- 两套 JWT：管理员走 `Authorization`，普通用户走 `Usertoken`，两个拦截器分别校验，密钥也分开配
- `AdminContext` / `UserContext` 用 `ThreadLocal` 传当前登录人，在 `afterCompletion` 里显式清理，避免线程池串号
- 统一 `Result` 返回体，`@RestControllerAdvice` 兜全局异常：自定义 `DIYException` 走业务码，`DuplicateKeyException` 解析成“手机号已存在”这类能看的提示
- OSS 上传：按日期建目录 + UUID 命名，避免同名覆盖
- MyBatis-Plus 多条件分页和时间范围查询

## 怎么跑

1. 建库并导入 `建表语句.sql`
2. 把 `src/main/resources/application-example.yml` 复制成同目录的 `application.yml`，填数据库口令、两个 JWT 密钥、OSS 的 bucket 和 AccessKey
3. `./mvnw spring-boot:run`，默认 8080。Spring Boot 3.2 需要 JDK 17 以上

## 边界

- Thymeleaf 服务端渲染，不是前后端分离，没有接口单独给前端用
- 图片素材约 200MB（162 张原图），没有随仓库上传，所以页面打开会缺图。要完整效果得自己往 `static/images` 里放图
- 没有缓存、消息队列，也没做压测
- 团队作品：页面设计和其余成员负责的部分不是我写的
