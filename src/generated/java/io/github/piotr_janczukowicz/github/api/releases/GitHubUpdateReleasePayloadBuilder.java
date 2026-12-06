package io.github.piotr_janczukowicz.github.api.releases;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateReleasePayloadBuilder {

    private String tagName;
    private String targetCommitish;
    private String name;
    private String body;
    private Boolean draft;
    private Boolean prerelease;
    private GitHubReleaseMakeLatest makeLatest;
    private String discussionCategoryName;

    private GitHubUpdateReleasePayloadBuilder() {}

    public static GitHubUpdateReleasePayloadBuilder builder() {
        return new GitHubUpdateReleasePayloadBuilder();
    }

    public static GitHubUpdateReleasePayloadBuilder builder(final GitHubUpdateReleasePayload from) {
        return new GitHubUpdateReleasePayloadBuilder()
                .tagName(from.tagName())
                .targetCommitish(from.targetCommitish())
                .name(from.name())
                .body(from.body())
                .draft(from.draft())
                .prerelease(from.prerelease())
                .makeLatest(from.makeLatest())
                .discussionCategoryName(from.discussionCategoryName());
    }

    public GitHubUpdateReleasePayloadBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitHubUpdateReleasePayloadBuilder targetCommitish(final String targetCommitish) {
        this.targetCommitish = targetCommitish;
        return this;
    }

    public GitHubUpdateReleasePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateReleasePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubUpdateReleasePayloadBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubUpdateReleasePayloadBuilder prerelease(final Boolean prerelease) {
        this.prerelease = prerelease;
        return this;
    }

    public GitHubUpdateReleasePayloadBuilder makeLatest(final GitHubReleaseMakeLatest makeLatest) {
        this.makeLatest = makeLatest;
        return this;
    }

    public GitHubUpdateReleasePayloadBuilder discussionCategoryName(final String discussionCategoryName) {
        this.discussionCategoryName = discussionCategoryName;
        return this;
    }

    public GitHubUpdateReleasePayload build() {
        return new GitHubUpdateReleasePayload(tagName, targetCommitish, name, body, draft, prerelease, makeLatest, discussionCategoryName);
    }
}
