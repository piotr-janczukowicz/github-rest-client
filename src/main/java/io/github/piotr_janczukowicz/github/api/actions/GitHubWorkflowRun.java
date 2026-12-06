package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.common.GitHubCheckSuiteConclusion;
import io.github.piotr_janczukowicz.github.api.common.GitHubCheckSuiteStatus;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestMinimal;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleCommit;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWorkflowRun(
        long id,
        @Nullable String name,
        String nodeId,
        @Nullable Long checkSuiteId,
        @Nullable String checkSuiteNodeId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String headBranch,
        String headSha,
        String path,
        int runNumber,
        @Nullable Integer runAttempt,
        @Nullable List<GitHubReferencedWorkflow> referencedWorkflows,
        String event,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubCheckSuiteStatus status,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubCheckSuiteConclusion conclusion,
        long workflowId,
        String url,
        String htmlUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<GitHubPullRequestMinimal> pullRequests,
        Instant createdAt,
        Instant updatedAt,
        @Nullable GitHubSimpleUser actor,
        @Nullable GitHubSimpleUser triggeringActor,
        @Nullable Instant runStartedAt,
        String jobsUrl,
        String logsUrl,
        String checkSuiteUrl,
        String artifactsUrl,
        String cancelUrl,
        String rerunUrl,
        @Nullable String previousAttemptUrl,
        String workflowUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleCommit headCommit,
        GitHubMinimalRepository repository,
        GitHubMinimalRepository headRepository,
        @Nullable Long headRepositoryId,
        String displayTitle) {
    public GitHubWorkflowRun {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(headSha, "headSha");
        requireNonNull(path, "path");
        requireNonNull(event, "event");
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(jobsUrl, "jobsUrl");
        requireNonNull(logsUrl, "logsUrl");
        requireNonNull(checkSuiteUrl, "checkSuiteUrl");
        requireNonNull(artifactsUrl, "artifactsUrl");
        requireNonNull(cancelUrl, "cancelUrl");
        requireNonNull(rerunUrl, "rerunUrl");
        requireNonNull(workflowUrl, "workflowUrl");
        requireNonNull(repository, "repository");
        requireNonNull(headRepository, "headRepository");
        requireNonNull(displayTitle, "displayTitle");
    }
}
