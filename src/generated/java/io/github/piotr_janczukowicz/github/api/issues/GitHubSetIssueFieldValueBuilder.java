package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetIssueFieldValueBuilder {

    private long fieldId;
    private GitHubSetIssueFieldValueValue value;

    private GitHubSetIssueFieldValueBuilder() {}

    public static GitHubSetIssueFieldValueBuilder builder() {
        return new GitHubSetIssueFieldValueBuilder();
    }

    public static GitHubSetIssueFieldValueBuilder builder(final GitHubSetIssueFieldValue from) {
        return new GitHubSetIssueFieldValueBuilder()
                .fieldId(from.fieldId())
                .value(from.value());
    }

    public GitHubSetIssueFieldValueBuilder fieldId(final long fieldId) {
        this.fieldId = fieldId;
        return this;
    }

    public GitHubSetIssueFieldValueBuilder value(final GitHubSetIssueFieldValueValue value) {
        this.value = value;
        return this;
    }

    public GitHubSetIssueFieldValue build() {
        return new GitHubSetIssueFieldValue(fieldId, value);
    }
}
