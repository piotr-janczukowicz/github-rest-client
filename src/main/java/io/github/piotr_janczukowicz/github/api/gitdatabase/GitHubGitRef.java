package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGitRef(String ref, String nodeId, String url, GitHubGitRefObject object) {
    public GitHubGitRef {
        requireNonNull(ref, "ref");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(url, "url");
        requireNonNull(object, "object");
    }
}
