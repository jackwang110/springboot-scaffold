package com.yourcompany.project.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
@Schema(description = "Paginated response")
public class PageResponse<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "Records")
    private List<T> records;

    @Schema(description = "Total records")
    private Long total;

    @Schema(description = "Current page number")
    private Integer pageNum;

    @Schema(description = "Page size")
    private Integer pageSize;

    @Schema(description = "Total pages")
    private Integer totalPages;

    @Schema(description = "Has next page")
    private Boolean hasNext;

    @Schema(description = "Has previous page")
    private Boolean hasPrevious;

    public static <T> PageResponse<T> of(List<T> records, Long total, Integer pageNum, Integer pageSize) {
        PageResponse<T> response = new PageResponse<>();
        response.setRecords(records);
        response.setTotal(total);
        response.setPageNum(pageNum);
        response.setPageSize(pageSize);
        response.setTotalPages((int) Math.ceil((double) total / pageSize));
        response.setHasNext(pageNum * pageSize < total);
        response.setHasPrevious(pageNum > 1);
        return response;
    }
}
