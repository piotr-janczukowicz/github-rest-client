package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubListAutomationRevisionsResponseBuilder {

    private List<GitHubListAutomationRevisionsRevision> revisions;

    private GitHubListAutomationRevisionsResponseBuilder() {}

    public static GitHubListAutomationRevisionsResponseBuilder builder() {
        return new GitHubListAutomationRevisionsResponseBuilder();
    }

    public static GitHubListAutomationRevisionsResponseBuilder builder(final GitHubListAutomationRevisionsResponse from) {
        return new GitHubListAutomationRevisionsResponseBuilder()
                .revisions(from.revisions());
    }

    public GitHubListAutomationRevisionsResponseBuilder revisions(final List<GitHubListAutomationRevisionsRevision> revisions) {
        this.revisions = revisions;
        return this;
    }

    public GitHubListAutomationRevisionsResponse build() {
        return new GitHubListAutomationRevisionsResponse(revisions);
    }
}
