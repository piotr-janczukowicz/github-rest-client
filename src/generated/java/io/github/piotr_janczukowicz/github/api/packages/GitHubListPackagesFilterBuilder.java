package io.github.piotr_janczukowicz.github.api.packages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListPackagesFilterBuilder {

    private GitHubPackageType packageType;
    private GitHubPackageListVisibility visibility;

    private GitHubListPackagesFilterBuilder() {}

    public static GitHubListPackagesFilterBuilder builder() {
        return new GitHubListPackagesFilterBuilder();
    }

    public static GitHubListPackagesFilterBuilder builder(final GitHubListPackagesFilter from) {
        return new GitHubListPackagesFilterBuilder()
                .packageType(from.packageType())
                .visibility(from.visibility());
    }

    public GitHubListPackagesFilterBuilder packageType(final GitHubPackageType packageType) {
        this.packageType = packageType;
        return this;
    }

    public GitHubListPackagesFilterBuilder visibility(final GitHubPackageListVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubListPackagesFilter build() {
        return new GitHubListPackagesFilter(packageType, visibility);
    }
}
