package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateOrganizationPayloadBuilder {

    private String billingEmail;
    private String company;
    private String email;
    private String twitterUsername;
    private String location;
    private String name;
    private String description;
    private Boolean hasOrganizationProjects;
    private Boolean hasRepositoryProjects;
    private GitHubOrganizationDefaultRepositoryPermission defaultRepositoryPermission;
    private Boolean membersCanCreateRepositories;
    private Boolean membersCanCreateInternalRepositories;
    private Boolean membersCanCreatePrivateRepositories;
    private Boolean membersCanCreatePublicRepositories;
    private GitHubOrganizationMembersAllowedRepositoryCreationType membersAllowedRepositoryCreationType;
    private Boolean membersCanCreatePages;
    private Boolean membersCanCreatePublicPages;
    private Boolean membersCanCreatePrivatePages;
    private Boolean membersCanForkPrivateRepositories;
    private Boolean webCommitSignoffRequired;
    private String blog;
    private Boolean advancedSecurityEnabledForNewRepositories;
    private Boolean dependabotAlertsEnabledForNewRepositories;
    private Boolean dependabotSecurityUpdatesEnabledForNewRepositories;
    private Boolean dependencyGraphEnabledForNewRepositories;
    private Boolean secretScanningEnabledForNewRepositories;
    private Boolean secretScanningPushProtectionEnabledForNewRepositories;
    private String secretScanningPushProtectionCustomLink;
    private Boolean deployKeysEnabledForRepositories;
    private Boolean secretScanningValidityChecksEnabled;

    private GitHubUpdateOrganizationPayloadBuilder() {}

    public static GitHubUpdateOrganizationPayloadBuilder builder() {
        return new GitHubUpdateOrganizationPayloadBuilder();
    }

    public static GitHubUpdateOrganizationPayloadBuilder builder(final GitHubUpdateOrganizationPayload from) {
        return new GitHubUpdateOrganizationPayloadBuilder()
                .billingEmail(from.billingEmail())
                .company(from.company())
                .email(from.email())
                .twitterUsername(from.twitterUsername())
                .location(from.location())
                .name(from.name())
                .description(from.description())
                .hasOrganizationProjects(from.hasOrganizationProjects())
                .hasRepositoryProjects(from.hasRepositoryProjects())
                .defaultRepositoryPermission(from.defaultRepositoryPermission())
                .membersCanCreateRepositories(from.membersCanCreateRepositories())
                .membersCanCreateInternalRepositories(from.membersCanCreateInternalRepositories())
                .membersCanCreatePrivateRepositories(from.membersCanCreatePrivateRepositories())
                .membersCanCreatePublicRepositories(from.membersCanCreatePublicRepositories())
                .membersAllowedRepositoryCreationType(from.membersAllowedRepositoryCreationType())
                .membersCanCreatePages(from.membersCanCreatePages())
                .membersCanCreatePublicPages(from.membersCanCreatePublicPages())
                .membersCanCreatePrivatePages(from.membersCanCreatePrivatePages())
                .membersCanForkPrivateRepositories(from.membersCanForkPrivateRepositories())
                .webCommitSignoffRequired(from.webCommitSignoffRequired())
                .blog(from.blog())
                .advancedSecurityEnabledForNewRepositories(from.advancedSecurityEnabledForNewRepositories())
                .dependabotAlertsEnabledForNewRepositories(from.dependabotAlertsEnabledForNewRepositories())
                .dependabotSecurityUpdatesEnabledForNewRepositories(from.dependabotSecurityUpdatesEnabledForNewRepositories())
                .dependencyGraphEnabledForNewRepositories(from.dependencyGraphEnabledForNewRepositories())
                .secretScanningEnabledForNewRepositories(from.secretScanningEnabledForNewRepositories())
                .secretScanningPushProtectionEnabledForNewRepositories(from.secretScanningPushProtectionEnabledForNewRepositories())
                .secretScanningPushProtectionCustomLink(from.secretScanningPushProtectionCustomLink())
                .deployKeysEnabledForRepositories(from.deployKeysEnabledForRepositories())
                .secretScanningValidityChecksEnabled(from.secretScanningValidityChecksEnabled());
    }

    public GitHubUpdateOrganizationPayloadBuilder billingEmail(final String billingEmail) {
        this.billingEmail = billingEmail;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder company(final String company) {
        this.company = company;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder twitterUsername(final String twitterUsername) {
        this.twitterUsername = twitterUsername;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder hasOrganizationProjects(final Boolean hasOrganizationProjects) {
        this.hasOrganizationProjects = hasOrganizationProjects;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder hasRepositoryProjects(final Boolean hasRepositoryProjects) {
        this.hasRepositoryProjects = hasRepositoryProjects;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder defaultRepositoryPermission(final GitHubOrganizationDefaultRepositoryPermission defaultRepositoryPermission) {
        this.defaultRepositoryPermission = defaultRepositoryPermission;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder membersCanCreateRepositories(final Boolean membersCanCreateRepositories) {
        this.membersCanCreateRepositories = membersCanCreateRepositories;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder membersCanCreateInternalRepositories(final Boolean membersCanCreateInternalRepositories) {
        this.membersCanCreateInternalRepositories = membersCanCreateInternalRepositories;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder membersCanCreatePrivateRepositories(final Boolean membersCanCreatePrivateRepositories) {
        this.membersCanCreatePrivateRepositories = membersCanCreatePrivateRepositories;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder membersCanCreatePublicRepositories(final Boolean membersCanCreatePublicRepositories) {
        this.membersCanCreatePublicRepositories = membersCanCreatePublicRepositories;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder membersAllowedRepositoryCreationType(final GitHubOrganizationMembersAllowedRepositoryCreationType membersAllowedRepositoryCreationType) {
        this.membersAllowedRepositoryCreationType = membersAllowedRepositoryCreationType;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder membersCanCreatePages(final Boolean membersCanCreatePages) {
        this.membersCanCreatePages = membersCanCreatePages;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder membersCanCreatePublicPages(final Boolean membersCanCreatePublicPages) {
        this.membersCanCreatePublicPages = membersCanCreatePublicPages;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder membersCanCreatePrivatePages(final Boolean membersCanCreatePrivatePages) {
        this.membersCanCreatePrivatePages = membersCanCreatePrivatePages;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder membersCanForkPrivateRepositories(final Boolean membersCanForkPrivateRepositories) {
        this.membersCanForkPrivateRepositories = membersCanForkPrivateRepositories;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder webCommitSignoffRequired(final Boolean webCommitSignoffRequired) {
        this.webCommitSignoffRequired = webCommitSignoffRequired;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder blog(final String blog) {
        this.blog = blog;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder advancedSecurityEnabledForNewRepositories(final Boolean advancedSecurityEnabledForNewRepositories) {
        this.advancedSecurityEnabledForNewRepositories = advancedSecurityEnabledForNewRepositories;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder dependabotAlertsEnabledForNewRepositories(final Boolean dependabotAlertsEnabledForNewRepositories) {
        this.dependabotAlertsEnabledForNewRepositories = dependabotAlertsEnabledForNewRepositories;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder dependabotSecurityUpdatesEnabledForNewRepositories(final Boolean dependabotSecurityUpdatesEnabledForNewRepositories) {
        this.dependabotSecurityUpdatesEnabledForNewRepositories = dependabotSecurityUpdatesEnabledForNewRepositories;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder dependencyGraphEnabledForNewRepositories(final Boolean dependencyGraphEnabledForNewRepositories) {
        this.dependencyGraphEnabledForNewRepositories = dependencyGraphEnabledForNewRepositories;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder secretScanningEnabledForNewRepositories(final Boolean secretScanningEnabledForNewRepositories) {
        this.secretScanningEnabledForNewRepositories = secretScanningEnabledForNewRepositories;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder secretScanningPushProtectionEnabledForNewRepositories(final Boolean secretScanningPushProtectionEnabledForNewRepositories) {
        this.secretScanningPushProtectionEnabledForNewRepositories = secretScanningPushProtectionEnabledForNewRepositories;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder secretScanningPushProtectionCustomLink(final String secretScanningPushProtectionCustomLink) {
        this.secretScanningPushProtectionCustomLink = secretScanningPushProtectionCustomLink;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder deployKeysEnabledForRepositories(final Boolean deployKeysEnabledForRepositories) {
        this.deployKeysEnabledForRepositories = deployKeysEnabledForRepositories;
        return this;
    }

    public GitHubUpdateOrganizationPayloadBuilder secretScanningValidityChecksEnabled(final Boolean secretScanningValidityChecksEnabled) {
        this.secretScanningValidityChecksEnabled = secretScanningValidityChecksEnabled;
        return this;
    }

    public GitHubUpdateOrganizationPayload build() {
        return new GitHubUpdateOrganizationPayload(billingEmail, company, email, twitterUsername, location, name, description, hasOrganizationProjects, hasRepositoryProjects, defaultRepositoryPermission, membersCanCreateRepositories, membersCanCreateInternalRepositories, membersCanCreatePrivateRepositories, membersCanCreatePublicRepositories, membersAllowedRepositoryCreationType, membersCanCreatePages, membersCanCreatePublicPages, membersCanCreatePrivatePages, membersCanForkPrivateRepositories, webCommitSignoffRequired, blog, advancedSecurityEnabledForNewRepositories, dependabotAlertsEnabledForNewRepositories, dependabotSecurityUpdatesEnabledForNewRepositories, dependencyGraphEnabledForNewRepositories, secretScanningEnabledForNewRepositories, secretScanningPushProtectionEnabledForNewRepositories, secretScanningPushProtectionCustomLink, deployKeysEnabledForRepositories, secretScanningValidityChecksEnabled);
    }
}
