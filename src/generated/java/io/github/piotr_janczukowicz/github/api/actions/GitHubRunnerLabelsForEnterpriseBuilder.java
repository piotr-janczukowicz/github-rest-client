package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRunnerLabelsForEnterpriseBuilder {

    private int totalCount;
    private List<GitHubRunnerLabel> labels;

    private GitHubRunnerLabelsForEnterpriseBuilder() {}

    public static GitHubRunnerLabelsForEnterpriseBuilder builder() {
        return new GitHubRunnerLabelsForEnterpriseBuilder();
    }

    public static GitHubRunnerLabelsForEnterpriseBuilder builder(final GitHubRunnerLabelsForEnterprise from) {
        return new GitHubRunnerLabelsForEnterpriseBuilder()
                .totalCount(from.totalCount())
                .labels(from.labels());
    }

    public GitHubRunnerLabelsForEnterpriseBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubRunnerLabelsForEnterpriseBuilder labels(final List<GitHubRunnerLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubRunnerLabelsForEnterprise build() {
        return new GitHubRunnerLabelsForEnterprise(totalCount, labels);
    }
}
