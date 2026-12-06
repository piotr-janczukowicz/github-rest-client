package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterprisePatternConfigsResultBuilder {

    private String patternConfigVersion;

    private GitHubUpdateEnterprisePatternConfigsResultBuilder() {}

    public static GitHubUpdateEnterprisePatternConfigsResultBuilder builder() {
        return new GitHubUpdateEnterprisePatternConfigsResultBuilder();
    }

    public static GitHubUpdateEnterprisePatternConfigsResultBuilder builder(final GitHubUpdateEnterprisePatternConfigsResult from) {
        return new GitHubUpdateEnterprisePatternConfigsResultBuilder()
                .patternConfigVersion(from.patternConfigVersion());
    }

    public GitHubUpdateEnterprisePatternConfigsResultBuilder patternConfigVersion(final String patternConfigVersion) {
        this.patternConfigVersion = patternConfigVersion;
        return this;
    }

    public GitHubUpdateEnterprisePatternConfigsResult build() {
        return new GitHubUpdateEnterprisePatternConfigsResult(patternConfigVersion);
    }
}
