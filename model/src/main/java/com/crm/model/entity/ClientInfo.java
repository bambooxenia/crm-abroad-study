package com.crm.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.crm.model.enums.BusinessType;
import com.crm.model.enums.Gender;
import com.crm.model.enums.ProgressStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 客户信息表
 */
@Schema(description = "客户信息表")
@TableName(value = "client_info")
@Data
public class ClientInfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "姓名")
    @TableField(value = "name")
    private String name;

    @Schema(description = "性别")
    @TableField(value = "gender")
    private Gender gender;

    @Schema(description = "手机号")
    @TableField(value = "phone")
    private String phone;

    @Schema(description = "联系方式（微信、LINE、邮箱等）")
    @TableField(value = "contact_info")
    private String contactInfo;

    @Schema(description = "来源渠道")
    @TableField(value = "source_channel")
    private String sourceChannel;

    @Schema(description = "业务类型")
    @TableField(value = "business_type")
    private BusinessType businessType;

    @Schema(description = "意向专业（留学专属）")
    @TableField(value = "intended_major")
    private String intendedMajor;

    @Schema(description = "当前学历（留学专属）")
    @TableField(value = "current_education")
    private String currentEducation;

    @Schema(description = "日语水平（留学专属）")
    @TableField(value = "japanese_level")
    private String japaneseLevel;

    @Schema(description = "投资/创业方向（移民专属）")
    @TableField(value = "investment_direction")
    private String investmentDirection;

    @Schema(description = "家庭状况（移民专属）")
    @TableField(value = "family_status")
    private String familyStatus;

    @Schema(description = "申请进度")
    @TableField(value = "progress_status")
    private ProgressStatus progressStatus;

    @Schema(description = "对接工作人员ID")
    @TableField(value = "staff_id")
    private Long staffId;
}
