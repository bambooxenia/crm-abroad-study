package com.crm.web.admin.vo.appuser;

import com.crm.model.enums.Gender;
import com.crm.model.enums.ProgressStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Schema(description = "后台端-APP用户列表VO")
public class AppUserListVo {

    @Schema(description = "用户ID")
    private Long id;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "性别")
    private Gender gender;

    @Schema(description = "申请进度状态")
    private ProgressStatus status; // 如果你有专门的 App 用户状态枚举可以替换

    @Schema(description = "注册时间")
    private LocalDateTime createTime;

    @Schema(description = "最近登录时间")
    private LocalDateTime lastLoginTime;
}

