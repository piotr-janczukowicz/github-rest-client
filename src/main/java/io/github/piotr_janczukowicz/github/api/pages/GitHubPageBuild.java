package io.github.piotr_janczukowicz.github.api.pages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubPageBuild(
        String url,
        String status,
        GitHubPageBuildError error,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser pusher,
        String commit,
        int duration,
        Instant createdAt,
        Instant updatedAt) {
    public GitHubPageBuild {
        requireNonNull(url, "url");
        requireNonNull(status, "status");
        requireNonNull(error, "error");
        requireNonNull(commit, "commit");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
