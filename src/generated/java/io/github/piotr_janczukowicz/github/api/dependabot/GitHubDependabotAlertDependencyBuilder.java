package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDependabotAlertDependencyBuilder {

    private GitHubDependabotAlertPackage packageValue;
    private String manifestPath;
    private String versionRequirement;
    private GitHubDependabotAlertDependencyScope scope;
    private GitHubDependabotAlertDependencyRelationship relationship;

    private GitHubDependabotAlertDependencyBuilder() {}

    public static GitHubDependabotAlertDependencyBuilder builder() {
        return new GitHubDependabotAlertDependencyBuilder();
    }

    public static GitHubDependabotAlertDependencyBuilder builder(final GitHubDependabotAlertDependency from) {
        return new GitHubDependabotAlertDependencyBuilder()
                .packageValue(from.packageValue())
                .manifestPath(from.manifestPath())
                .versionRequirement(from.versionRequirement())
                .scope(from.scope())
                .relationship(from.relationship());
    }

    public GitHubDependabotAlertDependencyBuilder packageValue(final GitHubDependabotAlertPackage packageValue) {
        this.packageValue = packageValue;
        return this;
    }

    public GitHubDependabotAlertDependencyBuilder manifestPath(final String manifestPath) {
        this.manifestPath = manifestPath;
        return this;
    }

    public GitHubDependabotAlertDependencyBuilder versionRequirement(final String versionRequirement) {
        this.versionRequirement = versionRequirement;
        return this;
    }

    public GitHubDependabotAlertDependencyBuilder scope(final GitHubDependabotAlertDependencyScope scope) {
        this.scope = scope;
        return this;
    }

    public GitHubDependabotAlertDependencyBuilder relationship(final GitHubDependabotAlertDependencyRelationship relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitHubDependabotAlertDependency build() {
        return new GitHubDependabotAlertDependency(packageValue, manifestPath, versionRequirement, scope, relationship);
    }
}
