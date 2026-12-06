package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubUserViewType;
import java.time.Instant;

@Generated
public final class GitHubAuthenticatedUserBuilder {

    private String login;
    private long id;
    private GitHubUserViewType userViewType;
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
    private String notificationEmail;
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
    private GitHubPlan plan;
    private Boolean businessPlus;
    private String ldapDn;

    private GitHubAuthenticatedUserBuilder() {}

    public static GitHubAuthenticatedUserBuilder builder() {
        return new GitHubAuthenticatedUserBuilder();
    }

    public static GitHubAuthenticatedUserBuilder builder(final GitHubAuthenticatedUser from) {
        return new GitHubAuthenticatedUserBuilder()
                .login(from.login())
                .id(from.id())
                .userViewType(from.userViewType())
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
                .notificationEmail(from.notificationEmail())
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
                .businessPlus(from.businessPlus())
                .ldapDn(from.ldapDn());
    }

    public GitHubAuthenticatedUserBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubAuthenticatedUserBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubAuthenticatedUserBuilder userViewType(final GitHubUserViewType userViewType) {
        this.userViewType = userViewType;
        return this;
    }

    public GitHubAuthenticatedUserBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubAuthenticatedUserBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubAuthenticatedUserBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubAuthenticatedUserBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubAuthenticatedUserBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubAuthenticatedUserBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubAuthenticatedUserBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubAuthenticatedUserBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubAuthenticatedUserBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubAuthenticatedUserBuilder subscriptionsUrl(final String subscriptionsUrl) {
        this.subscriptionsUrl = subscriptionsUrl;
        return this;
    }

    public GitHubAuthenticatedUserBuilder organizationsUrl(final String organizationsUrl) {
        this.organizationsUrl = organizationsUrl;
        return this;
    }

    public GitHubAuthenticatedUserBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubAuthenticatedUserBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubAuthenticatedUserBuilder receivedEventsUrl(final String receivedEventsUrl) {
        this.receivedEventsUrl = receivedEventsUrl;
        return this;
    }

    public GitHubAuthenticatedUserBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubAuthenticatedUserBuilder siteAdmin(final boolean siteAdmin) {
        this.siteAdmin = siteAdmin;
        return this;
    }

    public GitHubAuthenticatedUserBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubAuthenticatedUserBuilder company(final String company) {
        this.company = company;
        return this;
    }

    public GitHubAuthenticatedUserBuilder blog(final String blog) {
        this.blog = blog;
        return this;
    }

    public GitHubAuthenticatedUserBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitHubAuthenticatedUserBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubAuthenticatedUserBuilder notificationEmail(final String notificationEmail) {
        this.notificationEmail = notificationEmail;
        return this;
    }

    public GitHubAuthenticatedUserBuilder hireable(final Boolean hireable) {
        this.hireable = hireable;
        return this;
    }

    public GitHubAuthenticatedUserBuilder bio(final String bio) {
        this.bio = bio;
        return this;
    }

    public GitHubAuthenticatedUserBuilder twitterUsername(final String twitterUsername) {
        this.twitterUsername = twitterUsername;
        return this;
    }

    public GitHubAuthenticatedUserBuilder publicRepos(final int publicRepos) {
        this.publicRepos = publicRepos;
        return this;
    }

    public GitHubAuthenticatedUserBuilder publicGists(final int publicGists) {
        this.publicGists = publicGists;
        return this;
    }

    public GitHubAuthenticatedUserBuilder followers(final int followers) {
        this.followers = followers;
        return this;
    }

    public GitHubAuthenticatedUserBuilder following(final int following) {
        this.following = following;
        return this;
    }

    public GitHubAuthenticatedUserBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubAuthenticatedUserBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubAuthenticatedUserBuilder privateGists(final int privateGists) {
        this.privateGists = privateGists;
        return this;
    }

    public GitHubAuthenticatedUserBuilder totalPrivateRepos(final int totalPrivateRepos) {
        this.totalPrivateRepos = totalPrivateRepos;
        return this;
    }

    public GitHubAuthenticatedUserBuilder ownedPrivateRepos(final int ownedPrivateRepos) {
        this.ownedPrivateRepos = ownedPrivateRepos;
        return this;
    }

    public GitHubAuthenticatedUserBuilder diskUsage(final int diskUsage) {
        this.diskUsage = diskUsage;
        return this;
    }

    public GitHubAuthenticatedUserBuilder collaborators(final int collaborators) {
        this.collaborators = collaborators;
        return this;
    }

    public GitHubAuthenticatedUserBuilder twoFactorAuthentication(final boolean twoFactorAuthentication) {
        this.twoFactorAuthentication = twoFactorAuthentication;
        return this;
    }

    public GitHubAuthenticatedUserBuilder plan(final GitHubPlan plan) {
        this.plan = plan;
        return this;
    }

    public GitHubAuthenticatedUserBuilder businessPlus(final Boolean businessPlus) {
        this.businessPlus = businessPlus;
        return this;
    }

    public GitHubAuthenticatedUserBuilder ldapDn(final String ldapDn) {
        this.ldapDn = ldapDn;
        return this;
    }

    public GitHubAuthenticatedUser build() {
        return new GitHubAuthenticatedUser(login, id, userViewType, nodeId, avatarUrl, gravatarId, url, htmlUrl, followersUrl, followingUrl, gistsUrl, starredUrl, subscriptionsUrl, organizationsUrl, reposUrl, eventsUrl, receivedEventsUrl, type, siteAdmin, name, company, blog, location, email, notificationEmail, hireable, bio, twitterUsername, publicRepos, publicGists, followers, following, createdAt, updatedAt, privateGists, totalPrivateRepos, ownedPrivateRepos, diskUsage, collaborators, twoFactorAuthentication, plan, businessPlus, ldapDn);
    }
}
