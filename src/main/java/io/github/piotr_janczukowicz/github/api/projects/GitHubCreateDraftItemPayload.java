package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCreateDraftItemPayload(
        String title, @Nullable String body) {
    public GitHubCreateDraftItemPayload {
        requireNonNull(title, "title");
    }
}
