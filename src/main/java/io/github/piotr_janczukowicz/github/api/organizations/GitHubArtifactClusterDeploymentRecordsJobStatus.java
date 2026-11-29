package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubArtifactClusterDeploymentRecordsJobStatus(
        long jobId,
        GitHubArtifactClusterJobStatus status,
        @Nullable Instant startedAt,
        @Nullable Integer totalCount,

        @Nullable List<Map<String, Object>> errors) {
    public GitHubArtifactClusterDeploymentRecordsJobStatus {
        requireNonNull(status, "status");
    }
}
