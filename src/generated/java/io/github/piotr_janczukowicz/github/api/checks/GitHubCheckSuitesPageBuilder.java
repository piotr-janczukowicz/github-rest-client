package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCheckSuitesPageBuilder {

    private int totalCount;
    private List<GitHubCheckSuite> checkSuites;

    private GitHubCheckSuitesPageBuilder() {}

    public static GitHubCheckSuitesPageBuilder builder() {
        return new GitHubCheckSuitesPageBuilder();
    }

    public static GitHubCheckSuitesPageBuilder builder(final GitHubCheckSuitesPage from) {
        return new GitHubCheckSuitesPageBuilder()
                .totalCount(from.totalCount())
                .checkSuites(from.checkSuites());
    }

    public GitHubCheckSuitesPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubCheckSuitesPageBuilder checkSuites(final List<GitHubCheckSuite> checkSuites) {
        this.checkSuites = checkSuites;
        return this;
    }

    public GitHubCheckSuitesPage build() {
        return new GitHubCheckSuitesPage(totalCount, checkSuites);
    }
}
