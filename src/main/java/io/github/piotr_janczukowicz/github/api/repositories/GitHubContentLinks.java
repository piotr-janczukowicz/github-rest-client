package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubContentLinks(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String git,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String html,
        String self) {
    public GitHubContentLinks {
        requireNonNull(self, "self");
    }
}
