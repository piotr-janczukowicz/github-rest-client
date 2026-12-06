package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListAutomationRevisionsRevisionSnapshotCreatedByBuilder {

    private Long id;

    private GitHubListAutomationRevisionsRevisionSnapshotCreatedByBuilder() {}

    public static GitHubListAutomationRevisionsRevisionSnapshotCreatedByBuilder builder() {
        return new GitHubListAutomationRevisionsRevisionSnapshotCreatedByBuilder();
    }

    public static GitHubListAutomationRevisionsRevisionSnapshotCreatedByBuilder builder(final GitHubListAutomationRevisionsRevisionSnapshotCreatedBy from) {
        return new GitHubListAutomationRevisionsRevisionSnapshotCreatedByBuilder()
                .id(from.id());
    }

    public GitHubListAutomationRevisionsRevisionSnapshotCreatedByBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionSnapshotCreatedBy build() {
        return new GitHubListAutomationRevisionsRevisionSnapshotCreatedBy(id);
    }
}
