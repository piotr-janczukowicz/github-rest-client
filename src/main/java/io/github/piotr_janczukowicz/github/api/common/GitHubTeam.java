package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubTeam(
        long id,
        String nodeId,
        String name,
        String slug,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        @Nullable String privacy,
        @Nullable String notificationSetting,
        String permission,
        @Nullable GitHubRepositoryPermissions permissions,
        String url,
        String htmlUrl,
        String membersUrl,
        String repositoriesUrl,
        GitHubTeamOwnershipType type,
        @Nullable GitHubTeamAccessSource accessSource,
        @Nullable Long organizationId,
        @Nullable Long enterpriseId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubTeamSimple parent)
        implements GitHubPendingDeploymentReviewer, GitHubCopilotAssigningTeam, GitHubEnvironmentReviewer {
    public GitHubTeam {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(name, "name");
        requireNonNull(slug, "slug");
        requireNonNull(permission, "permission");
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(membersUrl, "membersUrl");
        requireNonNull(repositoriesUrl, "repositoriesUrl");
        requireNonNull(type, "type");
    }
}
