package com.crm.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 业务合作方信息表
 */
@Schema(description = "业务合作方信息表")
@TableName(value = "partner_info")
@Data
public class PartnerInfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "合作方名称")
    @TableField(value = "name")
    private String name;

    @Schema(description = "联系人姓名")
    @TableField(value = "contact_person")
    private String contactPerson;

    @Schema(description = "联系电话")
    @TableField(value = "phone")
    private String phone;

    @Schema(description = "联系方式（微信、LINE、邮箱等）")
    @TableField(value = "contact_info")
    private String contactInfo;

    @Schema(description = "地址")
    @TableField(value = "address")
    private String address;

    @Schema(description = "备注信息")
    @TableField(value = "notes")
    private String notes;
}
