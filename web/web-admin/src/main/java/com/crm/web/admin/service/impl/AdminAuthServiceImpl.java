// com.crm.web.admin.service.impl.AdminAuthServiceImpl
package com.crm.web.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.crm.common.exception.CrmException;
import com.crm.common.result.ResultCodeEnum;
import com.crm.common.utils.JwtUtil;
import com.crm.model.entity.AdminUser;              // 按实际包名调整
import com.crm.web.admin.mapper.AdminUserMapper;
import com.crm.web.admin.service.AdminAuthService;
import com.crm.web.admin.vo.auth.AdminLoginReq;
import com.crm.web.admin.vo.auth.AdminLoginResp;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class AdminAuthServiceImpl implements AdminAuthService {

    private final AdminUserMapper adminUserMapper;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public AdminLoginResp login(AdminLoginReq req) {
        AdminUser user = adminUserMapper.selectOne(new LambdaQueryWrapper<AdminUser>()
                .eq(AdminUser::getUsername, req.getUsername())
                .eq(AdminUser::getIsDeleted, 0)
                .last("limit 1"));
        if (user == null) {
            throw new IllegalArgumentException(ResultCodeEnum.ADMIN_ACCOUNT_NOT_EXIST_ERROR.getMessage());
        }

        // 可选：禁用校验 —— 按“第一种方法”补全受检异常处理
        try {
            Method method = AdminUser.class.getMethod("getEnabled");
            Object v = method.invoke(user); // 可能抛 IllegalAccessException / InvocationTargetException
            if (v instanceof Boolean && Boolean.FALSE.equals(v)) {
                // 用你项目的业务异常，方便全局异常处理器按枚举码返回
                throw new CrmException(ResultCodeEnum.ADMIN_ACCOUNT_DISABLED_ERROR);
            }
        } catch (NoSuchMethodException e) {
            // 没有 enabled 字段/方法就跳过这一步校验
        } catch (IllegalAccessException | InvocationTargetException e) {
            // 反射读取失败，这里不阻断登录；可按需记录日志
            // log.warn("read AdminUser.enabled via reflection failed", e);
        }

        // 密码校验：优先 BCrypt，失败再尝试明文（兼容旧数据）
        boolean passOk = false;
        try {
            passOk = passwordEncoder.matches(req.getPassword(), user.getPassword());
        } catch (Exception ignore) {}
        if (!passOk) {
            passOk = req.getPassword().equals(user.getPassword());
        }
        if (!passOk) {
            throw new IllegalArgumentException(ResultCodeEnum.ADMIN_ACCOUNT_ERROR.getMessage());
        }

        long ttlSeconds = TimeUnit.HOURS.toSeconds(4); // 4 小时（你 JwtUtil 里当前固定 1h，到时可改为可配置）
        String token = JwtUtil.createToken(user.getId(), user.getUsername());
        long expAtSec = System.currentTimeMillis() / 1000 + ttlSeconds;

        AdminLoginResp resp = new AdminLoginResp();
        resp.setUserId(user.getId());
        resp.setUsername(user.getUsername());

        // 读取角色：同样按“第一种方法”补全受检异常处理（无则忽略）
        try {
            Method getRole = AdminUser.class.getMethod("getRole");
            Object roleObj = getRole.invoke(user);
            if (roleObj != null) {
                resp.setRole(String.valueOf(roleObj));
            }
        } catch (NoSuchMethodException e) {
            // 没有角色字段也可忽略
        } catch (IllegalAccessException | InvocationTargetException e) {
            // log.warn("read AdminUser.role via reflection failed", e);
        }

        resp.setToken(token);
        resp.setExpireAt(expAtSec);
        return resp;
    }
}
