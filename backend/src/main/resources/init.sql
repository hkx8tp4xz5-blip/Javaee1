-- 智慧理院官网优化 - 数据库初始化脚本
-- 使用 college_website 数据库（已创建）

USE college_website;

-- 1. 管理员表
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
    `id` INT PRIMARY KEY AUTO_INCREMENT,
    `username` VARCHAR(50) NOT NULL UNIQUE,
    `password` VARCHAR(100) NOT NULL,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 2. 新闻公告表
DROP TABLE IF EXISTS `news`;
CREATE TABLE `news` (
    `id` INT PRIMARY KEY AUTO_INCREMENT,
    `title` VARCHAR(200) NOT NULL,
    `summary` VARCHAR(500) DEFAULT NULL,
    `content` TEXT DEFAULT NULL,
    `cover_url` VARCHAR(500) DEFAULT NULL,
    `category` VARCHAR(50) DEFAULT '学院新闻',
    `is_published` TINYINT(1) DEFAULT 1,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 3. 教师信息表
DROP TABLE IF EXISTS `teacher`;
CREATE TABLE `teacher` (
    `id` INT PRIMARY KEY AUTO_INCREMENT,
    `name` VARCHAR(50) NOT NULL,
    `title` VARCHAR(100) DEFAULT NULL,
    `photo_url` VARCHAR(500) DEFAULT NULL,
    `intro` TEXT DEFAULT NULL,
    `research_area` VARCHAR(500) DEFAULT NULL,
    `sort_order` INT DEFAULT 0,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 4. 学院简介表（单行配置）
DROP TABLE IF EXISTS `about`;
CREATE TABLE `about` (
    `id` INT PRIMARY KEY AUTO_INCREMENT,
    `content` TEXT NOT NULL,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 5. 插入管理员（密码 admin123 的 BCrypt 加密值）
INSERT INTO `user` (`username`, `password`) VALUES
('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy');

-- 6. 插入默认学院简介
INSERT INTO `about` (`id`, `content`) VALUES
(1, '<h3>关于理学院</h3><p>桂林航天工业学院理学院是学校重要的基础教学与科研单位，承担全校数学、物理等基础课程的教学任务，同时开设数据科学与大数据技术等应用型本科专业。学院拥有一支结构合理、素质优良的师资队伍，致力于培养具有扎实理论基础和较强实践能力的高素质应用型人才。</p>');

-- 7. 插入示例新闻
INSERT INTO `news` (`title`, `summary`, `content`, `category`) VALUES
('理学院官网全新改版上线', '智慧理院·焕新启航——理学院官方网站完成全面升级改版，以全新的面貌为广大师生提供更好的服务体验。', '<p>为适应新时代信息化发展需求，提升学院形象和服务水平，理学院官方网站近日完成了全面升级改版。</p><p>新网站采用现代化设计风格，在视觉呈现、功能布局、用户体验等方面进行了全面优化。网站集成了学院概况、师资队伍、通知公告、新闻动态等多个功能模块，致力于为师生提供全方位的信息服务。</p>', '学院新闻'),
('理学院举办学术讲座通知', '为了营造良好的学术氛围，学院将于近期举办系列学术讲座活动。', '<p>各位师生：</p><p>为了营造良好的学术氛围，拓宽师生学术视野，理学院将于近期举办系列学术讲座活动。届时将邀请校内外专家学者进行专题报告，欢迎广大师生积极参加。</p><p>具体安排请关注后续通知。</p>', '通知公告'),
('数据科学与大数据技术专业介绍', '数据科学与大数据技术专业致力于培养具有数据思维和计算思维的高素质应用型人才。', '<p>数据科学与大数据技术专业是面向大数据时代需求设立的本科专业。本专业旨在培养学生系统掌握数据科学的基础理论、基本方法和基本技能，具备大数据采集、存储、处理、分析及可视化等核心能力。</p><p>毕业生可在互联网、金融、医疗、教育等领域从事数据分析、数据挖掘、大数据开发等工作。</p>', '学院新闻'),
('理学院教师在教学比赛中荣获佳绩', '理学院多名教师在2025年度校级教学比赛中取得优异成绩。', '<p>在刚刚结束的2025年度校级教师教学比赛中，理学院参赛教师凭借扎实的教学功底和创新的教学设计，荣获多项大奖。</p><p>其中，获得一等奖2项、二等奖3项、三等奖2项，充分展示了我院教师的教学水平和精神风貌。</p>', '学院新闻'),
('关于2026年暑期放假安排的通知', '根据学校统一安排，现将2026年暑期放假有关事项通知如下。', '<p>全体师生：</p><p>根据学校统一安排，现将2026年暑期放假有关事项通知如下：</p><p>一、放假时间：2026年7月10日至8月28日</p><p>二、返校时间：2026年8月29日-30日报到注册，8月31日正式上课</p><p>三、请各部门做好假期安全检查和值班安排工作。</p>', '通知公告');

-- 8. 插入示例教师
INSERT INTO `teacher` (`name`, `title`, `intro`, `research_area`, `sort_order`) VALUES
('李明华', '教授', '李明华，理学院院长，长期从事数学教学与科研工作，主持多项省部级科研项目，发表学术论文50余篇。', '数学分析、微分方程', 1),
('张伟', '教授', '张伟，理学博士，数据科学专业带头人，研究方向为大数据分析与机器学习。', '大数据分析、机器学习', 2),
('王芳', '副教授', '王芳，理学博士，主要从事物理教学与研究，在凝聚态物理领域有深入研究。', '凝聚态物理', 3),
('刘强', '讲师', '刘强，理学硕士，从事计算数学教学，研究方向为数值计算与算法设计。', '数值计算、算法设计', 4),
('陈静', '讲师', '陈静，理学硕士，从事应用统计教学，具有丰富的数据分析实践经验。', '应用统计学', 5);
