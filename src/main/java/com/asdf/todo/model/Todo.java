package com.asdf.todo.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.NonNull;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

@Data
@NoArgsConstructor
public class Todo {
    private Long id;
    @NonNull private String title;
    private String description;
    private boolean completed;

    @JsonCreator
    public Todo(
        @JsonProperty("id") Long id,
        @JsonProperty("title") @NonNull String title,
        @JsonProperty("description") String description,
        @JsonProperty("completed") Boolean completed) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.completed = Boolean.TRUE.equals(completed);
    }
}
