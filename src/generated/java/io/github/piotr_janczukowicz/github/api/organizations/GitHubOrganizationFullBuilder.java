package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeamOrganizationPlan;
import java.time.Instant;

@Generated
public final class GitHubOrganizationFullBuilder {

    private String login;
    private long id;
    private String nodeId;
    private String url;
    private String reposUrl;
    private String eventsUrl;
    private String hooksUrl;
    private String issuesUrl;
    private String membersUrl;
    private String publicMembersUrl;
    private String avatarUrl;
    private String description;
    private String name;
    private String company;
    private String blog;
    private String location;
    private String email;
    private String twitterUsername;
    private Boolean isVerified;
    private boolean hasOrganizationProjects;
    private boolean hasRepositoryProjects;
    private int publicRepos;
    private int publicGists;
    private int followers;
    private int following;
    private String htmlUrl;
    private String type;
    private Integer totalPrivateRepos;
    private Integer ownedPrivateRepos;
    private Integer privateGists;
    private Integer diskUsage;
    private Integer collaborators;
    private String billingEmail;
    private GitHubTeamOrganizationPlan plan;
    private String defaultRepositoryPermission;
    private String defaultRepositoryBranch;
    private Boolean membersCanCreateRepositories;
    private Boolean twoFactorRequirementEnabled;
    private String membersAllowedRepositoryCreationType;
    private Boolean membersCanCreatePublicRepositories;
    private Boolean membersCanCreatePrivateRepositories;
    private Boolean membersCanCreateInternalRepositories;
    private Boolean membersCanCreatePages;
    private Boolean membersCanCreatePublicPages;
    private Boolean membersCanCreatePrivatePages;
    private Boolean membersCanDeleteRepositories;
    private Boolean membersCanChangeRepoVisibility;
    private Boolean membersCanInviteOutsideCollaborators;
    private Boolean membersCanDeleteIssues;
    private Boolean displayCommenterFullNameSettingEnabled;
    private Boolean readersCanCreateDiscussions;
    private Boolean membersCanCreateTeams;
    private Boolean membersCanViewDependencyInsights;
    private Boolean membersCanForkPrivateRepositories;
    private Boolean webCommitSignoffRequired;
    private Boolean advancedSecurityEnabledForNewRepositories;
    private Boolean dependabotAlertsEnabledForNewRepositories;
    private Boolean dependabotSecurityUpdatesEnabledForNewRepositories;
    private Boolean dependencyGraphEnabledForNewRepositories;
    private Boolean secretScanningEnabledForNewRepositories;
    private Boolean secretScanningPushProtectionEnabledForNewRepositories;
    private String secretScanningPushProtectionCustomLink;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant archivedAt;
    private Boolean deployKeysEnabledForRepositories;
    private Boolean secretScanningValidityChecksEnabled;

    private GitHubOrganizationFullBuilder() {}

    public static GitHubOrganizationFullBuilder builder() {
        return new GitHubOrganizationFullBuilder();
    }

    public static GitHubOrganizationFullBuilder builder(final GitHubOrganizationFull from) {
        return new GitHubOrganizationFullBuilder()
                .login(from.login())
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .reposUrl(from.reposUrl())
                .eventsUrl(from.eventsUrl())
                .hooksUrl(from.hooksUrl())
                .issuesUrl(from.issuesUrl())
                .membersUrl(from.membersUrl())
                .publicMembersUrl(from.publicMembersUrl())
                .avatarUrl(from.avatarUrl())
                .description(from.description())
                .name(from.name())
                .company(from.company())
                .blog(from.blog())
                .location(from.location())
                .email(from.email())
                .twitterUsername(from.twitterUsername())
                .isVerified(from.isVerified())
                .hasOrganizationProjects(from.hasOrganizationProjects())
                .hasRepositoryProjects(from.hasRepositoryProjects())
                .publicRepos(from.publicRepos())
                .publicGists(from.publicGists())
                .followers(from.followers())
                .following(from.following())
                .htmlUrl(from.htmlUrl())
                .type(from.type())
                .totalPrivateRepos(from.totalPrivateRepos())
                .ownedPrivateRepos(from.ownedPrivateRepos())
                .privateGists(from.privateGists())
                .diskUsage(from.diskUsage())
                .collaborators(from.collaborators())
                .billingEmail(from.billingEmail())
                .plan(from.plan())
                .defaultRepositoryPermission(from.defaultRepositoryPermission())
                .defaultRepositoryBranch(from.defaultRepositoryBranch())
                .membersCanCreateRepositories(from.membersCanCreateRepositories())
                .twoFactorRequirementEnabled(from.twoFactorRequirementEnabled())
                .membersAllowedRepositoryCreationType(from.membersAllowedRepositoryCreationType())
                .membersCanCreatePublicRepositories(from.membersCanCreatePublicRepositories())
                .membersCanCreatePrivateRepositories(from.membersCanCreatePrivateRepositories())
                .membersCanCreateInternalRepositories(from.membersCanCreateInternalRepositories())
                .membersCanCreatePages(from.membersCanCreatePages())
                .membersCanCreatePublicPages(from.membersCanCreatePublicPages())
                .membersCanCreatePrivatePages(from.membersCanCreatePrivatePages())
                .membersCanDeleteRepositories(from.membersCanDeleteRepositories())
                .membersCanChangeRepoVisibility(from.membersCanChangeRepoVisibility())
                .membersCanInviteOutsideCollaborators(from.membersCanInviteOutsideCollaborators())
                .membersCanDeleteIssues(from.membersCanDeleteIssues())
                .displayCommenterFullNameSettingEnabled(from.displayCommenterFullNameSettingEnabled())
                .readersCanCreateDiscussions(from.readersCanCreateDiscussions())
                .membersCanCreateTeams(from.membersCanCreateTeams())
                .membersCanViewDependencyInsights(from.membersCanViewDependencyInsights())
                .membersCanForkPrivateRepositories(from.membersCanForkPrivateRepositories())
                .webCommitSignoffRequired(from.webCommitSignoffRequired())
                .advancedSecurityEnabledForNewRepositories(from.advancedSecurityEnabledForNewRepositories())
                .dependabotAlertsEnabledForNewRepositories(from.dependabotAlertsEnabledForNewRepositories())
                .dependabotSecurityUpdatesEnabledForNewRepositories(from.dependabotSecurityUpdatesEnabledForNewRepositories())
                .dependencyGraphEnabledForNewRepositories(from.dependencyGraphEnabledForNewRepositories())
                .secretScanningEnabledForNewRepositories(from.secretScanningEnabledForNewRepositories())
                .secretScanningPushProtectionEnabledForNewRepositories(from.secretScanningPushProtectionEnabledForNewRepositories())
                .secretScanningPushProtectionCustomLink(from.secretScanningPushProtectionCustomLink())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .archivedAt(from.archivedAt())
                .deployKeysEnabledForRepositories(from.deployKeysEnabledForRepositories())
                .secretScanningValidityChecksEnabled(from.secretScanningValidityChecksEnabled());
    }

    public GitHubOrganizationFullBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubOrganizationFullBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubOrganizationFullBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubOrganizationFullBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubOrganizationFullBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubOrganizationFullBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubOrganizationFullBuilder hooksUrl(final String hooksUrl) {
        this.hooksUrl = hooksUrl;
        return this;
    }

    public GitHubOrganizationFullBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitHubOrganizationFullBuilder membersUrl(final String membersUrl) {
        this.membersUrl = membersUrl;
        return this;
    }

    public GitHubOrganizationFullBuilder publicMembersUrl(final String publicMembersUrl) {
        this.publicMembersUrl = publicMembersUrl;
        return this;
    }

    public GitHubOrganizationFullBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubOrganizationFullBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubOrganizationFullBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubOrganizationFullBuilder company(final String company) {
        this.company = company;
        return this;
    }

    public GitHubOrganizationFullBuilder blog(final String blog) {
        this.blog = blog;
        return this;
    }

    public GitHubOrganizationFullBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitHubOrganizationFullBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubOrganizationFullBuilder twitterUsername(final String twitterUsername) {
        this.twitterUsername = twitterUsername;
        return this;
    }

    public GitHubOrganizationFullBuilder isVerified(final Boolean isVerified) {
        this.isVerified = isVerified;
        return this;
    }

    public GitHubOrganizationFullBuilder hasOrganizationProjects(final boolean hasOrganizationProjects) {
        this.hasOrganizationProjects = hasOrganizationProjects;
        return this;
    }

    public GitHubOrganizationFullBuilder hasRepositoryProjects(final boolean hasRepositoryProjects) {
        this.hasRepositoryProjects = hasRepositoryProjects;
        return this;
    }

    public GitHubOrganizationFullBuilder publicRepos(final int publicRepos) {
        this.publicRepos = publicRepos;
        return this;
    }

    public GitHubOrganizationFullBuilder publicGists(final int publicGists) {
        this.publicGists = publicGists;
        return this;
    }

    public GitHubOrganizationFullBuilder followers(final int followers) {
        this.followers = followers;
        return this;
    }

    public GitHubOrganizationFullBuilder following(final int following) {
        this.following = following;
        return this;
    }

    public GitHubOrganizationFullBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubOrganizationFullBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubOrganizationFullBuilder totalPrivateRepos(final Integer totalPrivateRepos) {
        this.totalPrivateRepos = totalPrivateRepos;
        return this;
    }

    public GitHubOrganizationFullBuilder ownedPrivateRepos(final Integer ownedPrivateRepos) {
        this.ownedPrivateRepos = ownedPrivateRepos;
        return this;
    }

    public GitHubOrganizationFullBuilder privateGists(final Integer privateGists) {
        this.privateGists = privateGists;
        return this;
    }

    public GitHubOrganizationFullBuilder diskUsage(final Integer diskUsage) {
        this.diskUsage = diskUsage;
        return this;
    }

    public GitHubOrganizationFullBuilder collaborators(final Integer collaborators) {
        this.collaborators = collaborators;
        return this;
    }

    public GitHubOrganizationFullBuilder billingEmail(final String billingEmail) {
        this.billingEmail = billingEmail;
        return this;
    }

    public GitHubOrganizationFullBuilder plan(final GitHubTeamOrganizationPlan plan) {
        this.plan = plan;
        return this;
    }

    public GitHubOrganizationFullBuilder defaultRepositoryPermission(final String defaultRepositoryPermission) {
        this.defaultRepositoryPermission = defaultRepositoryPermission;
        return this;
    }

    public GitHubOrganizationFullBuilder defaultRepositoryBranch(final String defaultRepositoryBranch) {
        this.defaultRepositoryBranch = defaultRepositoryBranch;
        return this;
    }

    public GitHubOrganizationFullBuilder membersCanCreateRepositories(final Boolean membersCanCreateRepositories) {
        this.membersCanCreateRepositories = membersCanCreateRepositories;
        return this;
    }

    public GitHubOrganizationFullBuilder twoFactorRequirementEnabled(final Boolean twoFactorRequirementEnabled) {
        this.twoFactorRequirementEnabled = twoFactorRequirementEnabled;
        return this;
    }

    public GitHubOrganizationFullBuilder membersAllowedRepositoryCreationType(final String membersAllowedRepositoryCreationType) {
        this.membersAllowedRepositoryCreationType = membersAllowedRepositoryCreationType;
        return this;
    }

    public GitHubOrganizationFullBuilder membersCanCreatePublicRepositories(final Boolean membersCanCreatePublicRepositories) {
        this.membersCanCreatePublicRepositories = membersCanCreatePublicRepositories;
        return this;
    }

    public GitHubOrganizationFullBuilder membersCanCreatePrivateRepositories(final Boolean membersCanCreatePrivateRepositories) {
        this.membersCanCreatePrivateRepositories = membersCanCreatePrivateRepositories;
        return this;
    }

    public GitHubOrganizationFullBuilder membersCanCreateInternalRepositories(final Boolean membersCanCreateInternalRepositories) {
        this.membersCanCreateInternalRepositories = membersCanCreateInternalRepositories;
        return this;
    }

    public GitHubOrganizationFullBuilder membersCanCreatePages(final Boolean membersCanCreatePages) {
        this.membersCanCreatePages = membersCanCreatePages;
        return this;
    }

    public GitHubOrganizationFullBuilder membersCanCreatePublicPages(final Boolean membersCanCreatePublicPages) {
        this.membersCanCreatePublicPages = membersCanCreatePublicPages;
        return this;
    }

    public GitHubOrganizationFullBuilder membersCanCreatePrivatePages(final Boolean membersCanCreatePrivatePages) {
        this.membersCanCreatePrivatePages = membersCanCreatePrivatePages;
        return this;
    }

    public GitHubOrganizationFullBuilder membersCanDeleteRepositories(final Boolean membersCanDeleteRepositories) {
        this.membersCanDeleteRepositories = membersCanDeleteRepositories;
        return this;
    }

    public GitHubOrganizationFullBuilder membersCanChangeRepoVisibility(final Boolean membersCanChangeRepoVisibility) {
        this.membersCanChangeRepoVisibility = membersCanChangeRepoVisibility;
        return this;
    }

    public GitHubOrganizationFullBuilder membersCanInviteOutsideCollaborators(final Boolean membersCanInviteOutsideCollaborators) {
        this.membersCanInviteOutsideCollaborators = membersCanInviteOutsideCollaborators;
        return this;
    }

    public GitHubOrganizationFullBuilder membersCanDeleteIssues(final Boolean membersCanDeleteIssues) {
        this.membersCanDeleteIssues = membersCanDeleteIssues;
        return this;
    }

    public GitHubOrganizationFullBuilder displayCommenterFullNameSettingEnabled(final Boolean displayCommenterFullNameSettingEnabled) {
        this.displayCommenterFullNameSettingEnabled = displayCommenterFullNameSettingEnabled;
        return this;
    }

    public GitHubOrganizationFullBuilder readersCanCreateDiscussions(final Boolean readersCanCreateDiscussions) {
        this.readersCanCreateDiscussions = readersCanCreateDiscussions;
        return this;
    }

    public GitHubOrganizationFullBuilder membersCanCreateTeams(final Boolean membersCanCreateTeams) {
        this.membersCanCreateTeams = membersCanCreateTeams;
        return this;
    }

    public GitHubOrganizationFullBuilder membersCanViewDependencyInsights(final Boolean membersCanViewDependencyInsights) {
        this.membersCanViewDependencyInsights = membersCanViewDependencyInsights;
        return this;
    }

    public GitHubOrganizationFullBuilder membersCanForkPrivateRepositories(final Boolean membersCanForkPrivateRepositories) {
        this.membersCanForkPrivateRepositories = membersCanForkPrivateRepositories;
        return this;
    }

    public GitHubOrganizationFullBuilder webCommitSignoffRequired(final Boolean webCommitSignoffRequired) {
        this.webCommitSignoffRequired = webCommitSignoffRequired;
        return this;
    }

    public GitHubOrganizationFullBuilder advancedSecurityEnabledForNewRepositories(final Boolean advancedSecurityEnabledForNewRepositories) {
        this.advancedSecurityEnabledForNewRepositories = advancedSecurityEnabledForNewRepositories;
        return this;
    }

    public GitHubOrganizationFullBuilder dependabotAlertsEnabledForNewRepositories(final Boolean dependabotAlertsEnabledForNewRepositories) {
        this.dependabotAlertsEnabledForNewRepositories = dependabotAlertsEnabledForNewRepositories;
        return this;
    }

    public GitHubOrganizationFullBuilder dependabotSecurityUpdatesEnabledForNewRepositories(final Boolean dependabotSecurityUpdatesEnabledForNewRepositories) {
        this.dependabotSecurityUpdatesEnabledForNewRepositories = dependabotSecurityUpdatesEnabledForNewRepositories;
        return this;
    }

    public GitHubOrganizationFullBuilder dependencyGraphEnabledForNewRepositories(final Boolean dependencyGraphEnabledForNewRepositories) {
        this.dependencyGraphEnabledForNewRepositories = dependencyGraphEnabledForNewRepositories;
        return this;
    }

    public GitHubOrganizationFullBuilder secretScanningEnabledForNewRepositories(final Boolean secretScanningEnabledForNewRepositories) {
        this.secretScanningEnabledForNewRepositories = secretScanningEnabledForNewRepositories;
        return this;
    }

    public GitHubOrganizationFullBuilder secretScanningPushProtectionEnabledForNewRepositories(final Boolean secretScanningPushProtectionEnabledForNewRepositories) {
        this.secretScanningPushProtectionEnabledForNewRepositories = secretScanningPushProtectionEnabledForNewRepositories;
        return this;
    }

    public GitHubOrganizationFullBuilder secretScanningPushProtectionCustomLink(final String secretScanningPushProtectionCustomLink) {
        this.secretScanningPushProtectionCustomLink = secretScanningPushProtectionCustomLink;
        return this;
    }

    public GitHubOrganizationFullBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubOrganizationFullBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubOrganizationFullBuilder archivedAt(final Instant archivedAt) {
        this.archivedAt = archivedAt;
        return this;
    }

    public GitHubOrganizationFullBuilder deployKeysEnabledForRepositories(final Boolean deployKeysEnabledForRepositories) {
        this.deployKeysEnabledForRepositories = deployKeysEnabledForRepositories;
        return this;
    }

    public GitHubOrganizationFullBuilder secretScanningValidityChecksEnabled(final Boolean secretScanningValidityChecksEnabled) {
        this.secretScanningValidityChecksEnabled = secretScanningValidityChecksEnabled;
        return this;
    }

    public GitHubOrganizationFull build() {
        return new GitHubOrganizationFull(login, id, nodeId, url, reposUrl, eventsUrl, hooksUrl, issuesUrl, membersUrl, publicMembersUrl, avatarUrl, description, name, company, blog, location, email, twitterUsername, isVerified, hasOrganizationProjects, hasRepositoryProjects, publicRepos, publicGists, followers, following, htmlUrl, type, totalPrivateRepos, ownedPrivateRepos, privateGists, diskUsage, collaborators, billingEmail, plan, defaultRepositoryPermission, defaultRepositoryBranch, membersCanCreateRepositories, twoFactorRequirementEnabled, membersAllowedRepositoryCreationType, membersCanCreatePublicRepositories, membersCanCreatePrivateRepositories, membersCanCreateInternalRepositories, membersCanCreatePages, membersCanCreatePublicPages, membersCanCreatePrivatePages, membersCanDeleteRepositories, membersCanChangeRepoVisibility, membersCanInviteOutsideCollaborators, membersCanDeleteIssues, displayCommenterFullNameSettingEnabled, readersCanCreateDiscussions, membersCanCreateTeams, membersCanViewDependencyInsights, membersCanForkPrivateRepositories, webCommitSignoffRequired, advancedSecurityEnabledForNewRepositories, dependabotAlertsEnabledForNewRepositories, dependabotSecurityUpdatesEnabledForNewRepositories, dependencyGraphEnabledForNewRepositories, secretScanningEnabledForNewRepositories, secretScanningPushProtectionEnabledForNewRepositories, secretScanningPushProtectionCustomLink, createdAt, updatedAt, archivedAt, deployKeysEnabledForRepositories, secretScanningValidityChecksEnabled);
    }
}
