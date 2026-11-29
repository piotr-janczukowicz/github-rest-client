package io.github.piotr_janczukowicz.github.api.codespaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCodespace(
        long id,
        String name,
        @Nullable String displayName,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String environmentId,
        GitHubSimpleUser owner,
        GitHubSimpleUser billableOwner,
        GitHubMinimalRepository repository,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubCodespaceMachine machine,
        @Nullable String devcontainerPath,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Boolean prebuild,
        Instant createdAt,
        Instant updatedAt,
        Instant lastUsedAt,
        GitHubCodespaceState state,
        String url,
        GitHubCodespaceGitStatus gitStatus,
        GitHubCodespaceLocation location,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Integer idleTimeoutMinutes,
        String webUrl,
        String machinesUrl,
        String startUrl,
        String stopUrl,
        @Nullable String publishUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String pullsUrl,
        List<String> recentFolders,
        @Nullable GitHubCodespaceRuntimeConstraints runtimeConstraints,
        @Nullable Boolean pendingOperation,
        @Nullable String pendingOperationDisabledReason,
        @Nullable String idleTimeoutNotice,
        @Nullable Integer retentionPeriodMinutes,
        @Nullable Instant retentionExpiresAt,
        @Nullable String lastKnownStopNotice) {
    public GitHubCodespace {
        requireNonNull(name, "name");
        requireNonNull(owner, "owner");
        requireNonNull(billableOwner, "billableOwner");
        requireNonNull(repository, "repository");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(lastUsedAt, "lastUsedAt");
        requireNonNull(state, "state");
        requireNonNull(url, "url");
        requireNonNull(gitStatus, "gitStatus");
        requireNonNull(location, "location");
        requireNonNull(webUrl, "webUrl");
        requireNonNull(machinesUrl, "machinesUrl");
        requireNonNull(startUrl, "startUrl");
        requireNonNull(stopUrl, "stopUrl");
        requireNonNull(recentFolders, "recentFolders");
    }
}
