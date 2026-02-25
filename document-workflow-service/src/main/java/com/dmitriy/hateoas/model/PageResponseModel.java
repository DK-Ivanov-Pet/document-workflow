package com.dmitriy.hateoas.model;

import com.dmitriy.dto.page.PageResponse;
import lombok.Getter;
import lombok.Setter;
import org.springframework.hateoas.RepresentationModel;

import java.util.List;

/**
 * HATEOAS модель страницы документов.
 */
@Getter
@Setter
public class PageResponseModel<T> extends RepresentationModel<PageResponseModel<T>> {
    private List<T> content;
    private int page;
    private int size;
    private long totalElements;
    private int totalPages;
    private boolean hasNext;
    private boolean hasPrevious;

    public PageResponseModel(PageResponse<T> pageResponse) {
        this.content = pageResponse.getContent();
        this.page = pageResponse.getPage();
        this.size = pageResponse.getSize();
        this.totalElements = pageResponse.getTotalElements();
        this.totalPages = pageResponse.getTotalPages();
        this.hasNext = pageResponse.isHasNext();
        this.hasPrevious = pageResponse.isHasPrevious();
    }
}
