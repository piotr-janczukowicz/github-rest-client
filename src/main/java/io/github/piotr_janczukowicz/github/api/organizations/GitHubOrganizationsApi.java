package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubOrganizationsApi {

    private final LazyValue<GitHubOrganizationApi> organization;
    private final LazyValue<GitHubOrganizationsApiInsightsApi> apiInsights;
    private final LazyValue<GitHubOrganizationsArtifactMetadataApi> artifactMetadata;
    private final LazyValue<GitHubOrganizationsAttestationsApi> attestations;
    private final LazyValue<GitHubOrganizationsBlockingApi> blocking;
    private final LazyValue<GitHubOrganizationsBypassRequestsApi> bypassRequests;
    private final LazyValue<GitHubOrganizationsCustomPropertiesApi> customProperties;
    private final LazyValue<GitHubOrganizationsCustomPropertiesForOrgsApi> customPropertiesForOrgs;
    private final LazyValue<GitHubOrganizationsCustomRolesApi> customRoles;
    private final LazyValue<GitHubOrganizationsIssueFieldsApi> issueFields;
    private final LazyValue<GitHubOrganizationsIssueTypesApi> issueTypes;
    private final LazyValue<GitHubOrganizationsMembersApi> members;
    private final LazyValue<GitHubOrganizationsNetworkConfigurationsApi> networkConfigurations;
    private final LazyValue<GitHubOrganizationsOrganizationRolesApi> organizationRoles;
    private final LazyValue<GitHubOrganizationsOutsideCollaboratorsApi> outsideCollaborators;
    private final LazyValue<GitHubOrganizationsPersonalAccessTokensApi> personalAccessTokens;
    private final LazyValue<GitHubOrganizationsRuleSuitesApi> ruleSuites;
    private final LazyValue<GitHubOrganizationsRulesApi> rules;
    private final LazyValue<GitHubOrganizationsSecurityManagersApi> securityManagers;
    private final LazyValue<GitHubOrganizationsWebhooksApi> webhooks;

    public GitHubOrganizationsApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.organization = new LazyValue<>(() -> new GitHubOrganizationApi(caller));
        this.apiInsights = new LazyValue<>(() -> new GitHubOrganizationsApiInsightsApi(caller));
        this.artifactMetadata = new LazyValue<>(() -> new GitHubOrganizationsArtifactMetadataApi(caller));
        this.attestations = new LazyValue<>(() -> new GitHubOrganizationsAttestationsApi(caller));
        this.blocking = new LazyValue<>(() -> new GitHubOrganizationsBlockingApi(caller));
        this.bypassRequests = new LazyValue<>(() -> new GitHubOrganizationsBypassRequestsApi(caller));
        this.customProperties = new LazyValue<>(() -> new GitHubOrganizationsCustomPropertiesApi(caller));
        this.customPropertiesForOrgs = new LazyValue<>(() -> new GitHubOrganizationsCustomPropertiesForOrgsApi(caller));
        this.customRoles = new LazyValue<>(() -> new GitHubOrganizationsCustomRolesApi(caller));
        this.issueFields = new LazyValue<>(() -> new GitHubOrganizationsIssueFieldsApi(caller));
        this.issueTypes = new LazyValue<>(() -> new GitHubOrganizationsIssueTypesApi(caller));
        this.members = new LazyValue<>(() -> new GitHubOrganizationsMembersApi(caller));
        this.networkConfigurations = new LazyValue<>(() -> new GitHubOrganizationsNetworkConfigurationsApi(caller));
        this.organizationRoles = new LazyValue<>(() -> new GitHubOrganizationsOrganizationRolesApi(caller));
        this.outsideCollaborators = new LazyValue<>(() -> new GitHubOrganizationsOutsideCollaboratorsApi(caller));
        this.personalAccessTokens = new LazyValue<>(() -> new GitHubOrganizationsPersonalAccessTokensApi(caller));
        this.ruleSuites = new LazyValue<>(() -> new GitHubOrganizationsRuleSuitesApi(caller));
        this.rules = new LazyValue<>(() -> new GitHubOrganizationsRulesApi(caller));
        this.securityManagers = new LazyValue<>(() -> new GitHubOrganizationsSecurityManagersApi(caller));
        this.webhooks = new LazyValue<>(() -> new GitHubOrganizationsWebhooksApi(caller));
    }

    public GitHubOrganizationApi organization() {
        return organization.get();
    }

    public GitHubOrganizationsApiInsightsApi apiInsights() {
        return apiInsights.get();
    }

    public GitHubOrganizationsArtifactMetadataApi artifactMetadata() {
        return artifactMetadata.get();
    }

    public GitHubOrganizationsAttestationsApi attestations() {
        return attestations.get();
    }

    public GitHubOrganizationsBlockingApi blocking() {
        return blocking.get();
    }

    public GitHubOrganizationsBypassRequestsApi bypassRequests() {
        return bypassRequests.get();
    }

    public GitHubOrganizationsCustomPropertiesApi customProperties() {
        return customProperties.get();
    }

    public GitHubOrganizationsCustomPropertiesForOrgsApi customPropertiesForOrgs() {
        return customPropertiesForOrgs.get();
    }

    public GitHubOrganizationsCustomRolesApi customRoles() {
        return customRoles.get();
    }

    public GitHubOrganizationsIssueFieldsApi issueFields() {
        return issueFields.get();
    }

    public GitHubOrganizationsIssueTypesApi issueTypes() {
        return issueTypes.get();
    }

    public GitHubOrganizationsMembersApi members() {
        return members.get();
    }

    public GitHubOrganizationsNetworkConfigurationsApi networkConfigurations() {
        return networkConfigurations.get();
    }

    public GitHubOrganizationsOrganizationRolesApi organizationRoles() {
        return organizationRoles.get();
    }

    public GitHubOrganizationsOutsideCollaboratorsApi outsideCollaborators() {
        return outsideCollaborators.get();
    }

    public GitHubOrganizationsPersonalAccessTokensApi personalAccessTokens() {
        return personalAccessTokens.get();
    }

    public GitHubOrganizationsRuleSuitesApi ruleSuites() {
        return ruleSuites.get();
    }

    public GitHubOrganizationsRulesApi rules() {
        return rules.get();
    }

    public GitHubOrganizationsSecurityManagersApi securityManagers() {
        return securityManagers.get();
    }

    public GitHubOrganizationsWebhooksApi webhooks() {
        return webhooks.get();
    }
}
