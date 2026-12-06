package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubLdapMappingUserBuilder {

    private String ldapDn;
    private String login;
    private long id;
    private String nodeId;
    private String avatarUrl;
    private String gravatarId;
    private String url;
    private String htmlUrl;
    private String followersUrl;
    private String followingUrl;
    private String gistsUrl;
    private String starredUrl;
    private String subscriptionsUrl;
    private String organizationsUrl;
    private String reposUrl;
    private String eventsUrl;
    private String receivedEventsUrl;
    private String type;
    private boolean siteAdmin;
    private String name;
    private String company;
    private String blog;
    private String location;
    private String email;
    private Boolean hireable;
    private String bio;
    private String twitterUsername;
    private int publicRepos;
    private int publicGists;
    private int followers;
    private int following;
    private Instant createdAt;
    private Instant updatedAt;
    private int privateGists;
    private int totalPrivateRepos;
    private int ownedPrivateRepos;
    private int diskUsage;
    private int collaborators;
    private boolean twoFactorAuthentication;
    private GitHubLdapMappingUserPlan plan;
    private Instant suspendedAt;
    private Boolean businessPlus;
    private String userViewType;

    private GitHubLdapMappingUserBuilder() {}

    public static GitHubLdapMappingUserBuilder builder() {
        return new GitHubLdapMappingUserBuilder();
    }

    public static GitHubLdapMappingUserBuilder builder(final GitHubLdapMappingUser from) {
        return new GitHubLdapMappingUserBuilder()
                .ldapDn(from.ldapDn())
                .login(from.login())
                .id(from.id())
                .nodeId(from.nodeId())
                .avatarUrl(from.avatarUrl())
                .gravatarId(from.gravatarId())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .followersUrl(from.followersUrl())
                .followingUrl(from.followingUrl())
                .gistsUrl(from.gistsUrl())
                .starredUrl(from.starredUrl())
                .subscriptionsUrl(from.subscriptionsUrl())
                .organizationsUrl(from.organizationsUrl())
                .reposUrl(from.reposUrl())
                .eventsUrl(from.eventsUrl())
                .receivedEventsUrl(from.receivedEventsUrl())
                .type(from.type())
                .siteAdmin(from.siteAdmin())
                .name(from.name())
                .company(from.company())
                .blog(from.blog())
                .location(from.location())
                .email(from.email())
                .hireable(from.hireable())
                .bio(from.bio())
                .twitterUsername(from.twitterUsername())
                .publicRepos(from.publicRepos())
                .publicGists(from.publicGists())
                .followers(from.followers())
                .following(from.following())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .privateGists(from.privateGists())
                .totalPrivateRepos(from.totalPrivateRepos())
                .ownedPrivateRepos(from.ownedPrivateRepos())
                .diskUsage(from.diskUsage())
                .collaborators(from.collaborators())
                .twoFactorAuthentication(from.twoFactorAuthentication())
                .plan(from.plan())
                .suspendedAt(from.suspendedAt())
                .businessPlus(from.businessPlus())
                .userViewType(from.userViewType());
    }

    public GitHubLdapMappingUserBuilder ldapDn(final String ldapDn) {
        this.ldapDn = ldapDn;
        return this;
    }

    public GitHubLdapMappingUserBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubLdapMappingUserBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubLdapMappingUserBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubLdapMappingUserBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubLdapMappingUserBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubLdapMappingUserBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubLdapMappingUserBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubLdapMappingUserBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubLdapMappingUserBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubLdapMappingUserBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubLdapMappingUserBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubLdapMappingUserBuilder subscriptionsUrl(final String subscriptionsUrl) {
        this.subscriptionsUrl = subscriptionsUrl;
        return this;
    }

    public GitHubLdapMappingUserBuilder organizationsUrl(final String organizationsUrl) {
        this.organizationsUrl = organizationsUrl;
        return this;
    }

    public GitHubLdapMappingUserBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubLdapMappingUserBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubLdapMappingUserBuilder receivedEventsUrl(final String receivedEventsUrl) {
        this.receivedEventsUrl = receivedEventsUrl;
        return this;
    }

    public GitHubLdapMappingUserBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubLdapMappingUserBuilder siteAdmin(final boolean siteAdmin) {
        this.siteAdmin = siteAdmin;
        return this;
    }

    public GitHubLdapMappingUserBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubLdapMappingUserBuilder company(final String company) {
        this.company = company;
        return this;
    }

    public GitHubLdapMappingUserBuilder blog(final String blog) {
        this.blog = blog;
        return this;
    }

    public GitHubLdapMappingUserBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitHubLdapMappingUserBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubLdapMappingUserBuilder hireable(final Boolean hireable) {
        this.hireable = hireable;
        return this;
    }

    public GitHubLdapMappingUserBuilder bio(final String bio) {
        this.bio = bio;
        return this;
    }

    public GitHubLdapMappingUserBuilder twitterUsername(final String twitterUsername) {
        this.twitterUsername = twitterUsername;
        return this;
    }

    public GitHubLdapMappingUserBuilder publicRepos(final int publicRepos) {
        this.publicRepos = publicRepos;
        return this;
    }

    public GitHubLdapMappingUserBuilder publicGists(final int publicGists) {
        this.publicGists = publicGists;
        return this;
    }

    public GitHubLdapMappingUserBuilder followers(final int followers) {
        this.followers = followers;
        return this;
    }

    public GitHubLdapMappingUserBuilder following(final int following) {
        this.following = following;
        return this;
    }

    public GitHubLdapMappingUserBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubLdapMappingUserBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubLdapMappingUserBuilder privateGists(final int privateGists) {
        this.privateGists = privateGists;
        return this;
    }

    public GitHubLdapMappingUserBuilder totalPrivateRepos(final int totalPrivateRepos) {
        this.totalPrivateRepos = totalPrivateRepos;
        return this;
    }

    public GitHubLdapMappingUserBuilder ownedPrivateRepos(final int ownedPrivateRepos) {
        this.ownedPrivateRepos = ownedPrivateRepos;
        return this;
    }

    public GitHubLdapMappingUserBuilder diskUsage(final int diskUsage) {
        this.diskUsage = diskUsage;
        return this;
    }

    public GitHubLdapMappingUserBuilder collaborators(final int collaborators) {
        this.collaborators = collaborators;
        return this;
    }

    public GitHubLdapMappingUserBuilder twoFactorAuthentication(final boolean twoFactorAuthentication) {
        this.twoFactorAuthentication = twoFactorAuthentication;
        return this;
    }

    public GitHubLdapMappingUserBuilder plan(final GitHubLdapMappingUserPlan plan) {
        this.plan = plan;
        return this;
    }

    public GitHubLdapMappingUserBuilder suspendedAt(final Instant suspendedAt) {
        this.suspendedAt = suspendedAt;
        return this;
    }

    public GitHubLdapMappingUserBuilder businessPlus(final Boolean businessPlus) {
        this.businessPlus = businessPlus;
        return this;
    }

    public GitHubLdapMappingUserBuilder userViewType(final String userViewType) {
        this.userViewType = userViewType;
        return this;
    }

    public GitHubLdapMappingUser build() {
        return new GitHubLdapMappingUser(ldapDn, login, id, nodeId, avatarUrl, gravatarId, url, htmlUrl, followersUrl, followingUrl, gistsUrl, starredUrl, subscriptionsUrl, organizationsUrl, reposUrl, eventsUrl, receivedEventsUrl, type, siteAdmin, name, company, blog, location, email, hireable, bio, twitterUsername, publicRepos, publicGists, followers, following, createdAt, updatedAt, privateGists, totalPrivateRepos, ownedPrivateRepos, diskUsage, collaborators, twoFactorAuthentication, plan, suspendedAt, businessPlus, userViewType);
    }
}
