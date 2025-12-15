package com.crm.web.admin.vo.system;

import com.crm.model.enums.AdminRole;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "后台用户")
@Data
public class AdminUserBriefVo {
    @Schema(description = "管理员ID")
    private Long id;

    @Schema(description = "登录用户名")
    private String username;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "权限")
    private AdminRole role;


}


