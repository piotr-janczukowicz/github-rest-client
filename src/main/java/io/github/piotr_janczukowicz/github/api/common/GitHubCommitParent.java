package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCommitParent(
        String sha, String url, @Nullable String htmlUrl) {
    public GitHubCommitParent {
        requireNonNull(sha, "sha");
        requireNonNull(url, "url");
    }
}
