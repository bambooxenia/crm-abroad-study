package com.crm.web.app.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "APP全局简介/关于我们")
@Data
public class AppIntroVo {
    private String title;
    private String content;        // 纯文本或HTML
    private LocalDateTime updatedAt;
}

