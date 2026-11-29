package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubConcurrencyGroupRunMember(
        long runId,
        String runName,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String runUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String runHtmlUrl,
        int position,
        String positionUrl,
        @Nullable Long jobId,
        @Nullable String jobName,
        @Nullable String jobUrl,
        @Nullable String jobHtmlUrl,
        GitHubConcurrencyGroupMemberStatus status) {
    public GitHubConcurrencyGroupRunMember {
        requireNonNull(runName, "runName");
        requireNonNull(positionUrl, "positionUrl");
        requireNonNull(status, "status");
    }
}
