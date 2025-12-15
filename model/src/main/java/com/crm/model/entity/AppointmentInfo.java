package com.crm.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.crm.model.enums.ProgressStatus;
import com.crm.model.enums.AppointmentStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 预约咨询表
 */
@Schema(description = "预约咨询表")
@TableName(value = "appointment_info")
@Data
public class AppointmentInfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "客户ID（关联client_info.id）")
    @TableField(value = "client_id")
    private Long clientId;

    @Schema(description = "增值服务ID（关联service_item.id，可选）")
    @TableField(value = "service_id")
    private Long serviceId;

    @Schema(description = "预约时间")
    @TableField(value = "appointment_time")
    private LocalDateTime appointmentTime;

    @Schema(description = "预约备注")
    @TableField(value = "notes")
    private String notes;

    @Schema(description = "申请进度状态")
    @TableField(value = "progress_status")
    private ProgressStatus progressStatus;

    @Schema(description = "预约状态")
    @TableField(value = "status")
    private AppointmentStatus status;
}

