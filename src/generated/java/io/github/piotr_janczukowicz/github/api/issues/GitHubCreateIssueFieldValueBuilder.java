package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateIssueFieldValueBuilder {

    private long fieldId;
    private GitHubIssueFieldValue value;

    private GitHubCreateIssueFieldValueBuilder() {}

    public static GitHubCreateIssueFieldValueBuilder builder() {
        return new GitHubCreateIssueFieldValueBuilder();
    }

    public static GitHubCreateIssueFieldValueBuilder builder(final GitHubCreateIssueFieldValue from) {
        return new GitHubCreateIssueFieldValueBuilder()
                .fieldId(from.fieldId())
                .value(from.value());
    }

    public GitHubCreateIssueFieldValueBuilder fieldId(final long fieldId) {
        this.fieldId = fieldId;
        return this;
    }

    public GitHubCreateIssueFieldValueBuilder value(final GitHubIssueFieldValue value) {
        this.value = value;
        return this;
    }

    public GitHubCreateIssueFieldValue build() {
        return new GitHubCreateIssueFieldValue(fieldId, value);
    }
}
