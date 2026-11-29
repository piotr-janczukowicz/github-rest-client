package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateOrganizationPayload(
        @Nullable String billingEmail,
        @Nullable String company,
        @Nullable String email,
        @Nullable String twitterUsername,
        @Nullable String location,
        @Nullable String name,
        @Nullable String description,
        @Nullable Boolean hasOrganizationProjects,
        @Nullable Boolean hasRepositoryProjects,
        @Nullable GitHubOrganizationDefaultRepositoryPermission defaultRepositoryPermission,
        @Nullable Boolean membersCanCreateRepositories,
        @Nullable Boolean membersCanCreateInternalRepositories,
        @Nullable Boolean membersCanCreatePrivateRepositories,
        @Nullable Boolean membersCanCreatePublicRepositories,
        @Nullable GitHubOrganizationMembersAllowedRepositoryCreationType membersAllowedRepositoryCreationType,
        @Nullable Boolean membersCanCreatePages,
        @Nullable Boolean membersCanCreatePublicPages,
        @Nullable Boolean membersCanCreatePrivatePages,
        @Nullable Boolean membersCanForkPrivateRepositories,
        @Nullable Boolean webCommitSignoffRequired,
        @Nullable String blog,
        @Deprecated @Nullable Boolean advancedSecurityEnabledForNewRepositories,
        @Deprecated @Nullable Boolean dependabotAlertsEnabledForNewRepositories,
        @Deprecated @Nullable Boolean dependabotSecurityUpdatesEnabledForNewRepositories,
        @Deprecated @Nullable Boolean dependencyGraphEnabledForNewRepositories,
        @Deprecated @Nullable Boolean secretScanningEnabledForNewRepositories,
        @Deprecated @Nullable Boolean secretScanningPushProtectionEnabledForNewRepositories,
        @Nullable String secretScanningPushProtectionCustomLink,
        @Nullable Boolean deployKeysEnabledForRepositories,
        @Deprecated @Nullable Boolean secretScanningValidityChecksEnabled) {
    public GitHubUpdateOrganizationPayload {
        requireMaxLength(description, 160, "description");
    }
}
