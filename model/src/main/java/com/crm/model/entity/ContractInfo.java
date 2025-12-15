package com.crm.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.crm.model.enums.ContractStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 合同记录表
 */
@Schema(description = "合同记录表")
@TableName(value = "contract_info")
@Data
public class ContractInfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "客户ID（关联client_info.id）")
    @TableField(value = "client_id")
    private Long clientId;

    @Schema(description = "合同编号")
    @TableField(value = "contract_number")
    private String contractNumber;

    @Schema(description = "合同标题")
    @TableField(value = "title")
    private String title;

    @Schema(description = "签署日期")
    @TableField(value = "sign_date")
    private LocalDate signDate;

    @Schema(description = "合同开始日期")
    @TableField(value = "start_date")
    private LocalDate startDate;

    @Schema(description = "合同结束日期")
    @TableField(value = "end_date")
    private LocalDate endDate;

    @Schema(description = "合同金额")
    @TableField(value = "amount")
    private BigDecimal amount;

    @Schema(description = "合同状态")
    @TableField(value = "status")
    private ContractStatus status;

    @Schema(description = "备注信息")
    @TableField(value = "notes")
    private String notes;
}

