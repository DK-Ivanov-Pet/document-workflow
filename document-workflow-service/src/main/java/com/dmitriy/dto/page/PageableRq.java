package com.dmitriy.dto.page;

import com.dmitriy.dto.page.util.SortDirection;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * DTO запроса с пагинацией.
 */
@Data
public class PageableRq {

    @Min(0)
    private int page = 0;

    @Min(1)
    @Max(100)
    private int size = 20;

    private String sort = "id";

    @NotNull
    private SortDirection direction = SortDirection.ASC;
}
