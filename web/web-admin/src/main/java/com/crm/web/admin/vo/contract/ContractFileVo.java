package com.crm.web.admin.vo.contract;

import com.crm.model.entity.ContractFile;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "合同附件-视图")
@Data
@EqualsAndHashCode(callSuper = true)
public class ContractFileVo extends ContractFile {

    @Schema(description = "合同编号（contract_info.contract_number）")
    private String contractNumber;

    @Schema(description = "合同标题（contract_info.title）")
    private String contractTitle;

    @Schema(description = "上传人姓名（admin_user.name）")
    private String uploadUserName;
}

