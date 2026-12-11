create table message_board (
    id int auto_increment primary key,
    phone varchar(20) not null comment '联系电话',
    email varchar(50) not null comment '电子邮箱',
    content text not null comment '留言内容',
    status tinyint default 0 comment '0: 审核中, 1: 审核通过',
    create_time datetime not null comment '创建时间',
    update_time datetime not null comment '修改时间'
) comment'在线留言表';

create table latest_activity (
    id int auto_increment primary key,
    title varchar(255) not null comment '活动标题',
    image varchar(255) comment '图片路径',
    description text not null comment '活动内容描述',
    create_time datetime not null comment '创建时间',
    update_time datetime not null comment '修改时间'
) comment '最新活动表';


create table political_notice (
    id int auto_increment primary key,
    title varchar(255) not null comment '通知标题',
    image varchar(255) comment '图片路径',
    description text not null comment '内容描述',
    create_time datetime not null comment '创建时间',
    update_time datetime not null comment '修改时间'
) comment '政要通知表';

create table red_articles (
    id int auto_increment primary key,
    title varchar(255) not null comment '文章标题',
    image varchar(255) comment '图片路径',
    description text not null comment '内容描述',
    create_time datetime not null comment '创建时间',
    update_time datetime not null comment '修改时间'
) comment '红色文章表';

show variables like '%time_zone%';
set global time_zone = '+0:00';

# message_board表数据插入
INSERT INTO message_board (phone, email, content, status, create_time, update_time) VALUES
('13800138001', 'user1@example.com', '留言内容1', 1, '2025-05-01 10:00:00', '2025-05-01 10:00:00'),
('13800138002', 'user2@example.com', '留言内容2', 0, '2025-05-02 11:00:00', '2025-05-02 11:00:00'),
('13800138003', 'user3@example.com', '留言内容3', 1, '2025-05-03 12:00:00', '2025-05-03 12:00:00'),
('13800138004', 'user4@example.com', '留言内容4', 0, '2025-05-04 13:00:00', '2025-05-04 13:00:00'),
('13800138005', 'user5@example.com', '留言内容5', 1, '2025-05-05 14:00:00', '2025-05-05 14:00:00'),
('13800138006', 'user6@example.com', '留言内容6', 0, '2025-05-06 15:00:00', '2025-05-06 15:00:00'),
('13800138007', 'user7@example.com', '留言内容7', 1, '2025-05-07 16:00:00', '2025-05-07 16:00:00'),
('13800138008', 'user8@example.com', '留言内容8', 0, '2025-05-08 17:00:00', '2025-05-08 17:00:00'),
('13800138009', 'user9@example.com', '留言内容9', 1, '2025-05-09 18:00:00', '2025-05-09 18:00:00'),
('13800138010', 'user10@example.com', '留言内容10', 0, '2025-05-10 19:00:00', '2025-05-10 19:00:00'),
('13800138011', 'user11@example.com', '留言内容11', 1, '2025-05-11 20:00:00', '2025-05-11 20:00:00'),
('13800138012', 'user12@example.com', '留言内容12', 0, '2025-05-12 21:00:00', '2025-05-12 21:00:00'),
('13800138013', 'user13@example.com', '留言内容13', 1, '2025-05-13 22:00:00', '2025-05-13 22:00:00'),
('13800138014', 'user14@example.com', '留言内容14', 0, '2025-05-14 23:00:00', '2025-05-14 23:00:00'),
('13800138015', 'user15@example.com', '留言内容15', 1, '2025-05-15 00:00:00', '2025-05-15 00:00:00');

# latest_activity表数据插入
INSERT INTO latest_activity (title, image, description, create_time, update_time) VALUES
('春季运动会', '/images/activity1.jpg', '年度体育赛事活动', '2025-03-01 09:00:00', '2025-03-01 09:00:00'),
('科技展览会', '/images/activity2.jpg', '最新科技成果展示', '2025-03-05 10:00:00', '2025-03-05 10:00:00'),
('读书分享会', '/images/activity3.jpg', '经典书籍阅读交流', '2025-03-10 14:00:00', '2025-03-10 14:00:00'),
('志愿者招募', '/images/activity4.jpg', '社区服务志愿者招募', '2025-03-15 09:30:00', '2025-03-15 09:30:00'),
('艺术节开幕', '/images/activity5.jpg', '校园文化艺术节', '2025-03-20 18:00:00', '2025-03-20 18:00:00'),
('创业大赛', '/images/activity6.jpg', '青年创业项目比赛', '2025-03-25 13:00:00', '2025-03-25 13:00:00'),
('健康讲座', '/images/activity7.jpg', '中医养生知识讲座', '2025-04-01 15:00:00', '2025-04-01 15:00:00'),
('摄影比赛', '/images/activity8.jpg', '主题摄影作品征集', '2025-04-05 10:00:00', '2025-04-05 10:00:00'),
('编程马拉松', '/images/activity9.jpg', '48小时编程挑战赛', '2025-04-10 09:00:00', '2025-04-10 09:00:00'),
('环保行动', '/images/activity10.jpg', '社区垃圾分类宣传', '2025-04-15 08:00:00', '2025-04-15 08:00:00'),
('音乐节', '/images/activity11.jpg', '校园音乐节演出', '2025-04-20 19:00:00', '2025-04-20 19:00:00'),
('职业规划', '/images/activity12.jpg', '毕业生职业发展讲座', '2025-04-25 14:00:00', '2025-04-25 14:00:00'),
('美食节', '/images/activity13.jpg', '地方特色美食展', '2025-05-01 11:00:00', '2025-05-01 11:00:00'),
('电影放映', '/images/activity14.jpg', '经典电影公益放映', '2025-05-05 19:30:00', '2025-05-05 19:30:00'),
('亲子活动', '/images/activity15.jpg', '社区亲子互动游戏', '2025-05-10 09:00:00', '2025-05-10 09:00:00');

# political_notice表数据插入
INSERT INTO political_notice (title, description, create_time, update_time) VALUES
('关于召开党委会议的通知', '定于5月20日召开季度党委会议', '2025-05-01 08:00:00', '2025-05-01 08:00:00'),
('党史学习教育安排', '第二季度党史学习计划通知', '2025-05-02 09:00:00', '2025-05-02 09:00:00'),
('党风廉政建设要求', '关于加强廉政建设的若干规定', '2025-05-03 10:00:00', '2025-05-03 10:00:00'),
('干部任前公示', '拟任处级干部名单公示', '2025-05-04 11:00:00', '2025-05-04 11:00:00'),
('民主生活会通知', '年度民主生活会召开通知', '2025-05-05 14:00:00', '2025-05-05 14:00:00'),
('主题党日活动', '5月份主题党日活动安排', '2025-05-06 15:00:00', '2025-05-06 15:00:00'),
('理论学习计划', '中心组理论学习第三专题安排', '2025-05-07 16:00:00', '2025-05-07 16:00:00'),
('巡察工作公告', '关于巡察组进驻的公告', '2025-05-08 17:00:00', '2025-05-08 17:00:00'),
('组织生活制度', '修订后的组织生活制度', '2025-05-09 18:00:00', '2025-05-09 18:00:00'),
('发展党员公示', '拟发展预备党员名单公示', '2025-05-10 19:00:00', '2025-05-10 19:00:00'),
('党费收缴通知', '关于调整党费收缴标准的通知', '2025-05-11 20:00:00', '2025-05-11 20:00:00'),
('换届选举办法', '基层党组织换届选举办法', '2025-05-12 21:00:00', '2025-05-12 21:00:00'),
('评优工作方案', '年度优秀党员评选方案', '2025-05-13 22:00:00', '2025-05-13 22:00:00'),
('专题培训通知', '党务工作者专题培训通知', '2025-05-14 23:00:00', '2025-05-14 23:00:00'),
('政策解读文件', '最新政策解读文件传达', '2025-05-15 00:00:00', '2025-05-15 00:00:00');

# red_articles表数据插入
INSERT INTO red_articles (title, description, create_time, update_time) VALUES
('弘扬井冈山精神', '井冈山精神的时代价值研究', '2025-01-10 09:00:00', '2025-01-10 09:00:00'),
('长征精神永放光芒', '论长征精神的当代意义', '2025-01-15 10:00:00', '2025-01-15 10:00:00'),
('延安整风运动启示', '延安整风运动的历史经验', '2025-01-20 14:00:00', '2025-01-20 14:00:00'),
('西柏坡精神研究', '西柏坡精神的丰富内涵', '2025-01-25 16:00:00', '2025-01-25 16:00:00'),
('抗美援朝精神', '伟大抗美援朝精神解读', '2025-02-01 11:00:00', '2025-02-01 11:00:00'),
('焦裕禄精神', '新时代如何弘扬焦裕禄精神', '2025-02-05 15:00:00', '2025-02-05 15:00:00'),
('雷锋精神研究', '雷锋精神的时代传承', '2025-02-10 09:30:00', '2025-02-10 09:30:00'),
('红旗渠精神', '红旗渠精神的形成与发展', '2025-02-15 13:00:00', '2025-02-15 13:00:00'),
('两弹一星精神', '两弹一星精神的核心要义', '2025-02-20 16:00:00', '2025-02-20 16:00:00'),
('改革开放精神', '改革开放精神的实践基础', '2025-02-25 10:00:00', '2025-02-25 10:00:00'),
('抗疫精神研究', '伟大抗疫精神的形成过程', '2025-03-01 14:00:00', '2025-03-01 14:00:00'),
('脱贫攻坚精神', '脱贫攻坚精神的理论内涵', '2025-03-05 15:00:00', '2025-03-05 15:00:00'),
('科学家精神', '新时代科学家精神培育', '2025-03-10 11:00:00', '2025-03-10 11:00:00'),
('劳模精神研究', '劳模精神的时代价值', '2025-03-15 09:00:00', '2025-03-15 09:00:00'),
('工匠精神解读', '工匠精神与高质量发展', '2025-03-20 16:00:00', '2025-03-20 16:00:00');

create table admin (
    id int primary key auto_increment comment '管理员id',
    username varchar(50) not null unique comment '用户名',
    password varchar(255) not null comment '密码（建议存储加密后的值）',
    create_time datetime not null comment '创建时间',
    update_time datetime not null comment '修改时间'
)  comment='管理员表';
insert into admin (username, password, create_time, update_time) values ('admin', '123456', now(), now());

show variables like '%time_zone%';
set global time_zone = '+0:00';
CREATE TABLE user
(
    id            int auto_increment comment '用户ID'
        PRIMARY KEY,
    username      varchar(100) NOT NULL UNIQUE COMMENT '用户名',
    phone         varchar(20)    NULL COMMENT '手机号码',
    comment_count int      DEFAULT 0 NOT NULL COMMENT '已评论数量',
    create_time   datetime DEFAULT CURRENT_TIMESTAMP NOT NULL COMMENT '创建时间',
    update_time   datetime DEFAULT CURRENT_TIMESTAMP NOT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
)
    COMMENT '用户表';


-- 插入一条数据示例
INSERT INTO user (username, phone, comment_count)
VALUES ('zhangsan', '13800138000', 0);

-- 修改表结构，添加user_id字段
ALTER TABLE message_board
ADD COLUMN user_id int NOT NULL COMMENT '发布评论的用户ID';
# 改变message_board 表中status 字段的备注
ALTER TABLE message_board  MODIFY COLUMN status tinyint DEFAULT 0 NOT NULL COMMENT '0: 审核中, 1: 审核通过, 2: 审核失败';
# 清空message_board表
TRUNCATE TABLE message_board;

# 插入3条数据
INSERT INTO message_board (phone, email, content, status, create_time, update_time, user_id)
VALUES
    ('13800138001', 'user1@example.com', '这个产品非常好用，已经推荐给朋友了！', 1, '2023-10-01 09:30:00', '2023-10-01 09:30:00', 1),
    ('13900139002', 'user2@example.com', '客服响应速度有待提高，希望改进', 0, '2023-10-02 14:15:00', '2023-10-02 14:15:00', 1),
    ('13700137003', 'user3@example.com', '包含违规内容，不予显示', 2, '2023-10-03 11:20:00', '2023-10-03 11:20:00', 1);

# 为phone字段添加唯一索引
ALTER TABLE user
ADD CONSTRAINT uk_user_phone UNIQUE (phone);

alter table message_board
modify column status tinyint default 0 not null comment '0: 审核中, 1: 审核通过, 2: 审核失败, 3: 用户删除';

# 添加活动开始时间
ALTER TABLE latest_activity  ADD COLUMN start_time datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '活动开始时间';

-- 为latest_activity表添加状态字段
ALTER TABLE latest_activity
ADD COLUMN status TINYINT NOT NULL DEFAULT 1
COMMENT '1：已发布, 2: 草稿, 3: 已删除';

-- 为political_notice表添加状态字段
ALTER TABLE political_notice
ADD COLUMN status TINYINT NOT NULL DEFAULT 1
COMMENT '1：已发布, 2: 草稿, 3: 已删除';

-- 为red_articles表添加状态字段
ALTER TABLE red_articles
ADD COLUMN status TINYINT NOT NULL DEFAULT 1
COMMENT '1：已发布, 2: 草稿, 3: 已删除';

# email可以为空
ALTER TABLE message_board MODIFY email VARCHAR(50) NULL COMMENT '电子邮箱';


# 增加作者字段
ALTER TABLE political_notice ADD COLUMN author  VARCHAR(30) not null COMMENT '作者';
ALTER TABLE political_notice MODIFY author VARCHAR(30) NOT NULL COMMENT '作者';

# 为red_articles表增加作者字段
ALTER TABLE red_articles ADD COLUMN author VARCHAR(50) COMMENT '作者';
