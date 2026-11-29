package io.github.piotr_janczukowicz.github.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubGitUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubVerification;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCommitSearchResultItemCommit(
        GitHubCommitSearchResultItemCommitAuthor author,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubGitUser committer,
        int commentCount,
        String message,
        GitHubCommitSearchResultItemCommitTree tree,
        String url,
        @Nullable GitHubVerification verification) {
    public GitHubCommitSearchResultItemCommit {
        requireNonNull(author, "author");
        requireNonNull(message, "message");
        requireNonNull(tree, "tree");
        requireNonNull(url, "url");
    }
}
