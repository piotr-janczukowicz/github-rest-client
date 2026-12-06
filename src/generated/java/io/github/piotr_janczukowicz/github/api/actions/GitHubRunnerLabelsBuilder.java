package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRunnerLabelsBuilder {

    private int totalCount;
    private List<GitHubRunnerLabel> labels;

    private GitHubRunnerLabelsBuilder() {}

    public static GitHubRunnerLabelsBuilder builder() {
        return new GitHubRunnerLabelsBuilder();
    }

    public static GitHubRunnerLabelsBuilder builder(final GitHubRunnerLabels from) {
        return new GitHubRunnerLabelsBuilder()
                .totalCount(from.totalCount())
                .labels(from.labels());
    }

    public GitHubRunnerLabelsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubRunnerLabelsBuilder labels(final List<GitHubRunnerLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubRunnerLabels build() {
        return new GitHubRunnerLabels(totalCount, labels);
    }
}
