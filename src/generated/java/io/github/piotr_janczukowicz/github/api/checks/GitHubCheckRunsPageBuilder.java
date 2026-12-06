package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCheckRunsPageBuilder {

    private int totalCount;
    private List<GitHubCheckRun> checkRuns;

    private GitHubCheckRunsPageBuilder() {}

    public static GitHubCheckRunsPageBuilder builder() {
        return new GitHubCheckRunsPageBuilder();
    }

    public static GitHubCheckRunsPageBuilder builder(final GitHubCheckRunsPage from) {
        return new GitHubCheckRunsPageBuilder()
                .totalCount(from.totalCount())
                .checkRuns(from.checkRuns());
    }

    public GitHubCheckRunsPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubCheckRunsPageBuilder checkRuns(final List<GitHubCheckRun> checkRuns) {
        this.checkRuns = checkRuns;
        return this;
    }

    public GitHubCheckRunsPage build() {
        return new GitHubCheckRunsPage(totalCount, checkRuns);
    }
}
