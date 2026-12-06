package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubIssueSuggestionBuilder {

    private long id;
    private long issueId;
    private GitHubIssueSuggestionAction action;
    private GitHubIssueSuggestionState state;
    private Long targetId;
    private GitHubIssueSuggestionTargetValue targetValue;
    private String rationale;
    private GitHubIssueSuggestionConfidence confidence;
    private Long actorId;
    private Long issueEventId;
    private Long resolvedBy;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubIssueSuggestionBuilder() {}

    public static GitHubIssueSuggestionBuilder builder() {
        return new GitHubIssueSuggestionBuilder();
    }

    public static GitHubIssueSuggestionBuilder builder(final GitHubIssueSuggestion from) {
        return new GitHubIssueSuggestionBuilder()
                .id(from.id())
                .issueId(from.issueId())
                .action(from.action())
                .state(from.state())
                .targetId(from.targetId())
                .targetValue(from.targetValue())
                .rationale(from.rationale())
                .confidence(from.confidence())
                .actorId(from.actorId())
                .issueEventId(from.issueEventId())
                .resolvedBy(from.resolvedBy())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubIssueSuggestionBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubIssueSuggestionBuilder issueId(final long issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubIssueSuggestionBuilder action(final GitHubIssueSuggestionAction action) {
        this.action = action;
        return this;
    }

    public GitHubIssueSuggestionBuilder state(final GitHubIssueSuggestionState state) {
        this.state = state;
        return this;
    }

    public GitHubIssueSuggestionBuilder targetId(final Long targetId) {
        this.targetId = targetId;
        return this;
    }

    public GitHubIssueSuggestionBuilder targetValue(final GitHubIssueSuggestionTargetValue targetValue) {
        this.targetValue = targetValue;
        return this;
    }

    public GitHubIssueSuggestionBuilder rationale(final String rationale) {
        this.rationale = rationale;
        return this;
    }

    public GitHubIssueSuggestionBuilder confidence(final GitHubIssueSuggestionConfidence confidence) {
        this.confidence = confidence;
        return this;
    }

    public GitHubIssueSuggestionBuilder actorId(final Long actorId) {
        this.actorId = actorId;
        return this;
    }

    public GitHubIssueSuggestionBuilder issueEventId(final Long issueEventId) {
        this.issueEventId = issueEventId;
        return this;
    }

    public GitHubIssueSuggestionBuilder resolvedBy(final Long resolvedBy) {
        this.resolvedBy = resolvedBy;
        return this;
    }

    public GitHubIssueSuggestionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubIssueSuggestionBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubIssueSuggestion build() {
        return new GitHubIssueSuggestion(id, issueId, action, state, targetId, targetValue, rationale, confidence, actorId, issueEventId, resolvedBy, createdAt, updatedAt);
    }
}
