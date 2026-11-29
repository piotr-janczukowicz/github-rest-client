package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGitCommit(
        String sha,
        String nodeId,
        String url,
        GitHubGitCommitUser author,
        GitHubGitCommitUser committer,
        String message,
        GitHubGitCommitTree tree,
        List<GitHubGitCommitParent> parents,
        GitHubGitCommitVerification verification,
        String htmlUrl) {
    public GitHubGitCommit {
        requireNonNull(sha, "sha");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(url, "url");
        requireNonNull(author, "author");
        requireNonNull(committer, "committer");
        requireNonNull(message, "message");
        requireNonNull(tree, "tree");
        requireNonNull(parents, "parents");
        requireNonNull(verification, "verification");
        requireNonNull(htmlUrl, "htmlUrl");
    }
}
