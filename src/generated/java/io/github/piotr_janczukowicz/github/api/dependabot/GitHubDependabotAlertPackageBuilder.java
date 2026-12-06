package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDependabotAlertPackageBuilder {

    private String ecosystem;
    private String name;

    private GitHubDependabotAlertPackageBuilder() {}

    public static GitHubDependabotAlertPackageBuilder builder() {
        return new GitHubDependabotAlertPackageBuilder();
    }

    public static GitHubDependabotAlertPackageBuilder builder(final GitHubDependabotAlertPackage from) {
        return new GitHubDependabotAlertPackageBuilder()
                .ecosystem(from.ecosystem())
                .name(from.name());
    }

    public GitHubDependabotAlertPackageBuilder ecosystem(final String ecosystem) {
        this.ecosystem = ecosystem;
        return this;
    }

    public GitHubDependabotAlertPackageBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubDependabotAlertPackage build() {
        return new GitHubDependabotAlertPackage(ecosystem, name);
    }
}
