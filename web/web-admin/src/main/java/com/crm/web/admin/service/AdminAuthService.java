// com.crm.web.admin.service.auth.AdminAuthService
package com.crm.web.admin.service;

import com.crm.web.admin.vo.auth.AdminLoginReq;
import com.crm.web.admin.vo.auth.AdminLoginResp;

public interface AdminAuthService {
    AdminLoginResp login(AdminLoginReq req);
}
