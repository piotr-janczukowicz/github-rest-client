package io.github.piotr_janczukowicz.github.api.commits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCombinedCommitStatus(
        String state,
        List<GitHubSimpleCommitStatus> statuses,
        String sha,
        int totalCount,
        GitHubMinimalRepository repository,
        String commitUrl,
        String url) {
    public GitHubCombinedCommitStatus {
        requireNonNull(state, "state");
        requireNonNull(statuses, "statuses");
        requireNonNull(sha, "sha");
        requireNonNull(repository, "repository");
        requireNonNull(commitUrl, "commitUrl");
        requireNonNull(url, "url");
    }
}
