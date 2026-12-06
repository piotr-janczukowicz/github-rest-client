package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueUpdateLabelSuggestionBuilder {

    private String name;
    private String rationale;
    private Boolean suggest;
    private GitHubIssueUpdateConfidence confidence;
    private Boolean ignored;
    private GitHubIssueUpdateIgnoredReason ignoredReason;

    private GitHubIssueUpdateLabelSuggestionBuilder() {}

    public static GitHubIssueUpdateLabelSuggestionBuilder builder() {
        return new GitHubIssueUpdateLabelSuggestionBuilder();
    }

    public static GitHubIssueUpdateLabelSuggestionBuilder builder(final GitHubIssueUpdateLabelSuggestion from) {
        return new GitHubIssueUpdateLabelSuggestionBuilder()
                .name(from.name())
                .rationale(from.rationale())
                .suggest(from.suggest())
                .confidence(from.confidence())
                .ignored(from.ignored())
                .ignoredReason(from.ignoredReason());
    }

    public GitHubIssueUpdateLabelSuggestionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubIssueUpdateLabelSuggestionBuilder rationale(final String rationale) {
        this.rationale = rationale;
        return this;
    }

    public GitHubIssueUpdateLabelSuggestionBuilder suggest(final Boolean suggest) {
        this.suggest = suggest;
        return this;
    }

    public GitHubIssueUpdateLabelSuggestionBuilder confidence(final GitHubIssueUpdateConfidence confidence) {
        this.confidence = confidence;
        return this;
    }

    public GitHubIssueUpdateLabelSuggestionBuilder ignored(final Boolean ignored) {
        this.ignored = ignored;
        return this;
    }

    public GitHubIssueUpdateLabelSuggestionBuilder ignoredReason(final GitHubIssueUpdateIgnoredReason ignoredReason) {
        this.ignoredReason = ignoredReason;
        return this;
    }

    public GitHubIssueUpdateLabelSuggestion build() {
        return new GitHubIssueUpdateLabelSuggestion(name, rationale, suggest, confidence, ignored, ignoredReason);
    }
}
