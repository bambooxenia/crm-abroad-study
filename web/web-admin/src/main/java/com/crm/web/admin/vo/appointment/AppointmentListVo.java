package com.crm.web.admin.vo.appointment;

import com.crm.model.entity.AppointmentInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "预约-列表视图")
@Data
@EqualsAndHashCode(callSuper = true)
public class AppointmentListVo extends AppointmentInfo {

    @Schema(description = "客户姓名（client_info.name）")
    private String clientName;

    @Schema(description = "客户手机号（client_info.phone）")
    private String clientPhone;

    @Schema(description = "服务名称（service_item.name，可选）")
    private String serviceName;

    @Schema(description = "对接工作人员姓名（由 client_info.staff_id → admin_user.name）")
    private String staffName;
}

