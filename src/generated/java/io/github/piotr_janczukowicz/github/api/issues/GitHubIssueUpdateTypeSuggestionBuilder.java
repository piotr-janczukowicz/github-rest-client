package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueUpdateTypeSuggestionBuilder {

    private String value;
    private String rationale;
    private Boolean suggest;
    private GitHubIssueUpdateConfidence confidence;
    private Boolean ignored;
    private GitHubIssueUpdateIgnoredReason ignoredReason;

    private GitHubIssueUpdateTypeSuggestionBuilder() {}

    public static GitHubIssueUpdateTypeSuggestionBuilder builder() {
        return new GitHubIssueUpdateTypeSuggestionBuilder();
    }

    public static GitHubIssueUpdateTypeSuggestionBuilder builder(final GitHubIssueUpdateTypeSuggestion from) {
        return new GitHubIssueUpdateTypeSuggestionBuilder()
                .value(from.value())
                .rationale(from.rationale())
                .suggest(from.suggest())
                .confidence(from.confidence())
                .ignored(from.ignored())
                .ignoredReason(from.ignoredReason());
    }

    public GitHubIssueUpdateTypeSuggestionBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubIssueUpdateTypeSuggestionBuilder rationale(final String rationale) {
        this.rationale = rationale;
        return this;
    }

    public GitHubIssueUpdateTypeSuggestionBuilder suggest(final Boolean suggest) {
        this.suggest = suggest;
        return this;
    }

    public GitHubIssueUpdateTypeSuggestionBuilder confidence(final GitHubIssueUpdateConfidence confidence) {
        this.confidence = confidence;
        return this;
    }

    public GitHubIssueUpdateTypeSuggestionBuilder ignored(final Boolean ignored) {
        this.ignored = ignored;
        return this;
    }

    public GitHubIssueUpdateTypeSuggestionBuilder ignoredReason(final GitHubIssueUpdateIgnoredReason ignoredReason) {
        this.ignoredReason = ignoredReason;
        return this;
    }

    public GitHubIssueUpdateTypeSuggestion build() {
        return new GitHubIssueUpdateTypeSuggestion(value, rationale, suggest, confidence, ignored, ignoredReason);
    }
}
