package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGitCommitParent(String sha, String url, String htmlUrl) {
    public GitHubGitCommitParent {
        requireNonNull(sha, "sha");
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
    }
}
