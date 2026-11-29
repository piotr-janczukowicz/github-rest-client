package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubPullRequestMinimalRepo(long id, String url, String name) {
    public GitHubPullRequestMinimalRepo {
        requireNonNull(url, "url");
        requireNonNull(name, "name");
    }
}
