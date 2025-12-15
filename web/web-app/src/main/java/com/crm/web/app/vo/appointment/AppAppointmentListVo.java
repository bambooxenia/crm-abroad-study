package com.crm.web.app.vo.appointment;


import com.crm.model.enums.AppointmentStatus;
import com.crm.model.enums.ProgressStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "APP预约列表项")
@Data
public class AppAppointmentListVo {
    private Long id;
    private LocalDateTime appointmentTime;
    private AppointmentStatus status;
    private ProgressStatus progressStatus;

    @Schema(description = "关联的服务名称（如有）")
    private String serviceName;
}

