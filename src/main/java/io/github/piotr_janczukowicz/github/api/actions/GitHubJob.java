package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubJob(
        long id,
        long runId,
        String runUrl,
        @Nullable Integer runAttempt,
        String nodeId,
        String headSha,
        String url,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String htmlUrl,
        GitHubJobStatus status,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubJobConclusion conclusion,
        Instant createdAt,
        Instant startedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant completedAt,
        String name,
        @Nullable List<GitHubJobStep> steps,
        String checkRunUrl,
        List<String> labels,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long runnerId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String runnerName,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long runnerGroupId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String runnerGroupName,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String workflowName,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String headBranch) {
    public GitHubJob {
        requireNonNull(runUrl, "runUrl");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(headSha, "headSha");
        requireNonNull(url, "url");
        requireNonNull(status, "status");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(startedAt, "startedAt");
        requireNonNull(name, "name");
        requireNonNull(checkRunUrl, "checkRunUrl");
        requireNonNull(labels, "labels");
    }
}
