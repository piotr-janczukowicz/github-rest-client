package io.github.piotr_janczukowicz.github.api.releases;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateReleasePayloadBuilder {

    private String tagName;
    private String targetCommitish;
    private String name;
    private String body;
    private Boolean draft;
    private Boolean prerelease;
    private String discussionCategoryName;
    private Boolean generateReleaseNotes;
    private GitHubReleaseMakeLatest makeLatest;

    private GitHubCreateReleasePayloadBuilder() {}

    public static GitHubCreateReleasePayloadBuilder builder() {
        return new GitHubCreateReleasePayloadBuilder();
    }

    public static GitHubCreateReleasePayloadBuilder builder(final GitHubCreateReleasePayload from) {
        return new GitHubCreateReleasePayloadBuilder()
                .tagName(from.tagName())
                .targetCommitish(from.targetCommitish())
                .name(from.name())
                .body(from.body())
                .draft(from.draft())
                .prerelease(from.prerelease())
                .discussionCategoryName(from.discussionCategoryName())
                .generateReleaseNotes(from.generateReleaseNotes())
                .makeLatest(from.makeLatest());
    }

    public GitHubCreateReleasePayloadBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitHubCreateReleasePayloadBuilder targetCommitish(final String targetCommitish) {
        this.targetCommitish = targetCommitish;
        return this;
    }

    public GitHubCreateReleasePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateReleasePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCreateReleasePayloadBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubCreateReleasePayloadBuilder prerelease(final Boolean prerelease) {
        this.prerelease = prerelease;
        return this;
    }

    public GitHubCreateReleasePayloadBuilder discussionCategoryName(final String discussionCategoryName) {
        this.discussionCategoryName = discussionCategoryName;
        return this;
    }

    public GitHubCreateReleasePayloadBuilder generateReleaseNotes(final Boolean generateReleaseNotes) {
        this.generateReleaseNotes = generateReleaseNotes;
        return this;
    }

    public GitHubCreateReleasePayloadBuilder makeLatest(final GitHubReleaseMakeLatest makeLatest) {
        this.makeLatest = makeLatest;
        return this;
    }

    public GitHubCreateReleasePayload build() {
        return new GitHubCreateReleasePayload(tagName, targetCommitish, name, body, draft, prerelease, discussionCategoryName, generateReleaseNotes, makeLatest);
    }
}
