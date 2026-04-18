package com.yourcompany.project.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
@Schema(description = "Pagination request parameters")
public class PageRequest {

    @Schema(description = "Page number", example = "1")
    @Min(value = 1, message = "Page number must be greater than or equal to 1")
    private Integer pageNum = 1;

    @Schema(description = "Page size", example = "10")
    @Min(value = 1, message = "Page size must be greater than or equal to 1")
    @Max(value = 100, message = "Page size must be less than or equal to 100")
    private Integer pageSize = 10;

    public int getOffset() {
        return (pageNum - 1) * pageSize;
    }
}
