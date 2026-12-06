package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteAnalysisFilterBuilder {

    private String confirmDelete;

    private GitHubDeleteAnalysisFilterBuilder() {}

    public static GitHubDeleteAnalysisFilterBuilder builder() {
        return new GitHubDeleteAnalysisFilterBuilder();
    }

    public static GitHubDeleteAnalysisFilterBuilder builder(final GitHubDeleteAnalysisFilter from) {
        return new GitHubDeleteAnalysisFilterBuilder()
                .confirmDelete(from.confirmDelete());
    }

    public GitHubDeleteAnalysisFilterBuilder confirmDelete(final String confirmDelete) {
        this.confirmDelete = confirmDelete;
        return this;
    }

    public GitHubDeleteAnalysisFilter build() {
        return new GitHubDeleteAnalysisFilter(confirmDelete);
    }
}
