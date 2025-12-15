package com.crm.web.admin.vo.client;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 客户管理 - 列表VO
 * 对应 client_info 表的主要字段，用于列表页展示。
 */
@Data
@Schema(name = "ClientListVO", description = "客户列表数据")
public class ClientListVo {

    @Schema(description = "客户ID")
    private Long id;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "性别（MALE/FEMALE）")
    private String gender;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "来源渠道")
    private String sourceChannel;

    @Schema(description = "业务类型（STUDY/IMMIGRATION）")
    private String businessType;

    @Schema(description = "申请进度")
    private String progressStatus;

    @Schema(description = "归属员工ID")
    private Long staffId;

    @Schema(description = "是否已删除（0否 1是）")
    private Integer isDeleted;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}
