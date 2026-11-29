package io.github.piotr_janczukowicz.github.api.checks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestMinimal;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCheckRun(
        long id,
        String headSha,
        String nodeId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String externalId,
        String url,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String htmlUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String detailsUrl,
        GitHubCheckRunStatus status,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubCheckRunConclusion conclusion,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant startedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant completedAt,
        GitHubCheckRunOutput output,
        String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubCheckRunCheckSuite checkSuite,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubIntegration app,
        List<GitHubPullRequestMinimal> pullRequests,
        @Nullable GitHubDeploymentSimple deployment) {
    public GitHubCheckRun {
        requireNonNull(headSha, "headSha");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(url, "url");
        requireNonNull(status, "status");
        requireNonNull(output, "output");
        requireNonNull(name, "name");
        requireNonNull(pullRequests, "pullRequests");
    }
}
