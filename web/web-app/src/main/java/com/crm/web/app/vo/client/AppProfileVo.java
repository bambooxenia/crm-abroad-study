package com.crm.web.app.vo.client;


import com.crm.model.enums.BusinessType;
import com.crm.model.enums.Gender;
import com.crm.model.enums.ProgressStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "APP个人资料（展示给客户自己）")
@Data
public class AppProfileVo {
    private Long id;
    private String name;
    private Gender gender;
    private String phone;
    private String contactInfo;
    private String sourceChannel;

    private BusinessType businessType;
    private ProgressStatus progressStatus;

    // 留学专属
    private String intendedMajor;
    private String currentEducation;
    private String japaneseLevel;

    // 移民专属
    private String investmentDirection;
    private String familyStatus;

    // 顾问信息（脱敏）
    private String staffName;
    private String staffContactInfo;

    @Schema(description = "业务简介（按 businessType 返回：留学/移民）")
    private String businessIntro;
}
