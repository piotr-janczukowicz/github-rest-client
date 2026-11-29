package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeamOrganizationPlan;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubOrganizationFull(
        String login,
        long id,
        String nodeId,
        String url,
        String reposUrl,
        String eventsUrl,
        String hooksUrl,
        String issuesUrl,
        String membersUrl,
        String publicMembersUrl,
        String avatarUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        @Nullable String name,
        @Nullable String company,
        @Nullable String blog,
        @Nullable String location,
        @Nullable String email,
        @Nullable String twitterUsername,
        @Nullable Boolean isVerified,
        boolean hasOrganizationProjects,
        boolean hasRepositoryProjects,
        int publicRepos,
        int publicGists,
        int followers,
        int following,
        String htmlUrl,
        String type,
        @Nullable Integer totalPrivateRepos,
        @Nullable Integer ownedPrivateRepos,
        @Nullable Integer privateGists,
        @Nullable Integer diskUsage,
        @Nullable Integer collaborators,
        @Nullable String billingEmail,
        @Nullable GitHubTeamOrganizationPlan plan,
        @Nullable String defaultRepositoryPermission,
        @Nullable String defaultRepositoryBranch,
        @Nullable Boolean membersCanCreateRepositories,
        @Nullable Boolean twoFactorRequirementEnabled,
        @Nullable String membersAllowedRepositoryCreationType,
        @Nullable Boolean membersCanCreatePublicRepositories,
        @Nullable Boolean membersCanCreatePrivateRepositories,
        @Nullable Boolean membersCanCreateInternalRepositories,
        @Nullable Boolean membersCanCreatePages,
        @Nullable Boolean membersCanCreatePublicPages,
        @Nullable Boolean membersCanCreatePrivatePages,
        @Nullable Boolean membersCanDeleteRepositories,
        @Nullable Boolean membersCanChangeRepoVisibility,
        @Nullable Boolean membersCanInviteOutsideCollaborators,
        @Nullable Boolean membersCanDeleteIssues,
        @Nullable Boolean displayCommenterFullNameSettingEnabled,
        @Nullable Boolean readersCanCreateDiscussions,
        @Nullable Boolean membersCanCreateTeams,
        @Nullable Boolean membersCanViewDependencyInsights,
        @Nullable Boolean membersCanForkPrivateRepositories,
        @Nullable Boolean webCommitSignoffRequired,
        @Deprecated @Nullable Boolean advancedSecurityEnabledForNewRepositories,
        @Deprecated @Nullable Boolean dependabotAlertsEnabledForNewRepositories,
        @Deprecated @Nullable Boolean dependabotSecurityUpdatesEnabledForNewRepositories,
        @Deprecated @Nullable Boolean dependencyGraphEnabledForNewRepositories,
        @Deprecated @Nullable Boolean secretScanningEnabledForNewRepositories,
        @Deprecated @Nullable Boolean secretScanningPushProtectionEnabledForNewRepositories,
        @Nullable String secretScanningPushProtectionCustomLink,
        Instant createdAt,
        Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant archivedAt,
        @Nullable Boolean deployKeysEnabledForRepositories,
        @Deprecated @Nullable Boolean secretScanningValidityChecksEnabled) {
    public GitHubOrganizationFull {
        requireNonNull(login, "login");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(url, "url");
        requireNonNull(reposUrl, "reposUrl");
        requireNonNull(eventsUrl, "eventsUrl");
        requireNonNull(hooksUrl, "hooksUrl");
        requireNonNull(issuesUrl, "issuesUrl");
        requireNonNull(membersUrl, "membersUrl");
        requireNonNull(publicMembersUrl, "publicMembersUrl");
        requireNonNull(avatarUrl, "avatarUrl");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(type, "type");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
