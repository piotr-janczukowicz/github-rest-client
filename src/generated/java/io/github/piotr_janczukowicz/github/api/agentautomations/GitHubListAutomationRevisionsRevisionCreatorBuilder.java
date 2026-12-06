package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListAutomationRevisionsRevisionCreatorBuilder {

    private Long id;

    private GitHubListAutomationRevisionsRevisionCreatorBuilder() {}

    public static GitHubListAutomationRevisionsRevisionCreatorBuilder builder() {
        return new GitHubListAutomationRevisionsRevisionCreatorBuilder();
    }

    public static GitHubListAutomationRevisionsRevisionCreatorBuilder builder(final GitHubListAutomationRevisionsRevisionCreator from) {
        return new GitHubListAutomationRevisionsRevisionCreatorBuilder()
                .id(from.id());
    }

    public GitHubListAutomationRevisionsRevisionCreatorBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionCreator build() {
        return new GitHubListAutomationRevisionsRevisionCreator(id);
    }
}
