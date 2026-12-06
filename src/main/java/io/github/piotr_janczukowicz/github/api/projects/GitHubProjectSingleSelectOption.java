package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubProjectSingleSelectOption(
        String id, GitHubProjectFormattedText name, GitHubProjectFormattedText description, String color) {
    public GitHubProjectSingleSelectOption {
        requireNonNull(id, "id");
        requireNonNull(name, "name");
        requireNonNull(description, "description");
        requireNonNull(color, "color");
    }
}
