package io.github.piotr_janczukowicz.github.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubGitUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCommitSearchResultItem(
        String url,
        String sha,
        String htmlUrl,
        String commentsUrl,
        GitHubCommitSearchResultItemCommit commit,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser author,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubGitUser committer,
        List<GitHubCommitSearchResultItemParent> parents,
        GitHubMinimalRepository repository,
        double score,
        String nodeId,
        @Nullable List<GitHubSearchTextMatchItem> textMatches) {
    public GitHubCommitSearchResultItem {
        requireNonNull(url, "url");
        requireNonNull(sha, "sha");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(commentsUrl, "commentsUrl");
        requireNonNull(commit, "commit");
        requireNonNull(parents, "parents");
        requireNonNull(repository, "repository");
        requireNonNull(nodeId, "nodeId");
    }
}
