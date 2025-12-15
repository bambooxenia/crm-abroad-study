package com.crm.web.app.vo.contract;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "APP合同附件（去除上传人等后台字段）")
@Data
public class AppContractFileVo {
    private Long id;            // contract_file.id
    private Long contractId;    // 归属合同
    private String fileName;
    private String fileUrl;
    private String fileType;
    private LocalDateTime uploadTime;
}

