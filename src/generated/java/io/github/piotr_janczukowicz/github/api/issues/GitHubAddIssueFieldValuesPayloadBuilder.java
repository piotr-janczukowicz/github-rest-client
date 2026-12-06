package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddIssueFieldValuesPayloadBuilder {

    private List<GitHubCreateIssueFieldValue> issueFieldValues;

    private GitHubAddIssueFieldValuesPayloadBuilder() {}

    public static GitHubAddIssueFieldValuesPayloadBuilder builder() {
        return new GitHubAddIssueFieldValuesPayloadBuilder();
    }

    public static GitHubAddIssueFieldValuesPayloadBuilder builder(final GitHubAddIssueFieldValuesPayload from) {
        return new GitHubAddIssueFieldValuesPayloadBuilder()
                .issueFieldValues(from.issueFieldValues());
    }

    public GitHubAddIssueFieldValuesPayloadBuilder issueFieldValues(final List<GitHubCreateIssueFieldValue> issueFieldValues) {
        this.issueFieldValues = issueFieldValues;
        return this;
    }

    public GitHubAddIssueFieldValuesPayload build() {
        return new GitHubAddIssueFieldValuesPayload(issueFieldValues);
    }
}
