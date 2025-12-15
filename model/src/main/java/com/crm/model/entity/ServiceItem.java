package com.crm.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 增值服务项目表
 */
@Schema(description = "增值服务项目表")
@TableName(value = "service_item")
@Data
public class ServiceItem extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "所属分类ID（关联service_category.id）")
    @TableField(value = "category_id")
    private Long categoryId;

    @Schema(description = "服务名称，例如：接机、房屋租赁、开户等")
    @TableField(value = "name")
    private String name;

    @Schema(description = "服务描述")
    @TableField(value = "description")
    private String description;

    @Schema(description = "服务价格")
    @TableField(value = "price")
    private BigDecimal price;

    @Schema(description = "合作方ID（关联partner_info.id）")
    @TableField(value = "partner_id")
    private Long partnerId;
}

