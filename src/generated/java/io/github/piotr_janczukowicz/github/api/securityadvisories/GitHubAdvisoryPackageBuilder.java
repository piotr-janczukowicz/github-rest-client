package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAdvisoryPackageBuilder {

    private GitHubSecurityAdvisoryEcosystem ecosystem;
    private String name;

    private GitHubAdvisoryPackageBuilder() {}

    public static GitHubAdvisoryPackageBuilder builder() {
        return new GitHubAdvisoryPackageBuilder();
    }

    public static GitHubAdvisoryPackageBuilder builder(final GitHubAdvisoryPackage from) {
        return new GitHubAdvisoryPackageBuilder()
                .ecosystem(from.ecosystem())
                .name(from.name());
    }

    public GitHubAdvisoryPackageBuilder ecosystem(final GitHubSecurityAdvisoryEcosystem ecosystem) {
        this.ecosystem = ecosystem;
        return this;
    }

    public GitHubAdvisoryPackageBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubAdvisoryPackage build() {
        return new GitHubAdvisoryPackage(ecosystem, name);
    }
}
