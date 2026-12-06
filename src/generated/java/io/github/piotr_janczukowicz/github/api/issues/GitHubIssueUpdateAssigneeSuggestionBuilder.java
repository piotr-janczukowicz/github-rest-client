package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueUpdateAssigneeSuggestionBuilder {

    private String login;
    private String rationale;
    private Boolean suggest;
    private GitHubIssueUpdateConfidence confidence;
    private Boolean ignored;
    private GitHubIssueUpdateIgnoredReason ignoredReason;

    private GitHubIssueUpdateAssigneeSuggestionBuilder() {}

    public static GitHubIssueUpdateAssigneeSuggestionBuilder builder() {
        return new GitHubIssueUpdateAssigneeSuggestionBuilder();
    }

    public static GitHubIssueUpdateAssigneeSuggestionBuilder builder(final GitHubIssueUpdateAssigneeSuggestion from) {
        return new GitHubIssueUpdateAssigneeSuggestionBuilder()
                .login(from.login())
                .rationale(from.rationale())
                .suggest(from.suggest())
                .confidence(from.confidence())
                .ignored(from.ignored())
                .ignoredReason(from.ignoredReason());
    }

    public GitHubIssueUpdateAssigneeSuggestionBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubIssueUpdateAssigneeSuggestionBuilder rationale(final String rationale) {
        this.rationale = rationale;
        return this;
    }

    public GitHubIssueUpdateAssigneeSuggestionBuilder suggest(final Boolean suggest) {
        this.suggest = suggest;
        return this;
    }

    public GitHubIssueUpdateAssigneeSuggestionBuilder confidence(final GitHubIssueUpdateConfidence confidence) {
        this.confidence = confidence;
        return this;
    }

    public GitHubIssueUpdateAssigneeSuggestionBuilder ignored(final Boolean ignored) {
        this.ignored = ignored;
        return this;
    }

    public GitHubIssueUpdateAssigneeSuggestionBuilder ignoredReason(final GitHubIssueUpdateIgnoredReason ignoredReason) {
        this.ignoredReason = ignoredReason;
        return this;
    }

    public GitHubIssueUpdateAssigneeSuggestion build() {
        return new GitHubIssueUpdateAssigneeSuggestion(login, rationale, suggest, confidence, ignored, ignoredReason);
    }
}
