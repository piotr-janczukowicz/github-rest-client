package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubReleaseBuilder {

    private String url;
    private String htmlUrl;
    private String assetsUrl;
    private String uploadUrl;
    private String tarballUrl;
    private String zipballUrl;
    private long id;
    private String nodeId;
    private String tagName;
    private String targetCommitish;
    private String name;
    private String body;
    private boolean draft;
    private boolean prerelease;
    private Boolean immutable;
    private Instant createdAt;
    private Instant publishedAt;
    private Instant updatedAt;
    private GitHubSimpleUser author;
    private List<GitHubReleaseAsset> assets;
    private String bodyHtml;
    private String bodyText;
    private Integer mentionsCount;
    private String discussionUrl;
    private GitHubReactionRollup reactions;

    private GitHubReleaseBuilder() {}

    public static GitHubReleaseBuilder builder() {
        return new GitHubReleaseBuilder();
    }

    public static GitHubReleaseBuilder builder(final GitHubRelease from) {
        return new GitHubReleaseBuilder()
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .assetsUrl(from.assetsUrl())
                .uploadUrl(from.uploadUrl())
                .tarballUrl(from.tarballUrl())
                .zipballUrl(from.zipballUrl())
                .id(from.id())
                .nodeId(from.nodeId())
                .tagName(from.tagName())
                .targetCommitish(from.targetCommitish())
                .name(from.name())
                .body(from.body())
                .draft(from.draft())
                .prerelease(from.prerelease())
                .immutable(from.immutable())
                .createdAt(from.createdAt())
                .publishedAt(from.publishedAt())
                .updatedAt(from.updatedAt())
                .author(from.author())
                .assets(from.assets())
                .bodyHtml(from.bodyHtml())
                .bodyText(from.bodyText())
                .mentionsCount(from.mentionsCount())
                .discussionUrl(from.discussionUrl())
                .reactions(from.reactions());
    }

    public GitHubReleaseBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubReleaseBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubReleaseBuilder assetsUrl(final String assetsUrl) {
        this.assetsUrl = assetsUrl;
        return this;
    }

    public GitHubReleaseBuilder uploadUrl(final String uploadUrl) {
        this.uploadUrl = uploadUrl;
        return this;
    }

    public GitHubReleaseBuilder tarballUrl(final String tarballUrl) {
        this.tarballUrl = tarballUrl;
        return this;
    }

    public GitHubReleaseBuilder zipballUrl(final String zipballUrl) {
        this.zipballUrl = zipballUrl;
        return this;
    }

    public GitHubReleaseBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubReleaseBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubReleaseBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitHubReleaseBuilder targetCommitish(final String targetCommitish) {
        this.targetCommitish = targetCommitish;
        return this;
    }

    public GitHubReleaseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubReleaseBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubReleaseBuilder draft(final boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubReleaseBuilder prerelease(final boolean prerelease) {
        this.prerelease = prerelease;
        return this;
    }

    public GitHubReleaseBuilder immutable(final Boolean immutable) {
        this.immutable = immutable;
        return this;
    }

    public GitHubReleaseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubReleaseBuilder publishedAt(final Instant publishedAt) {
        this.publishedAt = publishedAt;
        return this;
    }

    public GitHubReleaseBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubReleaseBuilder author(final GitHubSimpleUser author) {
        this.author = author;
        return this;
    }

    public GitHubReleaseBuilder assets(final List<GitHubReleaseAsset> assets) {
        this.assets = assets;
        return this;
    }

    public GitHubReleaseBuilder bodyHtml(final String bodyHtml) {
        this.bodyHtml = bodyHtml;
        return this;
    }

    public GitHubReleaseBuilder bodyText(final String bodyText) {
        this.bodyText = bodyText;
        return this;
    }

    public GitHubReleaseBuilder mentionsCount(final Integer mentionsCount) {
        this.mentionsCount = mentionsCount;
        return this;
    }

    public GitHubReleaseBuilder discussionUrl(final String discussionUrl) {
        this.discussionUrl = discussionUrl;
        return this;
    }

    public GitHubReleaseBuilder reactions(final GitHubReactionRollup reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubRelease build() {
        return new GitHubRelease(url, htmlUrl, assetsUrl, uploadUrl, tarballUrl, zipballUrl, id, nodeId, tagName, targetCommitish, name, body, draft, prerelease, immutable, createdAt, publishedAt, updatedAt, author, assets, bodyHtml, bodyText, mentionsCount, discussionUrl, reactions);
    }
}
