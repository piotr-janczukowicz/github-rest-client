package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeamOrganizationPlan;
import java.time.Instant;

@Generated
public final class GitHubTeamOrganizationBuilder {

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
    private Instant createdAt;
    private String type;
    private Integer totalPrivateRepos;
    private Integer ownedPrivateRepos;
    private Integer privateGists;
    private Integer diskUsage;
    private Integer collaborators;
    private String billingEmail;
    private GitHubTeamOrganizationPlan plan;
    private String defaultRepositoryPermission;
    private Boolean membersCanCreateRepositories;
    private Boolean twoFactorRequirementEnabled;
    private String membersAllowedRepositoryCreationType;
    private Boolean membersCanCreatePublicRepositories;
    private Boolean membersCanCreatePrivateRepositories;
    private Boolean membersCanCreateInternalRepositories;
    private Boolean membersCanCreatePages;
    private Boolean membersCanCreatePublicPages;
    private Boolean membersCanCreatePrivatePages;
    private Boolean membersCanForkPrivateRepositories;
    private Boolean webCommitSignoffRequired;
    private Instant updatedAt;
    private Instant archivedAt;

    private GitHubTeamOrganizationBuilder() {}

    public static GitHubTeamOrganizationBuilder builder() {
        return new GitHubTeamOrganizationBuilder();
    }

    public static GitHubTeamOrganizationBuilder builder(final GitHubTeamOrganization from) {
        return new GitHubTeamOrganizationBuilder()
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
                .createdAt(from.createdAt())
                .type(from.type())
                .totalPrivateRepos(from.totalPrivateRepos())
                .ownedPrivateRepos(from.ownedPrivateRepos())
                .privateGists(from.privateGists())
                .diskUsage(from.diskUsage())
                .collaborators(from.collaborators())
                .billingEmail(from.billingEmail())
                .plan(from.plan())
                .defaultRepositoryPermission(from.defaultRepositoryPermission())
                .membersCanCreateRepositories(from.membersCanCreateRepositories())
                .twoFactorRequirementEnabled(from.twoFactorRequirementEnabled())
                .membersAllowedRepositoryCreationType(from.membersAllowedRepositoryCreationType())
                .membersCanCreatePublicRepositories(from.membersCanCreatePublicRepositories())
                .membersCanCreatePrivateRepositories(from.membersCanCreatePrivateRepositories())
                .membersCanCreateInternalRepositories(from.membersCanCreateInternalRepositories())
                .membersCanCreatePages(from.membersCanCreatePages())
                .membersCanCreatePublicPages(from.membersCanCreatePublicPages())
                .membersCanCreatePrivatePages(from.membersCanCreatePrivatePages())
                .membersCanForkPrivateRepositories(from.membersCanForkPrivateRepositories())
                .webCommitSignoffRequired(from.webCommitSignoffRequired())
                .updatedAt(from.updatedAt())
                .archivedAt(from.archivedAt());
    }

    public GitHubTeamOrganizationBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubTeamOrganizationBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubTeamOrganizationBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubTeamOrganizationBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubTeamOrganizationBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubTeamOrganizationBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubTeamOrganizationBuilder hooksUrl(final String hooksUrl) {
        this.hooksUrl = hooksUrl;
        return this;
    }

    public GitHubTeamOrganizationBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitHubTeamOrganizationBuilder membersUrl(final String membersUrl) {
        this.membersUrl = membersUrl;
        return this;
    }

    public GitHubTeamOrganizationBuilder publicMembersUrl(final String publicMembersUrl) {
        this.publicMembersUrl = publicMembersUrl;
        return this;
    }

    public GitHubTeamOrganizationBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubTeamOrganizationBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubTeamOrganizationBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubTeamOrganizationBuilder company(final String company) {
        this.company = company;
        return this;
    }

    public GitHubTeamOrganizationBuilder blog(final String blog) {
        this.blog = blog;
        return this;
    }

    public GitHubTeamOrganizationBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitHubTeamOrganizationBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubTeamOrganizationBuilder twitterUsername(final String twitterUsername) {
        this.twitterUsername = twitterUsername;
        return this;
    }

    public GitHubTeamOrganizationBuilder isVerified(final Boolean isVerified) {
        this.isVerified = isVerified;
        return this;
    }

    public GitHubTeamOrganizationBuilder hasOrganizationProjects(final boolean hasOrganizationProjects) {
        this.hasOrganizationProjects = hasOrganizationProjects;
        return this;
    }

    public GitHubTeamOrganizationBuilder hasRepositoryProjects(final boolean hasRepositoryProjects) {
        this.hasRepositoryProjects = hasRepositoryProjects;
        return this;
    }

    public GitHubTeamOrganizationBuilder publicRepos(final int publicRepos) {
        this.publicRepos = publicRepos;
        return this;
    }

    public GitHubTeamOrganizationBuilder publicGists(final int publicGists) {
        this.publicGists = publicGists;
        return this;
    }

    public GitHubTeamOrganizationBuilder followers(final int followers) {
        this.followers = followers;
        return this;
    }

    public GitHubTeamOrganizationBuilder following(final int following) {
        this.following = following;
        return this;
    }

    public GitHubTeamOrganizationBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubTeamOrganizationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubTeamOrganizationBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubTeamOrganizationBuilder totalPrivateRepos(final Integer totalPrivateRepos) {
        this.totalPrivateRepos = totalPrivateRepos;
        return this;
    }

    public GitHubTeamOrganizationBuilder ownedPrivateRepos(final Integer ownedPrivateRepos) {
        this.ownedPrivateRepos = ownedPrivateRepos;
        return this;
    }

    public GitHubTeamOrganizationBuilder privateGists(final Integer privateGists) {
        this.privateGists = privateGists;
        return this;
    }

    public GitHubTeamOrganizationBuilder diskUsage(final Integer diskUsage) {
        this.diskUsage = diskUsage;
        return this;
    }

    public GitHubTeamOrganizationBuilder collaborators(final Integer collaborators) {
        this.collaborators = collaborators;
        return this;
    }

    public GitHubTeamOrganizationBuilder billingEmail(final String billingEmail) {
        this.billingEmail = billingEmail;
        return this;
    }

    public GitHubTeamOrganizationBuilder plan(final GitHubTeamOrganizationPlan plan) {
        this.plan = plan;
        return this;
    }

    public GitHubTeamOrganizationBuilder defaultRepositoryPermission(final String defaultRepositoryPermission) {
        this.defaultRepositoryPermission = defaultRepositoryPermission;
        return this;
    }

    public GitHubTeamOrganizationBuilder membersCanCreateRepositories(final Boolean membersCanCreateRepositories) {
        this.membersCanCreateRepositories = membersCanCreateRepositories;
        return this;
    }

    public GitHubTeamOrganizationBuilder twoFactorRequirementEnabled(final Boolean twoFactorRequirementEnabled) {
        this.twoFactorRequirementEnabled = twoFactorRequirementEnabled;
        return this;
    }

    public GitHubTeamOrganizationBuilder membersAllowedRepositoryCreationType(final String membersAllowedRepositoryCreationType) {
        this.membersAllowedRepositoryCreationType = membersAllowedRepositoryCreationType;
        return this;
    }

    public GitHubTeamOrganizationBuilder membersCanCreatePublicRepositories(final Boolean membersCanCreatePublicRepositories) {
        this.membersCanCreatePublicRepositories = membersCanCreatePublicRepositories;
        return this;
    }

    public GitHubTeamOrganizationBuilder membersCanCreatePrivateRepositories(final Boolean membersCanCreatePrivateRepositories) {
        this.membersCanCreatePrivateRepositories = membersCanCreatePrivateRepositories;
        return this;
    }

    public GitHubTeamOrganizationBuilder membersCanCreateInternalRepositories(final Boolean membersCanCreateInternalRepositories) {
        this.membersCanCreateInternalRepositories = membersCanCreateInternalRepositories;
        return this;
    }

    public GitHubTeamOrganizationBuilder membersCanCreatePages(final Boolean membersCanCreatePages) {
        this.membersCanCreatePages = membersCanCreatePages;
        return this;
    }

    public GitHubTeamOrganizationBuilder membersCanCreatePublicPages(final Boolean membersCanCreatePublicPages) {
        this.membersCanCreatePublicPages = membersCanCreatePublicPages;
        return this;
    }

    public GitHubTeamOrganizationBuilder membersCanCreatePrivatePages(final Boolean membersCanCreatePrivatePages) {
        this.membersCanCreatePrivatePages = membersCanCreatePrivatePages;
        return this;
    }

    public GitHubTeamOrganizationBuilder membersCanForkPrivateRepositories(final Boolean membersCanForkPrivateRepositories) {
        this.membersCanForkPrivateRepositories = membersCanForkPrivateRepositories;
        return this;
    }

    public GitHubTeamOrganizationBuilder webCommitSignoffRequired(final Boolean webCommitSignoffRequired) {
        this.webCommitSignoffRequired = webCommitSignoffRequired;
        return this;
    }

    public GitHubTeamOrganizationBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubTeamOrganizationBuilder archivedAt(final Instant archivedAt) {
        this.archivedAt = archivedAt;
        return this;
    }

    public GitHubTeamOrganization build() {
        return new GitHubTeamOrganization(login, id, nodeId, url, reposUrl, eventsUrl, hooksUrl, issuesUrl, membersUrl, publicMembersUrl, avatarUrl, description, name, company, blog, location, email, twitterUsername, isVerified, hasOrganizationProjects, hasRepositoryProjects, publicRepos, publicGists, followers, following, htmlUrl, createdAt, type, totalPrivateRepos, ownedPrivateRepos, privateGists, diskUsage, collaborators, billingEmail, plan, defaultRepositoryPermission, membersCanCreateRepositories, twoFactorRequirementEnabled, membersAllowedRepositoryCreationType, membersCanCreatePublicRepositories, membersCanCreatePrivateRepositories, membersCanCreateInternalRepositories, membersCanCreatePages, membersCanCreatePublicPages, membersCanCreatePrivatePages, membersCanForkPrivateRepositories, webCommitSignoffRequired, updatedAt, archivedAt);
    }
}
