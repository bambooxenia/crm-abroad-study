package com.crm.web.admin.controller.client;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.crm.common.result.Result;
import com.crm.common.result.ResultCodeEnum;
import com.crm.web.admin.service.AdminClientService;
import com.crm.web.admin.vo.client.ClientCreateReq;
import com.crm.web.admin.vo.client.ClientDetailVo;
import com.crm.web.admin.vo.client.ClientListVo;
import com.crm.web.admin.vo.client.ClientUpdateReq;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Validated
@Tag(name = "客户管理", description = "后台客户的增删改查")
@RestController
@RequestMapping("/admin/client")
public class AdminClientController {

    @Autowired
    private AdminClientService clientService;

    @Operation(summary = "分页列表")
    @GetMapping("/page")
    public Result<IPage<ClientListVo>> page(
            @Parameter(description = "页码(从1开始)") @RequestParam @Min(1) int pageNo,
            @Parameter(description = "每页数量(1~100)") @RequestParam @Min(1) @Max(100) int pageSize,

            @Parameter(description = "姓名（模糊）") @RequestParam(required = false) String name,
            @Parameter(description = "手机号（精确）") @RequestParam(required = false) String phone,
            @Parameter(description = "业务类型：STUDY/IMMIGRATION") @RequestParam(required = false) String businessType,
            @Parameter(description = "进度：CONSULTATION/SIGNED/LANGUAGE_COURSE_DONE/COMPANY_REGISTERED/VISA_GRANTED/ARRIVED")
            @RequestParam(required = false) String progressStatus,
            @Parameter(description = "来源渠道") @RequestParam(required = false) String sourceChannel,
            @Parameter(description = "员工ID（仅 ADMIN 可用）") @RequestParam(required = false) Long staffId,

            @Parameter(description = "创建时间起（yyyy-MM-dd HH:mm:ss）")
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime createdFrom,
            @Parameter(description = "创建时间止（yyyy-MM-dd HH:mm:ss）")
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime createdTo,

            @Parameter(description = "是否包含软删（仅 ADMIN 可用），默认 false")
            @RequestParam(required = false, defaultValue = "false") Boolean includeDeleted
    ) {
        // 可选：时间范围兜底（保持和你之前风格一致）
        if (createdFrom != null && createdTo != null && createdFrom.isAfter(createdTo)) {
            return Result.fail(ResultCodeEnum.PARAM_ERROR);
        }
        return Result.ok(clientService.page(pageNo, pageSize, name, phone, businessType, progressStatus,
                sourceChannel, staffId, createdFrom, createdTo, includeDeleted));
    }

    @Operation(summary = "查询详情")
    @GetMapping("/{id}")
    public Result<ClientDetailVo> getById(@PathVariable Long id) {
        return Result.ok(clientService.getDetailById(id));
    }

    @Operation(summary = "新增客户（ADMIN/STAFF：STAFF 仅能创建归属自己）")
    @PostMapping
    public Result<Long> create(@Valid @RequestBody ClientCreateReq req) {
        return Result.ok(clientService.create(req));
    }

    @Operation(summary = "更新客户（并发锁：updateTime；staffId 仅 ADMIN 可改）")
    @PutMapping("/{id}")
    public Result<Boolean> update(@PathVariable Long id, @Valid @RequestBody ClientUpdateReq req) {
        return Result.ok(clientService.update(id, req));
    }
//
//    @Operation(summary = "删除客户（软删）")
//    @DeleteMapping("/{id}")
//    public Result<Boolean> delete(@PathVariable Long id) {
//        return Result.ok(clientService.delete(id));

}
