package com.crm.web.app.vo.auth;

import com.crm.model.enums.BusinessType;
import com.crm.model.enums.Gender;
import com.crm.model.enums.ProgressStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "APP当前用户信息")
@Data
public class AppCurrentUserVo {
    private Long clientId;
    private String name;
    private Gender gender;
    private String phone;
    private String contactInfo;

    private BusinessType businessType;
    private ProgressStatus progressStatus;

    @Schema(description = "我的顾问姓名")
    private String staffName;
    @Schema(description = "我的顾问联系方式")
    private String staffContactInfo;

    @Schema(description = "业务简介（按 businessType 返回：留学/移民）")
    private String businessIntro;
}

