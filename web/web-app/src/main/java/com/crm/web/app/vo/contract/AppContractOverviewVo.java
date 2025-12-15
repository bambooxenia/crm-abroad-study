package com.crm.web.app.vo.contract;

import com.crm.model.enums.ContractStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Schema(description = "APP合同概览（单份）")
@Data
public class AppContractOverviewVo {
    private Long id;                 // contract_info.id
    private String contractNumber;
    private String title;
    private LocalDate signDate;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal amount;
    private ContractStatus status;

    @Schema(description = "附件数量")
    private Integer fileCount;

    @Schema(description = "最近一次上传时间")
    private LocalDateTime lastUploadTime;
}

