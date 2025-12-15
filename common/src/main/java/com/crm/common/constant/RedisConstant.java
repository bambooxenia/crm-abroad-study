package com.crm.common.constant;

/**
 * Redis Key 常量定义
 * <p>
 * 统一管理项目中所有 Redis Key 前缀和 TTL（秒），
 * 命名规范：模块:业务:标识（统一小写，冒号分隔）
 */
public class RedisConstant {

    /** -------------------- 后台用户登录 -------------------- */

    /** 后台管理员登录 Token 前缀，Key 示例：admin:login:1001 */
    public static final String ADMIN_LOGIN_PREFIX = "admin:login:";
    /** 后台管理员登录验证码前缀，Key 示例：admin:login:captcha:username */
    public static final String ADMIN_LOGIN_CAPTCHA_PREFIX = "admin:login:captcha:";
    /** 后台管理员登录验证码有效期（秒） */
    public static final int ADMIN_LOGIN_CAPTCHA_TTL_SEC = 60;
    public static final String CACHE_PREFIX = "cache:";

    /** -------------------- 业务数据缓存 -------------------- */

    /** 预约咨询缓存前缀，Key 示例：appointment:info:3001 */
    public static final String APPOINTMENT_INFO_PREFIX = "appointment:info:";
    /** 合同信息缓存前缀，Key 示例：contract:info:4001 */
    public static final String CONTRACT_INFO_PREFIX = "contract:info:";
    /** 合同附件缓存前缀，Key 示例：contract:file:5001 */
    public static final String CONTRACT_FILE_PREFIX = "contract:file:";
    /** 增值服务分类缓存前缀，Key 示例：service:category:1 */
    public static final String SERVICE_CATEGORY_PREFIX = "service:category:";
    /** 增值服务项目缓存前缀，Key 示例：service:item:1001 */
    public static final String SERVICE_ITEM_PREFIX = "service:item:";
    /** 合作方信息缓存前缀，Key 示例：partner:info:8001 */
    public static final String PARTNER_INFO_PREFIX = "partner:info:";

    /** -------------------- 通用数据字典缓存 -------------------- */

    /** 通用数据字典缓存前缀，Key 示例：common:dict:gender */
    public static final String COMMON_DICT_PREFIX = "common:dict:";

    private RedisConstant() {
        // 工具类，禁止实例化
    }
}
