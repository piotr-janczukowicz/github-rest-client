package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetAutomationRevisionResponseSnapshotCreatedByBuilder {

    private Long id;

    private GitHubGetAutomationRevisionResponseSnapshotCreatedByBuilder() {}

    public static GitHubGetAutomationRevisionResponseSnapshotCreatedByBuilder builder() {
        return new GitHubGetAutomationRevisionResponseSnapshotCreatedByBuilder();
    }

    public static GitHubGetAutomationRevisionResponseSnapshotCreatedByBuilder builder(final GitHubGetAutomationRevisionResponseSnapshotCreatedBy from) {
        return new GitHubGetAutomationRevisionResponseSnapshotCreatedByBuilder()
                .id(from.id());
    }

    public GitHubGetAutomationRevisionResponseSnapshotCreatedByBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubGetAutomationRevisionResponseSnapshotCreatedBy build() {
        return new GitHubGetAutomationRevisionResponseSnapshotCreatedBy(id);
    }
}
