package com.crm.web.admin.controller.system;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.crm.common.result.Result;
import com.crm.model.enums.AdminRole;
import com.crm.web.admin.service.SystemUserService;
import com.crm.web.admin.vo.system.AdminUserBriefVo;
import com.crm.web.admin.vo.system.AdminUserCreateVo;
import com.crm.web.admin.vo.system.AdminUserDetailVo;
import com.crm.web.admin.vo.system.AdminUserUpdateVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@Tag(name = "系统用户管理", description = "后台系统用户的增删改查")
@RestController
@RequestMapping("/admin/system/user")
public class SystemUserController {

    @Autowired
    private SystemUserService systemUserService;

    @Operation(summary = "分页列表")
    @GetMapping("/page")
    public Result<IPage<AdminUserBriefVo>> page(
            @Parameter(description = "页码(从1开始)") @RequestParam @Min(1) int pageNo,
            @Parameter(description = "每页数量") @RequestParam @Min(1) int pageSize,
            @Parameter(description = "关键词（用户名/姓名）") @RequestParam(required = false) String keyword,
            @Parameter(description = "角色过滤") @RequestParam(required = false) AdminRole role
    ) {
        IPage<AdminUserBriefVo> page = systemUserService.page(pageNo, pageSize, keyword, role);
        return Result.ok(page);
    }

    @Operation(summary = "查询详情")
    @GetMapping("/{id}")
    public Result<AdminUserDetailVo> getById(@PathVariable Long id) {
        return Result.ok(systemUserService.getDetailById(id));
    }


    @Operation(summary = "新建用户（仅 ADMIN）")
    @PostMapping
    public Result<Long> create(@Valid @RequestBody AdminUserCreateVo req) {
        return Result.ok(systemUserService.create(req));
    }

    @Operation(summary = "更新用户（仅 ADMIN）")
    @PutMapping("/{id}")
    public Result<Boolean> update(@PathVariable Long id, @Valid @RequestBody AdminUserUpdateVo req) {
        return Result.ok(systemUserService.update(id, req));
    }

    @Operation(summary = "删除用户（仅 ADMIN，软删）")
    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        return Result.ok(systemUserService.delete(id));
    }
}
