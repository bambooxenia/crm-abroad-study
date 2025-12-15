package com.crm.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 合同附件表
 */
@Schema(description = "合同附件表")
@TableName(value = "contract_file")
@Data
public class ContractFile extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "合同ID（关联contract_info.id）")
    @TableField(value = "contract_id")
    private Long contractId;

    @Schema(description = "文件原始名称")
    @TableField(value = "file_name")
    private String fileName;

    @Schema(description = "文件在MinIO的访问URL或存储Key")
    @TableField(value = "file_url")
    private String fileUrl;

    @Schema(description = "文件类型（如pdf、jpg、png等）")
    @TableField(value = "file_type")
    private String fileType;

    @Schema(description = "上传人ID（关联admin_user.id）")
    @TableField(value = "upload_user_id")
    private Long uploadUserId;

    @Schema(description = "上传时间")
    @TableField(value = "upload_time")
    private LocalDateTime uploadTime;
}

