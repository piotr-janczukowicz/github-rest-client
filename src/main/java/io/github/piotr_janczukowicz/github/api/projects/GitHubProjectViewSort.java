package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonFormat(shape = JsonFormat.Shape.ARRAY)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({"field_id", "direction"})
public record GitHubProjectViewSort(long fieldId, GitHubProjectViewSortDirection direction) {
    public GitHubProjectViewSort {
        requireNonNull(direction, "direction");
    }
}
