package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubListAutomationRevisionsRevisionBuilder {

    private String id;
    private String automationId;
    private long revisionNumber;
    private GitHubAutomationRevisionChangeType changeType;
    private GitHubListAutomationRevisionsRevisionCreator creator;
    private GitHubListAutomationRevisionsRevisionEditor editor;
    private GitHubAutomationRevisionEditorType editorType;
    private Instant changedAt;
    private String restoredFromRevisionId;
    private GitHubListAutomationRevisionsRevisionSnapshot snapshot;

    private GitHubListAutomationRevisionsRevisionBuilder() {}

    public static GitHubListAutomationRevisionsRevisionBuilder builder() {
        return new GitHubListAutomationRevisionsRevisionBuilder();
    }

    public static GitHubListAutomationRevisionsRevisionBuilder builder(final GitHubListAutomationRevisionsRevision from) {
        return new GitHubListAutomationRevisionsRevisionBuilder()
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

    public GitHubListAutomationRevisionsRevisionBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionBuilder automationId(final String automationId) {
        this.automationId = automationId;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionBuilder revisionNumber(final long revisionNumber) {
        this.revisionNumber = revisionNumber;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionBuilder changeType(final GitHubAutomationRevisionChangeType changeType) {
        this.changeType = changeType;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionBuilder creator(final GitHubListAutomationRevisionsRevisionCreator creator) {
        this.creator = creator;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionBuilder editor(final GitHubListAutomationRevisionsRevisionEditor editor) {
        this.editor = editor;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionBuilder editorType(final GitHubAutomationRevisionEditorType editorType) {
        this.editorType = editorType;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionBuilder changedAt(final Instant changedAt) {
        this.changedAt = changedAt;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionBuilder restoredFromRevisionId(final String restoredFromRevisionId) {
        this.restoredFromRevisionId = restoredFromRevisionId;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionBuilder snapshot(final GitHubListAutomationRevisionsRevisionSnapshot snapshot) {
        this.snapshot = snapshot;
        return this;
    }

    public GitHubListAutomationRevisionsRevision build() {
        return new GitHubListAutomationRevisionsRevision(id, automationId, revisionNumber, changeType, creator, editor, editorType, changedAt, restoredFromRevisionId, snapshot);
    }
}
