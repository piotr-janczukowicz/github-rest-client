package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubUserType;
import io.github.piotr_janczukowicz.github.api.common.GitHubUserViewType;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubUserSearchResultItemBuilder {

    private String login;
    private long id;
    private String nodeId;
    private String avatarUrl;
    private String gravatarId;
    private String url;
    private String htmlUrl;
    private String followersUrl;
    private String subscriptionsUrl;
    private String organizationsUrl;
    private String reposUrl;
    private String receivedEventsUrl;
    private GitHubUserType type;
    private double score;
    private String followingUrl;
    private String gistsUrl;
    private String starredUrl;
    private String eventsUrl;
    private Integer publicRepos;
    private Integer publicGists;
    private Integer followers;
    private Integer following;
    private Instant createdAt;
    private Instant updatedAt;
    private String name;
    private String bio;
    private String email;
    private String location;
    private boolean siteAdmin;
    private Boolean hireable;
    private List<GitHubSearchTextMatchItem> textMatches;
    private String blog;
    private String company;
    private Instant suspendedAt;
    private GitHubUserViewType userViewType;

    private GitHubUserSearchResultItemBuilder() {}

    public static GitHubUserSearchResultItemBuilder builder() {
        return new GitHubUserSearchResultItemBuilder();
    }

    public static GitHubUserSearchResultItemBuilder builder(final GitHubUserSearchResultItem from) {
        return new GitHubUserSearchResultItemBuilder()
                .login(from.login())
                .id(from.id())
                .nodeId(from.nodeId())
                .avatarUrl(from.avatarUrl())
                .gravatarId(from.gravatarId())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .followersUrl(from.followersUrl())
                .subscriptionsUrl(from.subscriptionsUrl())
                .organizationsUrl(from.organizationsUrl())
                .reposUrl(from.reposUrl())
                .receivedEventsUrl(from.receivedEventsUrl())
                .type(from.type())
                .score(from.score())
                .followingUrl(from.followingUrl())
                .gistsUrl(from.gistsUrl())
                .starredUrl(from.starredUrl())
                .eventsUrl(from.eventsUrl())
                .publicRepos(from.publicRepos())
                .publicGists(from.publicGists())
                .followers(from.followers())
                .following(from.following())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .name(from.name())
                .bio(from.bio())
                .email(from.email())
                .location(from.location())
                .siteAdmin(from.siteAdmin())
                .hireable(from.hireable())
                .textMatches(from.textMatches())
                .blog(from.blog())
                .company(from.company())
                .suspendedAt(from.suspendedAt())
                .userViewType(from.userViewType());
    }

    public GitHubUserSearchResultItemBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubUserSearchResultItemBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubUserSearchResultItemBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubUserSearchResultItemBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubUserSearchResultItemBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubUserSearchResultItemBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubUserSearchResultItemBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubUserSearchResultItemBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubUserSearchResultItemBuilder subscriptionsUrl(final String subscriptionsUrl) {
        this.subscriptionsUrl = subscriptionsUrl;
        return this;
    }

    public GitHubUserSearchResultItemBuilder organizationsUrl(final String organizationsUrl) {
        this.organizationsUrl = organizationsUrl;
        return this;
    }

    public GitHubUserSearchResultItemBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubUserSearchResultItemBuilder receivedEventsUrl(final String receivedEventsUrl) {
        this.receivedEventsUrl = receivedEventsUrl;
        return this;
    }

    public GitHubUserSearchResultItemBuilder type(final GitHubUserType type) {
        this.type = type;
        return this;
    }

    public GitHubUserSearchResultItemBuilder score(final double score) {
        this.score = score;
        return this;
    }

    public GitHubUserSearchResultItemBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubUserSearchResultItemBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubUserSearchResultItemBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubUserSearchResultItemBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubUserSearchResultItemBuilder publicRepos(final Integer publicRepos) {
        this.publicRepos = publicRepos;
        return this;
    }

    public GitHubUserSearchResultItemBuilder publicGists(final Integer publicGists) {
        this.publicGists = publicGists;
        return this;
    }

    public GitHubUserSearchResultItemBuilder followers(final Integer followers) {
        this.followers = followers;
        return this;
    }

    public GitHubUserSearchResultItemBuilder following(final Integer following) {
        this.following = following;
        return this;
    }

    public GitHubUserSearchResultItemBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubUserSearchResultItemBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubUserSearchResultItemBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUserSearchResultItemBuilder bio(final String bio) {
        this.bio = bio;
        return this;
    }

    public GitHubUserSearchResultItemBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubUserSearchResultItemBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitHubUserSearchResultItemBuilder siteAdmin(final boolean siteAdmin) {
        this.siteAdmin = siteAdmin;
        return this;
    }

    public GitHubUserSearchResultItemBuilder hireable(final Boolean hireable) {
        this.hireable = hireable;
        return this;
    }

    public GitHubUserSearchResultItemBuilder textMatches(final List<GitHubSearchTextMatchItem> textMatches) {
        this.textMatches = textMatches;
        return this;
    }

    public GitHubUserSearchResultItemBuilder blog(final String blog) {
        this.blog = blog;
        return this;
    }

    public GitHubUserSearchResultItemBuilder company(final String company) {
        this.company = company;
        return this;
    }

    public GitHubUserSearchResultItemBuilder suspendedAt(final Instant suspendedAt) {
        this.suspendedAt = suspendedAt;
        return this;
    }

    public GitHubUserSearchResultItemBuilder userViewType(final GitHubUserViewType userViewType) {
        this.userViewType = userViewType;
        return this;
    }

    public GitHubUserSearchResultItem build() {
        return new GitHubUserSearchResultItem(login, id, nodeId, avatarUrl, gravatarId, url, htmlUrl, followersUrl, subscriptionsUrl, organizationsUrl, reposUrl, receivedEventsUrl, type, score, followingUrl, gistsUrl, starredUrl, eventsUrl, publicRepos, publicGists, followers, following, createdAt, updatedAt, name, bio, email, location, siteAdmin, hireable, textMatches, blog, company, suspendedAt, userViewType);
    }
}
