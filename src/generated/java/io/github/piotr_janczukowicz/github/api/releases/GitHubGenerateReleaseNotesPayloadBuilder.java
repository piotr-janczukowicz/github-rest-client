package io.github.piotr_janczukowicz.github.api.releases;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGenerateReleaseNotesPayloadBuilder {

    private String tagName;
    private String targetCommitish;
    private String previousTagName;
    private String configurationFilePath;

    private GitHubGenerateReleaseNotesPayloadBuilder() {}

    public static GitHubGenerateReleaseNotesPayloadBuilder builder() {
        return new GitHubGenerateReleaseNotesPayloadBuilder();
    }

    public static GitHubGenerateReleaseNotesPayloadBuilder builder(final GitHubGenerateReleaseNotesPayload from) {
        return new GitHubGenerateReleaseNotesPayloadBuilder()
                .tagName(from.tagName())
                .targetCommitish(from.targetCommitish())
                .previousTagName(from.previousTagName())
                .configurationFilePath(from.configurationFilePath());
    }

    public GitHubGenerateReleaseNotesPayloadBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitHubGenerateReleaseNotesPayloadBuilder targetCommitish(final String targetCommitish) {
        this.targetCommitish = targetCommitish;
        return this;
    }

    public GitHubGenerateReleaseNotesPayloadBuilder previousTagName(final String previousTagName) {
        this.previousTagName = previousTagName;
        return this;
    }

    public GitHubGenerateReleaseNotesPayloadBuilder configurationFilePath(final String configurationFilePath) {
        this.configurationFilePath = configurationFilePath;
        return this;
    }

    public GitHubGenerateReleaseNotesPayload build() {
        return new GitHubGenerateReleaseNotesPayload(tagName, targetCommitish, previousTagName, configurationFilePath);
    }
}
