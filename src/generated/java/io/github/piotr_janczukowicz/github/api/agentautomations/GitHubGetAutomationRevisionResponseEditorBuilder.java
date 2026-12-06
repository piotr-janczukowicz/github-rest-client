package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetAutomationRevisionResponseEditorBuilder {

    private Long id;

    private GitHubGetAutomationRevisionResponseEditorBuilder() {}

    public static GitHubGetAutomationRevisionResponseEditorBuilder builder() {
        return new GitHubGetAutomationRevisionResponseEditorBuilder();
    }

    public static GitHubGetAutomationRevisionResponseEditorBuilder builder(final GitHubGetAutomationRevisionResponseEditor from) {
        return new GitHubGetAutomationRevisionResponseEditorBuilder()
                .id(from.id());
    }

    public GitHubGetAutomationRevisionResponseEditorBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubGetAutomationRevisionResponseEditor build() {
        return new GitHubGetAutomationRevisionResponseEditor(id);
    }
}
