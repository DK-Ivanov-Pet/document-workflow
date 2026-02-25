package com.dmitriy.hateoas.assembler;

import com.dmitriy.dto.page.PageResponse;
import com.dmitriy.hateoas.link.DocumentLinkFactory;
import com.dmitriy.hateoas.model.PageResponseModel;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

/**
 * Ассемблер для создания HATEOAS модели страницы документов.
 */
@Component
@RequiredArgsConstructor
public class PageResponseModelAssembler<T> implements RepresentationModelAssembler<PageResponse<T>, PageResponseModel<T>> {

    private final DocumentLinkFactory documentLinkFactory;

    /**
     * Создает модель страницы документа.
     */
    @Override
    public PageResponseModel<T> toModel(PageResponse<T> entity) {
        PageResponseModel<T> model = new PageResponseModel<>(entity);

        model.add(documentLinkFactory.create());
        model.add(documentLinkFactory.submit());
        model.add(documentLinkFactory.approve());
        model.add(documentLinkFactory.search());

        return model;
    }
}
