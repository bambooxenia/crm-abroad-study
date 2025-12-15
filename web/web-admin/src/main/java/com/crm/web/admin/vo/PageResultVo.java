package com.crm.web.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Collections;
import java.util.List;

@Data
@Schema(description = "通用分页结果")
public class PageResultVo<T> {

    @Schema(description = "当前页码(从1开始)")
    private int pageNo;

    @Schema(description = "每页大小")
    private int pageSize;

    @Schema(description = "总记录数")
    private long total;

    @Schema(description = "当前页数据")
    private List<T> records;

    public static <T> PageResultVo<T> of(int pageNo, int pageSize, long total, List<T> records) {
        PageResultVo<T> vo = new PageResultVo<>();
        vo.setPageNo(pageNo);
        vo.setPageSize(pageSize);
        vo.setTotal(total);
        vo.setRecords(records);
        return vo;
    }

    public static <T> PageResultVo<T> empty(int pageNo, int pageSize) {
        return of(pageNo, pageSize, 0L, Collections.emptyList());
    }
}

