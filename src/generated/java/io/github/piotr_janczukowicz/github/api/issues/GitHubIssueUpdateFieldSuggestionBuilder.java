package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueUpdateFieldSuggestionBuilder {

    private Long fieldId;
    private GitHubIssueUpdateFieldSuggestionValue value;
    private String rationale;
    private Boolean suggest;
    private GitHubIssueUpdateConfidence confidence;
    private Boolean ignored;
    private GitHubIssueUpdateIgnoredReason ignoredReason;

    private GitHubIssueUpdateFieldSuggestionBuilder() {}

    public static GitHubIssueUpdateFieldSuggestionBuilder builder() {
        return new GitHubIssueUpdateFieldSuggestionBuilder();
    }

    public static GitHubIssueUpdateFieldSuggestionBuilder builder(final GitHubIssueUpdateFieldSuggestion from) {
        return new GitHubIssueUpdateFieldSuggestionBuilder()
                .fieldId(from.fieldId())
                .value(from.value())
                .rationale(from.rationale())
                .suggest(from.suggest())
                .confidence(from.confidence())
                .ignored(from.ignored())
                .ignoredReason(from.ignoredReason());
    }

    public GitHubIssueUpdateFieldSuggestionBuilder fieldId(final Long fieldId) {
        this.fieldId = fieldId;
        return this;
    }

    public GitHubIssueUpdateFieldSuggestionBuilder value(final GitHubIssueUpdateFieldSuggestionValue value) {
        this.value = value;
        return this;
    }

    public GitHubIssueUpdateFieldSuggestionBuilder rationale(final String rationale) {
        this.rationale = rationale;
        return this;
    }

    public GitHubIssueUpdateFieldSuggestionBuilder suggest(final Boolean suggest) {
        this.suggest = suggest;
        return this;
    }

    public GitHubIssueUpdateFieldSuggestionBuilder confidence(final GitHubIssueUpdateConfidence confidence) {
        this.confidence = confidence;
        return this;
    }

    public GitHubIssueUpdateFieldSuggestionBuilder ignored(final Boolean ignored) {
        this.ignored = ignored;
        return this;
    }

    public GitHubIssueUpdateFieldSuggestionBuilder ignoredReason(final GitHubIssueUpdateIgnoredReason ignoredReason) {
        this.ignoredReason = ignoredReason;
        return this;
    }

    public GitHubIssueUpdateFieldSuggestion build() {
        return new GitHubIssueUpdateFieldSuggestion(fieldId, value, rationale, suggest, confidence, ignored, ignoredReason);
    }
}
