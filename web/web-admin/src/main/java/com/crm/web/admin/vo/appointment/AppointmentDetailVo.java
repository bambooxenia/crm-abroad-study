package com.crm.web.admin.vo.appointment;

import com.crm.model.entity.AppointmentInfo;
import com.crm.web.admin.vo.system.AdminUserBriefVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "预约-详情视图")
@Data
@EqualsAndHashCode(callSuper = true)
public class AppointmentDetailVo extends AppointmentInfo {

    @Schema(description = "客户姓名")
    private String clientName;

    @Schema(description = "客户手机号")
    private String clientPhone;

    @Schema(description = "服务名称（若有）")
    private String serviceName;

    @Schema(description = "对接工作人员")
    private AdminUserBriefVo staff;
}

