package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsHostedRunnerCustomImageBuilder {

    private long id;
    private String platform;
    private long totalVersionsSize;
    private String name;
    private String source;
    private int versionsCount;
    private String latestVersion;
    private String state;

    private GitHubActionsHostedRunnerCustomImageBuilder() {}

    public static GitHubActionsHostedRunnerCustomImageBuilder builder() {
        return new GitHubActionsHostedRunnerCustomImageBuilder();
    }

    public static GitHubActionsHostedRunnerCustomImageBuilder builder(final GitHubActionsHostedRunnerCustomImage from) {
        return new GitHubActionsHostedRunnerCustomImageBuilder()
                .id(from.id())
                .platform(from.platform())
                .totalVersionsSize(from.totalVersionsSize())
                .name(from.name())
                .source(from.source())
                .versionsCount(from.versionsCount())
                .latestVersion(from.latestVersion())
                .state(from.state());
    }

    public GitHubActionsHostedRunnerCustomImageBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubActionsHostedRunnerCustomImageBuilder platform(final String platform) {
        this.platform = platform;
        return this;
    }

    public GitHubActionsHostedRunnerCustomImageBuilder totalVersionsSize(final long totalVersionsSize) {
        this.totalVersionsSize = totalVersionsSize;
        return this;
    }

    public GitHubActionsHostedRunnerCustomImageBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubActionsHostedRunnerCustomImageBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitHubActionsHostedRunnerCustomImageBuilder versionsCount(final int versionsCount) {
        this.versionsCount = versionsCount;
        return this;
    }

    public GitHubActionsHostedRunnerCustomImageBuilder latestVersion(final String latestVersion) {
        this.latestVersion = latestVersion;
        return this;
    }

    public GitHubActionsHostedRunnerCustomImageBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubActionsHostedRunnerCustomImage build() {
        return new GitHubActionsHostedRunnerCustomImage(id, platform, totalVersionsSize, name, source, versionsCount, latestVersion, state);
    }
}
