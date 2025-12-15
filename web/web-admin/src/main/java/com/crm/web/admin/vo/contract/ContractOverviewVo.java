package com.crm.web.admin.vo.contract;

import com.crm.model.entity.ContractInfo; // 你已有 mapper，实体应存在
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "合同概览（按客户聚合）")
@Data
@EqualsAndHashCode(callSuper = true)
public class ContractOverviewVo extends ContractInfo {

    @Schema(description = "客户姓名（client_info.name）")
    private String clientName;

    @Schema(description = "附件数量")
    private Integer fileCount;

    @Schema(description = "最近上传时间（从 contract_file.upload_time 聚合）")
    private LocalDateTime lastUploadTime;

    @Schema(description = "附件清单")
    private List<ContractFileVo> files;
}
