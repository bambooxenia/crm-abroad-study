package com.crm.web.admin.vo.partner;

import com.crm.model.entity.PartnerInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "合作方-视图")
@Data
@EqualsAndHashCode(callSuper = true)
public class PartnerVo extends PartnerInfo {

    @Schema(description = "绑定服务数量（来自 service_item.partner_id 统计）")
    private Integer serviceCount;
}
