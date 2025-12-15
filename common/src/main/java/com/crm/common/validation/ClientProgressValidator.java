package com.crm.common.validation;

import com.crm.common.result.ResultCodeEnum;

/**
 * 客户进度校验工具：
 * - 校验 businessType(STUDY/IMMIGRATION) 与 progressStatus 的相容性
 * - 可用于创建/更新前的统一校验
 */
public final class ClientProgressValidator {

    private ClientProgressValidator() {}

    // ---- 业务类型 ----
    public static final String STUDY = "STUDY";
    public static final String IMMIGRATION = "IMMIGRATION";

    // ---- 进度状态 ----
    public static final String CONSULTATION = "CONSULTATION";
    public static final String SIGNED = "SIGNED";
    public static final String LANGUAGE_COURSE_DONE = "LANGUAGE_COURSE_DONE";   // 留学专属
    public static final String COMPANY_REGISTERED   = "COMPANY_REGISTERED";     // 移民专属
    public static final String VISA_GRANTED         = "VISA_GRANTED";
    public static final String ARRIVED              = "ARRIVED";

    /**
     * 若进度为空，创建时默认回退为 CONSULTATION；否则原样返回。
     */
    public static String normalizeProgress(String progressStatus) {
        return (progressStatus == null || progressStatus.isBlank()) ? CONSULTATION : progressStatus;
    }

    /**
     * 判断给定 businessType 与 progressStatus 是否相容。
     * - STUDY 允许：CONSULTATION / SIGNED / LANGUAGE_COURSE_DONE / VISA_GRANTED / ARRIVED
     * - IMMIGRATION 允许：CONSULTATION / SIGNED / COMPANY_REGISTERED / VISA_GRANTED / ARRIVED
     * - 任何其他组合均为非法
     */
    public static boolean isAllowed(String businessType, String progressStatus) {
        if (businessType == null || progressStatus == null) return false;
        switch (businessType) {
            case STUDY:
                return progressStatus.equals(CONSULTATION)
                        || progressStatus.equals(SIGNED)
                        || progressStatus.equals(LANGUAGE_COURSE_DONE)
                        || progressStatus.equals(VISA_GRANTED)
                        || progressStatus.equals(ARRIVED);
            case IMMIGRATION:
                return progressStatus.equals(CONSULTATION)
                        || progressStatus.equals(SIGNED)
                        || progressStatus.equals(COMPANY_REGISTERED)
                        || progressStatus.equals(VISA_GRANTED)
                        || progressStatus.equals(ARRIVED);
            default:
                return false;
        }
    }

    /**
     * 与 {@link #isAllowed} 相同，但不合法时抛出 IllegalArgumentException。
     * 建议在 Service 写法里直接调用该方法做“快刀斩乱麻”的业务校验。
     */
    public static void assertAllowed(String businessType, String progressStatus) {
        if (!isAllowed(businessType, progressStatus)) {
            // 这里抛出一个带业务语义的信息，交由你的全局异常处理器转换为 ResultCodeEnum.PARAM_ERROR(202)
            throw new IllegalArgumentException("进度与业务类型不相容：businessType=" + businessType
                    + ", progressStatus=" + progressStatus + ", code=" + ResultCodeEnum.PARAM_ERROR.getCode());
        }
    }
}

