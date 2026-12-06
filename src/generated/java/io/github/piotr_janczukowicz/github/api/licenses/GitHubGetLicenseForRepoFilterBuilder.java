package io.github.piotr_janczukowicz.github.api.licenses;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetLicenseForRepoFilterBuilder {

    private String ref;

    private GitHubGetLicenseForRepoFilterBuilder() {}

    public static GitHubGetLicenseForRepoFilterBuilder builder() {
        return new GitHubGetLicenseForRepoFilterBuilder();
    }

    public static GitHubGetLicenseForRepoFilterBuilder builder(final GitHubGetLicenseForRepoFilter from) {
        return new GitHubGetLicenseForRepoFilterBuilder()
                .ref(from.ref());
    }

    public GitHubGetLicenseForRepoFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubGetLicenseForRepoFilter build() {
        return new GitHubGetLicenseForRepoFilter(ref);
    }
}
