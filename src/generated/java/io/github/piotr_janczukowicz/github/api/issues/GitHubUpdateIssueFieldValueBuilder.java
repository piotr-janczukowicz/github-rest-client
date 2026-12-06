package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateIssueFieldValueBuilder {

    private long fieldId;
    private GitHubIssueFieldValue value;
    private String rationale;
    private Boolean suggest;
    private GitHubIssueUpdateConfidence confidence;

    private GitHubUpdateIssueFieldValueBuilder() {}

    public static GitHubUpdateIssueFieldValueBuilder builder() {
        return new GitHubUpdateIssueFieldValueBuilder();
    }

    public static GitHubUpdateIssueFieldValueBuilder builder(final GitHubUpdateIssueFieldValue from) {
        return new GitHubUpdateIssueFieldValueBuilder()
                .fieldId(from.fieldId())
                .value(from.value())
                .rationale(from.rationale())
                .suggest(from.suggest())
                .confidence(from.confidence());
    }

    public GitHubUpdateIssueFieldValueBuilder fieldId(final long fieldId) {
        this.fieldId = fieldId;
        return this;
    }

    public GitHubUpdateIssueFieldValueBuilder value(final GitHubIssueFieldValue value) {
        this.value = value;
        return this;
    }

    public GitHubUpdateIssueFieldValueBuilder rationale(final String rationale) {
        this.rationale = rationale;
        return this;
    }

    public GitHubUpdateIssueFieldValueBuilder suggest(final Boolean suggest) {
        this.suggest = suggest;
        return this;
    }

    public GitHubUpdateIssueFieldValueBuilder confidence(final GitHubIssueUpdateConfidence confidence) {
        this.confidence = confidence;
        return this;
    }

    public GitHubUpdateIssueFieldValue build() {
        return new GitHubUpdateIssueFieldValue(fieldId, value, rationale, suggest, confidence);
    }
}
