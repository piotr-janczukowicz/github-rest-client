package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubIssueField(
        long id,
        String nodeId,
        String name,
        @Nullable String description,
        GitHubIssueFieldDataType dataType,
        @Nullable GitHubIssueFieldVisibility visibility,
        @Nullable List<GitHubIssueFieldOption> options,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt) {
    public GitHubIssueField {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(name, "name");
        requireNonNull(dataType, "dataType");
    }
}
