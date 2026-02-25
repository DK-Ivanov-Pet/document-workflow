package com.dmitriy.hateoas.link;

import com.dmitriy.controller.DocumentController;
import org.springframework.hateoas.Link;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

/**
 * Фабрика ссылок для HATEOAS моделей документов.
 */
@Component
public class DocumentLinkFactory {

    public Link create() {
        return linkTo(methodOn(DocumentController.class).create(null)).withRel("create");
    }

    public Link getById() {
        return linkTo(methodOn(DocumentController.class).getById(0)).withRel("byId");
    }

    public Link getAllByIds() {
        return linkTo(methodOn(DocumentController.class).getAllByIds(null, null)).withRel("allByIds");
    }

    public Link submit() {
        return linkTo(methodOn(DocumentController.class).submit(null)).withRel("submit");
    }

    public Link approve() {
        return linkTo(methodOn(DocumentController.class).approve(null)).withRel("approve");
    }

    public Link search() {
        return linkTo(methodOn(DocumentController.class).search(null)).withRel("search");
    }
}
