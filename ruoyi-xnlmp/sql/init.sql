/*==============================================================*/
/* DBMS name:      MySQL 5.0                                    */
/* Created on:     2024/12/14 21:06:43                          */
/*==============================================================*/


drop table if exists mp_VIP;

drop table if exists mp_charging_rules;

drop table if exists mp_check_info;

drop table if exists mp_collect_info;

drop table if exists mp_column_content;

drop table if exists mp_column_content_type;

drop table if exists mp_company_introduction;

drop table if exists mp_file;

drop table if exists mp_make_an_appointment;

drop table if exists mp_medical_examination_report;

drop table if exists mp_member;

drop table if exists mp_membership_level;

drop table if exists mp_product_info;

drop table if exists mp_recharge_consumption_record;

drop table if exists mp_specialist_info;

/*==============================================================*/
/* Table: mp_VIP                                                */
/*==============================================================*/
create table mp_VIP
(
   id                   bigint not null comment '会费id',
   amount               decimal(10,2) comment '会费金额',
   user_id              bigint(20) comment '用户id',
   chargeable_time      datetime comment '收费时间',
   payment_rules        bigint comment '缴费规则',
   expiration_time      datetime comment '会费到期时间',
   create_time          datetime comment '创建时间',
   update_time          datetime comment '修改时间',
   version              integer comment '版本号',
   primary key (id)
);

alter table mp_VIP comment '会费管理表';

/*==============================================================*/
/* Table: mp_charging_rules                                     */
/*==============================================================*/
create table mp_charging_rules
(
   id                   bigint not null,
   name                 varchar(255) comment '名称',
   amount               decimal(10,2) comment '金额',
   period_of_validity   integer comment '有效期限',
   automatic_renewal    boolean comment '是否自动续费 true  是',
   create_time          datetime comment '创建时间',
   update_time          datetime comment '修改时间',
   version              integer comment '版本号',
   primary key (id)
);

alter table mp_charging_rules comment '收费规则表';

/*==============================================================*/
/* Table: mp_check_info                                         */
/*==============================================================*/
create table mp_check_info
(
   id                   bigint not null,
   product_info_id      bigint,
   user_id              bigint,
   amount               decimal(10,2),
   check_of_code        varchar(10),
   check_time           datetime,
   create_time          datetime,
   update_time          datetime,
   version              integer,
   primary key (id)
);

alter table mp_check_info comment '核销表';

/*==============================================================*/
/* Table: mp_collect_info                                       */
/*==============================================================*/
create table mp_collect_info
(
   id                   bigint not null comment 'id',
   item_id              bigint comment '项目id',
   user_id              bigint comment '用户id',
   type                 integer comment '1 产品  2 专家',
   create_time          datetime comment '创建时间',
   update_time          date comment '修改时间',
   version              integer comment '版本号',
   primary key (id)
);

alter table mp_collect_info comment '收藏信息表';

/*==============================================================*/
/* Table: mp_column_content                                     */
/*==============================================================*/
create table mp_column_content
(
   id                   bigint not null comment 'id',
   title                varchar(255) comment '标题',
   info                 varchar(1024) comment '简介',
   type                 integer comment '栏目分类',
   content              text comment '内容',
   create_time          datetime comment '创建时间',
   update_time          datetime comment '修改时间',
   version              integer comment '版本号',
   primary key (id)
);

alter table mp_column_content comment '栏目内容表';

/*==============================================================*/
/* Table: mp_column_content_type                                */
/*==============================================================*/
create table mp_column_content_type
(
   id                   bigint not null comment 'id',
   name                 varchar(256) comment '分类名称',
   description           varchar(1024) comment '分类描述',
   create_time          datetime comment '创建时间',
   update_time          datetime comment '修改时间',
   version              integer comment '版本号',
   primary key (id)
);

alter table mp_column_content_type comment '栏目分类表';

/*==============================================================*/
/* Table: mp_company_introduction                               */
/*==============================================================*/
create table mp_company_introduction
(
   id                   bigint not null comment 'id',
   title                varchar(1024) comment '主题',
   content              text comment '内容',
   top                  boolean comment '是否置顶 true 是',
   create_time          datetime comment '创建时间',
   update_time          datetime comment '修改时间',
   version              integer comment '版本号',
   primary key (id)
);

alter table mp_company_introduction comment '公司介绍表';

/*==============================================================*/
/* Table: mp_file                                               */
/*==============================================================*/
create table mp_file
(
   id                   bigint not null,
   file_name            varchar(512) comment '文件名',
   file_path            varchar(512) comment '文件路径',
   file_type            integer(2) comment '文件类型  1图片  2pdf',
   biz_type             integer(2) comment '业务类型  1 栏目内容  2服务产品  3 体检报告',
   biz_id               bigint,
   create_time          datetime comment '创建时间',
   update_time          datetime comment '修改hijack',
   version              integer comment '版本号',
   primary key (id)
);

alter table mp_file comment '文件表';

/*==============================================================*/
/* Table: mp_make_an_appointment                                */
/*==============================================================*/
create table mp_make_an_appointment
(
   id                   bigint not null comment '主键',
   product_info_id      bigint comment '预约项目',
   specialist_info_id   bigint comment '预约专家',
   date                 date comment '预约日期',
   start_tiem           varchar(50) comment '预约开始时间',
   end_time             varchar(50) comment '预约结束时间',
   make_an_appointment_name varchar(50) comment '预约人姓名',
   phone                varchar(11) comment '预约人手机号',
   create_user_id       bigint comment '创建人',
   status               integer(3) comment '审核状态',
   audit_time           datetime comment '审核时间',
   push_notification    integer(3) comment '消息是否已推送',
   create_time          datetime comment '创建时间',
   update_time          datetime comment '修改时间',
   version              integer comment '版本号',
   primary key (id)
);

alter table mp_make_an_appointment comment '预约信息表';

/*==============================================================*/
/* Table: mp_medical_examination_report                         */
/*==============================================================*/
create table mp_medical_examination_report
(
   id                   bigint not null,
   name                 varchar(255) comment '报告名称',
   file_path            varchar(512) comment '报告路径',
   file_id              bigint comment '文件id',
   description           varchar(1024) comment '报告描述',
   user_id              bigint comment '用户id',
   physical_examination_time datetime comment '体检时间',
   create_time          datetime comment '创建时间',
   update_time          datetime comment '修改时间',
   version              integer comment '版本号',
   primary key (id)
);

alter table mp_medical_examination_report comment '会员体检报告';

/*==============================================================*/
/* Table: mp_member                                             */
/*==============================================================*/
create table mp_member
(
   id                   bigint not null comment '主键',
   name                 varchar(255) comment '姓名',
   sex                  integer(3) comment '性别',
   phone                varchar(11) comment '手机号',
   ID_number            varchar(18) comment '身份证号',
   membership_level_id  bigint comment '会员等级',
   referral_code        varchar(10) comment '推荐码',
   invitation_code      varchar(10) comment '受邀码',
   create_time          datetime comment '创建时间',
   update_time          datetime comment '修改时间',
   version              integer comment '版本号',
   primary key (id)
);

alter table mp_member comment '会员表';

/*==============================================================*/
/* Table: mp_membership_level                                   */
/*==============================================================*/
create table mp_membership_level
(
   id                   bigint not null,
   name                 varchar(255) comment '等级名称',
   description           varchar(1024) comment '等级描述',
   discount             varchar(10) comment '会员折扣',
   create_time          datetime comment '创建时间',
   udate_time           datetime comment '修改时间',
   version              integer comment '版本好',
   primary key (id)
);

alter table mp_membership_level comment '会员等级';

/*==============================================================*/
/* Table: mp_product_info                                       */
/*==============================================================*/
create table mp_product_info
(
   id                   bigint not null,
   name                 varchar(255) comment '产品名称',
   description           text comment '产品描述',
   amount               varchar(10) comment '价格',
   create_time          datetime comment '创建时间',
   update_time          datetime comment '修改时间',
   version              integer comment '版本号',
   primary key (id)
);

alter table mp_product_info comment '产品信息表';

/*==============================================================*/
/* Table: mp_recharge_consumption_record                        */
/*==============================================================*/
create table mp_recharge_consumption_record
(
   id                   bigint not null,
   amount               decimal(10,2) comment '金额',
   type                 integer(3) comment '1:充值2：消费',
   user_id              bigint comment '用户id',
   balance              decimal(10,2) comment '当前余额',
   create_time          datetime comment '创建时间',
   update_time          datetime comment '修改时间',
   version              integer comment '版本号',
   primary key (id)
);

alter table mp_recharge_consumption_record comment '充值、消费记录';

/*==============================================================*/
/* Table: mp_specialist_info                                    */
/*==============================================================*/
create table mp_specialist_info
(
   id                   bigint(20) not null,
   name                 varchar(255) comment '姓名',
   avatar               varchar(255) comment '头像',
   position             bigint comment '职位',
   description          varchar(1024) comment '简介',
   tag              varchar(1024) comment '标签',
   file_id              bigint(20) comment '专家介绍图片',
   file_path            varchar(512) comment '专家介绍图片路径',
   create_time          datetime comment '创建hijack',
   upate_time           datetime comment '修改时间',
   version              integer comment '版本号',
   primary key (id)
);

alter table mp_specialist_info comment '专家信息表';

