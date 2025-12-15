//package com.crm.web.admin.schedule;
//
//import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
//import com.crm.model.entity.ContractInfo;
//import com.crm.model.enums.ContractStatus;
//import com.crm.web.admin.service.ContractInfoService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.scheduling.annotation.Scheduled;
//import org.springframework.stereotype.Component;
//
//import java.util.Date;
//
///**
// * 每天 00:00 扫描合同到期并标记为 EXPIRED
// * 说明：
// * 1) 若你的字段名不是 endDate，请改为实际字段（如 contractEndDate）
// * 2) 枚举值请确保包含：SIGNED / WITHDRAWING / EXPIRED；若不同请替换
// */
//@Component
//public class ScheduleTasks {
//
//    @Autowired
//    private ContractInfoService contractInfoService;
//
//    /**
//     * 每日 00:00 执行
//     * cron 表达式：秒 分 时 日 月 星期
//     */
//    @Scheduled(cron = "0 0 0 * * *")
//    public void checkContractStatus() {
//        LambdaUpdateWrapper<ContractInfo> updateWrapper = new LambdaUpdateWrapper<>();
//        // 合同已到期（结束日 <= 今天）
//        updateWrapper.le(ContractInfo::getEndDate, new Date());
//        // 仅对“已签约 / 退约中”等进行过期处理
//        updateWrapper.in(ContractInfo::getStatus, ContractStatus.SIGNED, ContractStatus.WITHDRAWING);
//        // 置为已过期
//        updateWrapper.set(ContractInfo::getStatus, ContractStatus.EXPIRED);
//        contractInfoService.update(updateWrapper);
//    }
//}

