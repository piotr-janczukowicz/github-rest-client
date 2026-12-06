package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDependabotAlertFirstPatchedVersionBuilder {

    private String identifier;

    private GitHubDependabotAlertFirstPatchedVersionBuilder() {}

    public static GitHubDependabotAlertFirstPatchedVersionBuilder builder() {
        return new GitHubDependabotAlertFirstPatchedVersionBuilder();
    }

    public static GitHubDependabotAlertFirstPatchedVersionBuilder builder(final GitHubDependabotAlertFirstPatchedVersion from) {
        return new GitHubDependabotAlertFirstPatchedVersionBuilder()
                .identifier(from.identifier());
    }

    public GitHubDependabotAlertFirstPatchedVersionBuilder identifier(final String identifier) {
        this.identifier = identifier;
        return this;
    }

    public GitHubDependabotAlertFirstPatchedVersion build() {
        return new GitHubDependabotAlertFirstPatchedVersion(identifier);
    }
}
