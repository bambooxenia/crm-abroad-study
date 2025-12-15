package com.crm.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.crm.model.enums.ServiceCategoryCode;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 增值服务分类表
 */
@Schema(description = "增值服务分类表")
@TableName(value = "service_category")
@Data
public class ServiceCategory extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "分类名称，例如：通用服务、留学服务、移民服务")
    @TableField(value = "name")
    private String name;

    @Schema(description = "分类编码")
    @TableField(value = "code")
    private ServiceCategoryCode code;

    @Schema(description = "分类描述")
    @TableField(value = "description")
    private String description;
}
