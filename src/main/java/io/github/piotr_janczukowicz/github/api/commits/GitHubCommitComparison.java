package io.github.piotr_janczukowicz.github.api.commits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubCommit;
import io.github.piotr_janczukowicz.github.api.common.GitHubDiffEntry;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCommitComparison(
        String url,
        String htmlUrl,
        String permalinkUrl,
        String diffUrl,
        String patchUrl,
        GitHubCommit baseCommit,
        GitHubCommit mergeBaseCommit,
        GitHubCommitComparisonStatus status,
        int aheadBy,
        int behindBy,
        int totalCommits,
        List<GitHubCommit> commits,
        @Nullable List<GitHubDiffEntry> files) {
    public GitHubCommitComparison {
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(permalinkUrl, "permalinkUrl");
        requireNonNull(diffUrl, "diffUrl");
        requireNonNull(patchUrl, "patchUrl");
        requireNonNull(baseCommit, "baseCommit");
        requireNonNull(mergeBaseCommit, "mergeBaseCommit");
        requireNonNull(status, "status");
        requireNonNull(commits, "commits");
    }
}
