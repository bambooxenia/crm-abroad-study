package com.crm.web.app.vo.service;


import com.crm.model.enums.ServiceCategoryCode;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "APP可选增值服务")
@Data
public class AppServiceItemVo {
    private Long id;

    private String name;
    private String description;      // 来自 service_item.description
    private BigDecimal price;

    private Long categoryId;
    private String categoryName;
    private ServiceCategoryCode categoryCode;

    @Schema(description = "分类简介（来自 service_category.description）")
    private String categoryIntro;

    private Long partnerId;
    private String partnerName;     // 仅展示名称
}

