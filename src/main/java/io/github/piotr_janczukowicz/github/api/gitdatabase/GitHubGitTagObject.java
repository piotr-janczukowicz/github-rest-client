package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGitTagObject(String sha, String type, String url) {
    public GitHubGitTagObject {
        requireNonNull(sha, "sha");
        requireNonNull(type, "type");
        requireNonNull(url, "url");
    }
}
