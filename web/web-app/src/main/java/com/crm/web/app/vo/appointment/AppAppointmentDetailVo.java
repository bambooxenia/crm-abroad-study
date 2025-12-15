package com.crm.web.app.vo.appointment;


import com.crm.model.enums.AppointmentStatus;
import com.crm.model.enums.ProgressStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "APP预约详情")
@Data
public class AppAppointmentDetailVo {
    private Long id;
    private LocalDateTime appointmentTime;
    private AppointmentStatus status;
    private ProgressStatus progressStatus;

    private String notes;

    // 展示信息
    private String serviceName;
    private String consultantName;        // 顾问（后台工作人员）姓名
    private String consultantContactInfo; // 顾问联系方式
}

