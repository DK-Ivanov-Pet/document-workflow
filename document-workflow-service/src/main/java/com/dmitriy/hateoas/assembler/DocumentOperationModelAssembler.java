package com.dmitriy.hateoas.assembler;

import com.dmitriy.hateoas.link.DocumentLinkFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.stereotype.Component;

/**
 * Ассемблер для создания HATEOAS модели операций с документом.
 */
@Component
@RequiredArgsConstructor
public class DocumentOperationModelAssembler {

    private final DocumentLinkFactory documentLinkFactory;

    /**
     * Создает модель операций документа.
     */
    public RepresentationModel<?> toOperation() {
        RepresentationModel<?> model = new RepresentationModel<>();

        model.add(documentLinkFactory.getById());
        model.add(documentLinkFactory.submit());
        model.add(documentLinkFactory.search());

        return model;
    }
}
