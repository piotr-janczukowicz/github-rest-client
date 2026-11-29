package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCommitDetail(
        String url,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubGitUser author,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubGitUser committer,
        String message,
        int commentCount,
        GitHubCommitTree tree,
        @Nullable GitHubVerification verification) {
    public GitHubCommitDetail {
        requireNonNull(url, "url");
        requireNonNull(message, "message");
        requireNonNull(tree, "tree");
    }
}
