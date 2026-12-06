package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddLabelsLabelDetailsBuilder {

    private String name;
    private String rationale;
    private Boolean suggest;
    private GitHubIssueUpdateConfidence confidence;

    private GitHubAddLabelsLabelDetailsBuilder() {}

    public static GitHubAddLabelsLabelDetailsBuilder builder() {
        return new GitHubAddLabelsLabelDetailsBuilder();
    }

    public static GitHubAddLabelsLabelDetailsBuilder builder(final GitHubAddLabelsLabelDetails from) {
        return new GitHubAddLabelsLabelDetailsBuilder()
                .name(from.name())
                .rationale(from.rationale())
                .suggest(from.suggest())
                .confidence(from.confidence());
    }

    public GitHubAddLabelsLabelDetailsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubAddLabelsLabelDetailsBuilder rationale(final String rationale) {
        this.rationale = rationale;
        return this;
    }

    public GitHubAddLabelsLabelDetailsBuilder suggest(final Boolean suggest) {
        this.suggest = suggest;
        return this;
    }

    public GitHubAddLabelsLabelDetailsBuilder confidence(final GitHubIssueUpdateConfidence confidence) {
        this.confidence = confidence;
        return this;
    }

    public GitHubAddLabelsLabelDetails build() {
        return new GitHubAddLabelsLabelDetails(name, rationale, suggest, confidence);
    }
}
