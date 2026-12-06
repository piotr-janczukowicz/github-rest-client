package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubUpdateRefPayload(String sha, @Nullable Boolean force) {
    public GitHubUpdateRefPayload {
        requireNonNull(sha, "sha");
    }
}
