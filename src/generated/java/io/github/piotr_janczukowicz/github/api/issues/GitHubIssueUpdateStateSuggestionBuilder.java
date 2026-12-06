package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueUpdateStateSuggestionBuilder {

    private String value;
    private String stateReason;
    private Long duplicateIssueId;
    private String rationale;
    private Boolean suggest;
    private GitHubIssueUpdateConfidence confidence;
    private Boolean ignored;
    private GitHubIssueUpdateIgnoredReason ignoredReason;

    private GitHubIssueUpdateStateSuggestionBuilder() {}

    public static GitHubIssueUpdateStateSuggestionBuilder builder() {
        return new GitHubIssueUpdateStateSuggestionBuilder();
    }

    public static GitHubIssueUpdateStateSuggestionBuilder builder(final GitHubIssueUpdateStateSuggestion from) {
        return new GitHubIssueUpdateStateSuggestionBuilder()
                .value(from.value())
                .stateReason(from.stateReason())
                .duplicateIssueId(from.duplicateIssueId())
                .rationale(from.rationale())
                .suggest(from.suggest())
                .confidence(from.confidence())
                .ignored(from.ignored())
                .ignoredReason(from.ignoredReason());
    }

    public GitHubIssueUpdateStateSuggestionBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubIssueUpdateStateSuggestionBuilder stateReason(final String stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public GitHubIssueUpdateStateSuggestionBuilder duplicateIssueId(final Long duplicateIssueId) {
        this.duplicateIssueId = duplicateIssueId;
        return this;
    }

    public GitHubIssueUpdateStateSuggestionBuilder rationale(final String rationale) {
        this.rationale = rationale;
        return this;
    }

    public GitHubIssueUpdateStateSuggestionBuilder suggest(final Boolean suggest) {
        this.suggest = suggest;
        return this;
    }

    public GitHubIssueUpdateStateSuggestionBuilder confidence(final GitHubIssueUpdateConfidence confidence) {
        this.confidence = confidence;
        return this;
    }

    public GitHubIssueUpdateStateSuggestionBuilder ignored(final Boolean ignored) {
        this.ignored = ignored;
        return this;
    }

    public GitHubIssueUpdateStateSuggestionBuilder ignoredReason(final GitHubIssueUpdateIgnoredReason ignoredReason) {
        this.ignoredReason = ignoredReason;
        return this;
    }

    public GitHubIssueUpdateStateSuggestion build() {
        return new GitHubIssueUpdateStateSuggestion(value, stateReason, duplicateIssueId, rationale, suggest, confidence, ignored, ignoredReason);
    }
}
