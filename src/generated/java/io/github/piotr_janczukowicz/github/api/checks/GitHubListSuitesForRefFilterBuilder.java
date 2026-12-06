package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListSuitesForRefFilterBuilder {

    private Long appId;
    private String checkName;

    private GitHubListSuitesForRefFilterBuilder() {}

    public static GitHubListSuitesForRefFilterBuilder builder() {
        return new GitHubListSuitesForRefFilterBuilder();
    }

    public static GitHubListSuitesForRefFilterBuilder builder(final GitHubListSuitesForRefFilter from) {
        return new GitHubListSuitesForRefFilterBuilder()
                .appId(from.appId())
                .checkName(from.checkName());
    }

    public GitHubListSuitesForRefFilterBuilder appId(final Long appId) {
        this.appId = appId;
        return this;
    }

    public GitHubListSuitesForRefFilterBuilder checkName(final String checkName) {
        this.checkName = checkName;
        return this;
    }

    public GitHubListSuitesForRefFilter build() {
        return new GitHubListSuitesForRefFilter(appId, checkName);
    }
}
