package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubArtifact(
        long id,
        String nodeId,
        String name,
        long sizeInBytes,
        String url,
        String archiveDownloadUrl,
        boolean expired,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant createdAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant expiresAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant updatedAt,
        @Nullable String digest,
        @Nullable GitHubArtifactWorkflowRun workflowRun) {
    public GitHubArtifact {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(name, "name");
        requireNonNull(url, "url");
        requireNonNull(archiveDownloadUrl, "archiveDownloadUrl");
    }
}
