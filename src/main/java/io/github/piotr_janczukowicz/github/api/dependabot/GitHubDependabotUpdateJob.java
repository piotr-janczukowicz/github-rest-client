package io.github.piotr_janczukowicz.github.api.dependabot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubDependabotUpdateJob(
        long jobId,
        long updateConfigId,
        GitHubDependabotUpdateJobStatus status,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant finishedAt,
        GitHubDependabotUpdateJobTrigger trigger,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String packageEcosystem,
        List<String> directories,
        String targetBranch,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String multiEcosystemGroup,
        List<Integer> pullRequests,
        List<GitHubDependabotUpdateJobError> errors,
        String htmlUrl) {
    public GitHubDependabotUpdateJob {
        requireNonNull(status, "status");
        requireNonNull(trigger, "trigger");
        requireNonNull(directories, "directories");
        requireNonNull(targetBranch, "targetBranch");
        requireNonNull(pullRequests, "pullRequests");
        requireNonNull(errors, "errors");
        requireNonNull(htmlUrl, "htmlUrl");
    }
}
