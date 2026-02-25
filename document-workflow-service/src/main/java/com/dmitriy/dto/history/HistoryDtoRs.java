package com.dmitriy.dto.history;

import com.dmitriy.dto.author.AuthorDto;
import com.dmitriy.entity.util.ActionType;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;

/**
 * DTO истории документа.
 */
@Data
@AllArgsConstructor
public class HistoryDtoRs {
    private AuthorDto author;
    private ActionType actionType;
    private String comment;
    private Instant createdAt;
}
