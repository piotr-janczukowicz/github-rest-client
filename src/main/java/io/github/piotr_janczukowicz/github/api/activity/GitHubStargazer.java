package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubStargazer(
        Instant starredAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser user) {
    public GitHubStargazer {
        requireNonNull(starredAt, "starredAt");
    }
}
