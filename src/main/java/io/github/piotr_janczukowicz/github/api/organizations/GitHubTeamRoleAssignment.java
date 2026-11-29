package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryPermissions;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeamOwnershipType;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeamSimple;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubTeamRoleAssignment(
        @Nullable GitHubOrganizationRoleAssignment assignment,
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
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubTeamSimple parent,
        GitHubTeamOwnershipType type,
        @Nullable Long organizationId,
        @Nullable Long enterpriseId) {
    public GitHubTeamRoleAssignment {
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
