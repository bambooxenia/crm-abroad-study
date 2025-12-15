package com.crm.web.admin.vo.service;

import com.crm.model.entity.ServiceItem;
import com.crm.model.enums.ServiceCategoryCode;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "增值服务-视图（含分类/合作方展示）")
@Data
@EqualsAndHashCode(callSuper = true)
public class ServiceItemVo extends ServiceItem {

    @Schema(description = "分类名称（service_category.name）")
    private String categoryName;

    @Schema(description = "分类编码（service_category.code）")
    private ServiceCategoryCode categoryCode;

    @Schema(description = "合作方名称（partner_info.name）")
    private String partnerName;
}

