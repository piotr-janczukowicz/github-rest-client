package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubUserType;
import io.github.piotr_janczukowicz.github.api.common.GitHubUserViewType;
import java.time.Instant;

@Generated
public final class GitHubUserBuilder {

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
    private GitHubUserType type;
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
    private GitHubPlan plan;
    private Integer privateGists;
    private Integer totalPrivateRepos;
    private Integer ownedPrivateRepos;
    private Integer diskUsage;
    private Integer collaborators;

    private GitHubUserBuilder() {}

    public static GitHubUserBuilder builder() {
        return new GitHubUserBuilder();
    }

    public static GitHubUserBuilder builder(final GitHubUser from) {
        return new GitHubUserBuilder()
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
                .plan(from.plan())
                .privateGists(from.privateGists())
                .totalPrivateRepos(from.totalPrivateRepos())
                .ownedPrivateRepos(from.ownedPrivateRepos())
                .diskUsage(from.diskUsage())
                .collaborators(from.collaborators());
    }

    public GitHubUserBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubUserBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubUserBuilder userViewType(final GitHubUserViewType userViewType) {
        this.userViewType = userViewType;
        return this;
    }

    public GitHubUserBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubUserBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubUserBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubUserBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubUserBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubUserBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubUserBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubUserBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubUserBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubUserBuilder subscriptionsUrl(final String subscriptionsUrl) {
        this.subscriptionsUrl = subscriptionsUrl;
        return this;
    }

    public GitHubUserBuilder organizationsUrl(final String organizationsUrl) {
        this.organizationsUrl = organizationsUrl;
        return this;
    }

    public GitHubUserBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubUserBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubUserBuilder receivedEventsUrl(final String receivedEventsUrl) {
        this.receivedEventsUrl = receivedEventsUrl;
        return this;
    }

    public GitHubUserBuilder type(final GitHubUserType type) {
        this.type = type;
        return this;
    }

    public GitHubUserBuilder siteAdmin(final boolean siteAdmin) {
        this.siteAdmin = siteAdmin;
        return this;
    }

    public GitHubUserBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUserBuilder company(final String company) {
        this.company = company;
        return this;
    }

    public GitHubUserBuilder blog(final String blog) {
        this.blog = blog;
        return this;
    }

    public GitHubUserBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitHubUserBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubUserBuilder notificationEmail(final String notificationEmail) {
        this.notificationEmail = notificationEmail;
        return this;
    }

    public GitHubUserBuilder hireable(final Boolean hireable) {
        this.hireable = hireable;
        return this;
    }

    public GitHubUserBuilder bio(final String bio) {
        this.bio = bio;
        return this;
    }

    public GitHubUserBuilder twitterUsername(final String twitterUsername) {
        this.twitterUsername = twitterUsername;
        return this;
    }

    public GitHubUserBuilder publicRepos(final int publicRepos) {
        this.publicRepos = publicRepos;
        return this;
    }

    public GitHubUserBuilder publicGists(final int publicGists) {
        this.publicGists = publicGists;
        return this;
    }

    public GitHubUserBuilder followers(final int followers) {
        this.followers = followers;
        return this;
    }

    public GitHubUserBuilder following(final int following) {
        this.following = following;
        return this;
    }

    public GitHubUserBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubUserBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubUserBuilder plan(final GitHubPlan plan) {
        this.plan = plan;
        return this;
    }

    public GitHubUserBuilder privateGists(final Integer privateGists) {
        this.privateGists = privateGists;
        return this;
    }

    public GitHubUserBuilder totalPrivateRepos(final Integer totalPrivateRepos) {
        this.totalPrivateRepos = totalPrivateRepos;
        return this;
    }

    public GitHubUserBuilder ownedPrivateRepos(final Integer ownedPrivateRepos) {
        this.ownedPrivateRepos = ownedPrivateRepos;
        return this;
    }

    public GitHubUserBuilder diskUsage(final Integer diskUsage) {
        this.diskUsage = diskUsage;
        return this;
    }

    public GitHubUserBuilder collaborators(final Integer collaborators) {
        this.collaborators = collaborators;
        return this;
    }

    public GitHubUser build() {
        return new GitHubUser(login, id, userViewType, nodeId, avatarUrl, gravatarId, url, htmlUrl, followersUrl, followingUrl, gistsUrl, starredUrl, subscriptionsUrl, organizationsUrl, reposUrl, eventsUrl, receivedEventsUrl, type, siteAdmin, name, company, blog, location, email, notificationEmail, hireable, bio, twitterUsername, publicRepos, publicGists, followers, following, createdAt, updatedAt, plan, privateGists, totalPrivateRepos, ownedPrivateRepos, diskUsage, collaborators);
    }
}
