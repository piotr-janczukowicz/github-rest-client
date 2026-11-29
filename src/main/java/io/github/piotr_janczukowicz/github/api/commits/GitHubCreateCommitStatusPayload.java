package io.github.piotr_janczukowicz.github.api.commits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateCommitStatusPayload(
        GitHubCommitStatusState state,
        @Nullable OptionalNull<String> targetUrl,
        @Nullable OptionalNull<String> description,
        @Nullable String context) {
    public GitHubCreateCommitStatusPayload {
        requireNonNull(state, "state");
    }
}
