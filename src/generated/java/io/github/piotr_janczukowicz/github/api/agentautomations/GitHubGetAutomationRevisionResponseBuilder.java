package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubGetAutomationRevisionResponseBuilder {

    private String id;
    private String automationId;
    private long revisionNumber;
    private GitHubAutomationRevisionChangeType changeType;
    private GitHubGetAutomationRevisionResponseCreator creator;
    private GitHubGetAutomationRevisionResponseEditor editor;
    private GitHubAutomationRevisionEditorType editorType;
    private Instant changedAt;
    private String restoredFromRevisionId;
    private GitHubGetAutomationRevisionResponseSnapshot snapshot;

    private GitHubGetAutomationRevisionResponseBuilder() {}

    public static GitHubGetAutomationRevisionResponseBuilder builder() {
        return new GitHubGetAutomationRevisionResponseBuilder();
    }

    public static GitHubGetAutomationRevisionResponseBuilder builder(final GitHubGetAutomationRevisionResponse from) {
        return new GitHubGetAutomationRevisionResponseBuilder()
                .id(from.id())
                .automationId(from.automationId())
                .revisionNumber(from.revisionNumber())
                .changeType(from.changeType())
                .creator(from.creator())
                .editor(from.editor())
                .editorType(from.editorType())
                .changedAt(from.changedAt())
                .restoredFromRevisionId(from.restoredFromRevisionId())
                .snapshot(from.snapshot());
    }

    public GitHubGetAutomationRevisionResponseBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubGetAutomationRevisionResponseBuilder automationId(final String automationId) {
        this.automationId = automationId;
        return this;
    }

    public GitHubGetAutomationRevisionResponseBuilder revisionNumber(final long revisionNumber) {
        this.revisionNumber = revisionNumber;
        return this;
    }

    public GitHubGetAutomationRevisionResponseBuilder changeType(final GitHubAutomationRevisionChangeType changeType) {
        this.changeType = changeType;
        return this;
    }

    public GitHubGetAutomationRevisionResponseBuilder creator(final GitHubGetAutomationRevisionResponseCreator creator) {
        this.creator = creator;
        return this;
    }

    public GitHubGetAutomationRevisionResponseBuilder editor(final GitHubGetAutomationRevisionResponseEditor editor) {
        this.editor = editor;
        return this;
    }

    public GitHubGetAutomationRevisionResponseBuilder editorType(final GitHubAutomationRevisionEditorType editorType) {
        this.editorType = editorType;
        return this;
    }

    public GitHubGetAutomationRevisionResponseBuilder changedAt(final Instant changedAt) {
        this.changedAt = changedAt;
        return this;
    }

    public GitHubGetAutomationRevisionResponseBuilder restoredFromRevisionId(final String restoredFromRevisionId) {
        this.restoredFromRevisionId = restoredFromRevisionId;
        return this;
    }

    public GitHubGetAutomationRevisionResponseBuilder snapshot(final GitHubGetAutomationRevisionResponseSnapshot snapshot) {
        this.snapshot = snapshot;
        return this;
    }

    public GitHubGetAutomationRevisionResponse build() {
        return new GitHubGetAutomationRevisionResponse(id, automationId, revisionNumber, changeType, creator, editor, editorType, changedAt, restoredFromRevisionId, snapshot);
    }
}
