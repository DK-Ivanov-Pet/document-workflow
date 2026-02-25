package com.dmitriy.hateoas.assembler;

import com.dmitriy.dto.document.DocumentSingleDtoRs;
import com.dmitriy.hateoas.link.DocumentLinkFactory;
import com.dmitriy.hateoas.model.DocumentSingleModel;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

/**
 * Ассемблер для создания HATEOAS модели одного документа.
 */
@Component
@RequiredArgsConstructor
public class DocumentSingleModelAssembler implements RepresentationModelAssembler<DocumentSingleDtoRs, DocumentSingleModel> {

    private final DocumentLinkFactory documentLinkFactory;

    /**
     * Создает модель одиночного документа.
     */
    @Override
    public DocumentSingleModel toModel(DocumentSingleDtoRs entity) {
        DocumentSingleModel model = new DocumentSingleModel(entity);

        model.add(documentLinkFactory.getById());
        model.add(documentLinkFactory.submit());
        model.add(documentLinkFactory.approve());
        model.add(documentLinkFactory.search());

        return model;
    }
}
