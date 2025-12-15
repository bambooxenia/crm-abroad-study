package com.crm.web.admin.vo.appuser;

import com.crm.model.enums.BusinessType;
import com.crm.web.admin.vo.appointment.AppointmentBriefVo;
import com.crm.web.admin.vo.contract.ContractOverviewVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "后台端-APP用户详情VO")
public class AppUserDetailVo extends AppUserListVo {

    @Schema(description = "联系方式（微信、LINE、邮箱等）")
    private String contactInfo;

    @Schema(description = "业务类型")
    private BusinessType businessType;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "预约记录")
    private List<AppointmentBriefVo> appointments;

    @Schema(description = "合同信息")
    private List<ContractOverviewVo> contracts;
}

