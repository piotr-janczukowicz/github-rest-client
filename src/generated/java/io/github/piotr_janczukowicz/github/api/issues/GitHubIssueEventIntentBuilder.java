package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueEventIntentBuilder {

    private String rationale;
    private GitHubIssueSuggestionConfidence confidence;

    private GitHubIssueEventIntentBuilder() {}

    public static GitHubIssueEventIntentBuilder builder() {
        return new GitHubIssueEventIntentBuilder();
    }

    public static GitHubIssueEventIntentBuilder builder(final GitHubIssueEventIntent from) {
        return new GitHubIssueEventIntentBuilder()
                .rationale(from.rationale())
                .confidence(from.confidence());
    }

    public GitHubIssueEventIntentBuilder rationale(final String rationale) {
        this.rationale = rationale;
        return this;
    }

    public GitHubIssueEventIntentBuilder confidence(final GitHubIssueSuggestionConfidence confidence) {
        this.confidence = confidence;
        return this;
    }

    public GitHubIssueEventIntent build() {
        return new GitHubIssueEventIntent(rationale, confidence);
    }
}
