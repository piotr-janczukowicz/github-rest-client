package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubReactionRollup;
import io.github.piotr_janczukowicz.github.api.common.GitHubReleaseAsset;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubReleaseEventReleaseBuilder {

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
    private Boolean isShortDescriptionHtmlTruncated;
    private String shortDescriptionHtml;

    private GitHubReleaseEventReleaseBuilder() {}

    public static GitHubReleaseEventReleaseBuilder builder() {
        return new GitHubReleaseEventReleaseBuilder();
    }

    public static GitHubReleaseEventReleaseBuilder builder(final GitHubReleaseEventRelease from) {
        return new GitHubReleaseEventReleaseBuilder()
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
                .reactions(from.reactions())
                .isShortDescriptionHtmlTruncated(from.isShortDescriptionHtmlTruncated())
                .shortDescriptionHtml(from.shortDescriptionHtml());
    }

    public GitHubReleaseEventReleaseBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder assetsUrl(final String assetsUrl) {
        this.assetsUrl = assetsUrl;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder uploadUrl(final String uploadUrl) {
        this.uploadUrl = uploadUrl;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder tarballUrl(final String tarballUrl) {
        this.tarballUrl = tarballUrl;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder zipballUrl(final String zipballUrl) {
        this.zipballUrl = zipballUrl;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder targetCommitish(final String targetCommitish) {
        this.targetCommitish = targetCommitish;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder draft(final boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder prerelease(final boolean prerelease) {
        this.prerelease = prerelease;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder immutable(final Boolean immutable) {
        this.immutable = immutable;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder publishedAt(final Instant publishedAt) {
        this.publishedAt = publishedAt;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder author(final GitHubSimpleUser author) {
        this.author = author;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder assets(final List<GitHubReleaseAsset> assets) {
        this.assets = assets;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder bodyHtml(final String bodyHtml) {
        this.bodyHtml = bodyHtml;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder bodyText(final String bodyText) {
        this.bodyText = bodyText;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder mentionsCount(final Integer mentionsCount) {
        this.mentionsCount = mentionsCount;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder discussionUrl(final String discussionUrl) {
        this.discussionUrl = discussionUrl;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder reactions(final GitHubReactionRollup reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder isShortDescriptionHtmlTruncated(final Boolean isShortDescriptionHtmlTruncated) {
        this.isShortDescriptionHtmlTruncated = isShortDescriptionHtmlTruncated;
        return this;
    }

    public GitHubReleaseEventReleaseBuilder shortDescriptionHtml(final String shortDescriptionHtml) {
        this.shortDescriptionHtml = shortDescriptionHtml;
        return this;
    }

    public GitHubReleaseEventRelease build() {
        return new GitHubReleaseEventRelease(url, htmlUrl, assetsUrl, uploadUrl, tarballUrl, zipballUrl, id, nodeId, tagName, targetCommitish, name, body, draft, prerelease, immutable, createdAt, publishedAt, updatedAt, author, assets, bodyHtml, bodyText, mentionsCount, discussionUrl, reactions, isShortDescriptionHtmlTruncated, shortDescriptionHtml);
    }
}
