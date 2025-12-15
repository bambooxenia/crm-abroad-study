package com.crm.web.admin.vo.client;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 客户管理 - 详情VO（o 小写）
 * 组合：client_info 基础 + 合同摘要 + 预约摘要 + 最近关联服务信息 + 计数
 */
@Data
@Schema(name = "ClientDetailVo", description = "客户详情数据（含合同/预约/服务摘要）")
public class ClientDetailVo {

    // ==================== client_info 基础字段 ====================
    @Schema(description = "客户ID")
    private Long id;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "性别（MALE/FEMALE）")
    private String gender;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "联系方式（微信、LINE、邮箱等）")
    private String contactInfo;

    @Schema(description = "来源渠道")
    private String sourceChannel;

    @Schema(description = "业务类型（STUDY/IMMIGRATION）")
    private String businessType;

    @Schema(description = "申请进度")
    private String progressStatus;

    @Schema(description = "归属员工ID")
    private Long staffId;

    // ----- 留学专属 -----
    @Schema(description = "意向专业（仅留学）")
    private String intendedMajor;

    @Schema(description = "当前学历（仅留学）")
    private String currentEducation;

    @Schema(description = "日语水平（仅留学）")
    private String japaneseLevel;

    // ----- 移民专属 -----
    @Schema(description = "投资/创业方向（仅移民）")
    private String investmentDirection;

    @Schema(description = "家庭状况（仅移民）")
    private String familyStatus;

    // ----- 系统字段 -----
    @Schema(description = "是否已删除（0否 1是）")
    private Integer isDeleted;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;

    // ==================== contract_info 摘要（按最新签约或最新更新时间） ====================
    @Schema(description = "是否存在合同")
    private Boolean hasContract;

    @Schema(description = "最近合同ID")
    private Long latestContractId;

    @Schema(description = "最近合同编号")
    private String latestContractNumber;

    @Schema(description = "最近合同标题")
    private String latestContractTitle;

    @Schema(description = "最近合同签约日期")
    private LocalDate latestContractSignDate;

    @Schema(description = "最近合同开始日期")
    private LocalDate latestContractStartDate;

    @Schema(description = "最近合同结束日期")
    private LocalDate latestContractEndDate;

    @Schema(description = "最近合同金额")
    private BigDecimal latestContractAmount;

    @Schema(description = "最近合同状态（如 ACTIVE/COMPLETED）")
    private String latestContractStatus;

    @Schema(description = "合同数量")
    private Integer contractCount;

    // ==================== appointment_info 摘要（下一次或最近一次预约） ====================
    @Schema(description = "是否存在预约")
    private Boolean hasAppointment;

    @Schema(description = "下一次预约ID（优先未来最近一条；若无未来预约可回退最近一条历史）")
    private Long nextAppointmentId;

    @Schema(description = "下一次预约时间")
    private LocalDateTime nextAppointmentTime;

    @Schema(description = "下一次预约状态（PENDING/CONFIRMED 等）")
    private String nextAppointmentStatus;

    @Schema(description = "下一次预约进度（CONSULTATION/SIGNED/...）")
    private String nextAppointmentProgressStatus;

    @Schema(description = "下一次预约备注")
    private String nextAppointmentNotes;

    @Schema(description = "预约总次数")
    private Integer appointmentCount;

    // ==================== 关联服务摘要（经由预约的 service_id → service_item → service_category） ====================
    @Schema(description = "最近关联服务ID（来自预约 service_id）")
    private Long latestServiceId;

    @Schema(description = "最近关联服务名称（service_item.name）")
    private String latestServiceName;

    @Schema(description = "最近关联服务价格（service_item.price）")
    private BigDecimal latestServicePrice;

    @Schema(description = "最近关联服务所属分类ID（service_category.id）")
    private Long latestServiceCategoryId;

    @Schema(description = "最近关联服务所属分类名称（service_category.name）")
    private String latestServiceCategoryName;

    @Schema(description = "最近关联服务所属分类编码（service_category.code：GENERAL/STUDY/IMMIGRATION）")
    private String latestServiceCategoryCode;

    // ==================== 便捷显示（可选） ====================
    @Schema(description = "是否留学客户（businessType==STUDY）")
    private Boolean studyClient;

    @Schema(description = "是否移民客户（businessType==IMMIGRATION）")
    private Boolean immigrationClient;
}


