package com.crm.web.admin.vo.appointment;

import com.crm.model.enums.AppointmentStatus;
import com.crm.model.enums.ProgressStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "预约-精简信息")
@Data
public class AppointmentBriefVo {
    private Long id;

    @Schema(description = "预约时间")
    private LocalDateTime appointmentTime;

    @Schema(description = "预约状态")
    private AppointmentStatus status;

    @Schema(description = "进度状态")
    private ProgressStatus progressStatus;

    @Schema(description = "备注")
    private String notes;
}

