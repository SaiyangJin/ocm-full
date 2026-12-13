create table if not exists admin(
    id BIGINT NOT NULL AUTO_INCREMENT primary key,
    username varchar(255) UNIQUE NOT NULL ,
    password varchar(255) NOT NULL DEFAULT '123456' comment'密码',
    avatar varchar(255) DEFAULT 'https://ts3.tc.mm.bing.net/th/id/OIP-C
.BaTVG1gAGyDZczd-kwb5kgAAAA?rs=1&pid=ImgDetMain&o=7&rm=3' comment '头像地址',
    status TINYINT NOT NULL default 0 comment '0禁用，1启用',
    last_login_in DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP comment '最后登录时间',
    role int not null default '0' comment '身份',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP comment '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP on update CURRENT_TIMESTAMP comment '修改时间'
)comment '管理员表';