package com.crm.web.admin.vo.client;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

/**
 * 客户管理 - 创建请求VO
 */
@Data
@Schema(name = "ClientCreateReq", description = "创建客户请求体")
public class ClientCreateReq {

    @Schema(description = "姓名", required = true)
    @NotBlank(message = "姓名不能为空")
    @Size(max = 50, message = "姓名长度不能超过50个字符")
    private String name;

    @Schema(description = "性别（MALE/FEMALE）", required = true)
    @NotBlank(message = "性别不能为空")
    @Pattern(regexp = "MALE|FEMALE", message = "性别取值非法")
    private String gender;

    @Schema(description = "手机号", required = true)
    @NotBlank(message = "手机号不能为空")
    @Size(max = 20, message = "手机号长度不能超过20个字符")
    private String phone;

    @Schema(description = "业务类型（STUDY/IMMIGRATION）", required = true)
    @NotBlank(message = "业务类型不能为空")
    @Pattern(regexp = "STUDY|IMMIGRATION", message = "业务类型取值非法")
    private String businessType;

    @Schema(description = "归属员工ID（STAFF只能传自己）", required = true)
    @NotNull(message = "归属员工ID不能为空")
    private Long staffId;

    @Schema(description = "联系方式（微信、LINE、邮箱等）")
    @Size(max = 100, message = "联系方式长度不能超过100个字符")
    private String contactInfo;

    @Schema(description = "来源渠道")
    @Size(max = 50, message = "来源渠道长度不能超过50个字符")
    private String sourceChannel;

    @Schema(description = "申请进度")
    @Pattern(regexp = "CONSULTATION|SIGNED|LANGUAGE_COURSE_DONE|COMPANY_REGISTERED|VISA_GRANTED|ARRIVED",
            message = "申请进度取值非法")
    private String progressStatus;

    // 留学专属
    @Schema(description = "意向专业（仅留学）")
    @Size(max = 100, message = "意向专业长度不能超过100个字符")
    private String intendedMajor;

    @Schema(description = "当前学历（仅留学）")
    @Size(max = 50, message = "当前学历长度不能超过50个字符")
    private String currentEducation;

    @Schema(description = "日语水平（仅留学）")
    @Size(max = 50, message = "日语水平长度不能超过50个字符")
    private String japaneseLevel;

    // 移民专属
    @Schema(description = "投资/创业方向（仅移民）")
    @Size(max = 100, message = "投资/创业方向长度不能超过100个字符")
    private String investmentDirection;

    @Schema(description = "家庭状况（仅移民）")
    @Size(max = 200, message = "家庭状况长度不能超过200个字符")
    private String familyStatus;
}
