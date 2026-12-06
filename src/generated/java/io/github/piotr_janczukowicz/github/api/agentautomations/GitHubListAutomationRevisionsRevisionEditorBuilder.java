package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListAutomationRevisionsRevisionEditorBuilder {

    private Long id;

    private GitHubListAutomationRevisionsRevisionEditorBuilder() {}

    public static GitHubListAutomationRevisionsRevisionEditorBuilder builder() {
        return new GitHubListAutomationRevisionsRevisionEditorBuilder();
    }

    public static GitHubListAutomationRevisionsRevisionEditorBuilder builder(final GitHubListAutomationRevisionsRevisionEditor from) {
        return new GitHubListAutomationRevisionsRevisionEditorBuilder()
                .id(from.id());
    }

    public GitHubListAutomationRevisionsRevisionEditorBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionEditor build() {
        return new GitHubListAutomationRevisionsRevisionEditor(id);
    }
}
