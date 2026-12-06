package io.github.piotr_janczukowicz.github.api.checks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.common.GitHubCheckSuiteConclusion;
import io.github.piotr_janczukowicz.github.api.common.GitHubCheckSuiteStatus;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestMinimal;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleCommit;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCheckSuite(
        long id,
        String nodeId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String headBranch,
        String headSha,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubCheckSuiteStatus status,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubCheckSuiteConclusion conclusion,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String url,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String before,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String after,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<GitHubPullRequestMinimal> pullRequests,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubIntegration app,
        GitHubMinimalRepository repository,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant createdAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant updatedAt,
        GitHubSimpleCommit headCommit,
        int latestCheckRunsCount,
        String checkRunsUrl,
        @Nullable Boolean rerequestable,
        @Nullable Boolean runsRerequestable) {
    public GitHubCheckSuite {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(headSha, "headSha");
        requireNonNull(repository, "repository");
        requireNonNull(headCommit, "headCommit");
        requireNonNull(checkRunsUrl, "checkRunsUrl");
    }
}
