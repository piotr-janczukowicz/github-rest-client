package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.json.EmptyObjectAsNull;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCommit(
        String url,
        String sha,
        String nodeId,
        String htmlUrl,
        String commentsUrl,
        GitHubCommitDetail commit,

        @JsonInclude(JsonInclude.Include.ALWAYS) @EmptyObjectAsNull @Nullable GitHubSimpleUser author,

        @JsonInclude(JsonInclude.Include.ALWAYS) @EmptyObjectAsNull @Nullable GitHubSimpleUser committer,

        List<GitHubCommitParent> parents,
        @Nullable GitHubCommitStats stats,
        @Nullable List<GitHubDiffEntry> files) {
    public GitHubCommit {
        requireNonNull(url, "url");
        requireNonNull(sha, "sha");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(commentsUrl, "commentsUrl");
        requireNonNull(commit, "commit");
        requireNonNull(parents, "parents");
    }
}
