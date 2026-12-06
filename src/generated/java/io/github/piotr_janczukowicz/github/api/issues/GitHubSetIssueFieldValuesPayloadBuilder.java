package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetIssueFieldValuesPayloadBuilder {

    private List<GitHubSetIssueFieldValue> issueFieldValues;

    private GitHubSetIssueFieldValuesPayloadBuilder() {}

    public static GitHubSetIssueFieldValuesPayloadBuilder builder() {
        return new GitHubSetIssueFieldValuesPayloadBuilder();
    }

    public static GitHubSetIssueFieldValuesPayloadBuilder builder(final GitHubSetIssueFieldValuesPayload from) {
        return new GitHubSetIssueFieldValuesPayloadBuilder()
                .issueFieldValues(from.issueFieldValues());
    }

    public GitHubSetIssueFieldValuesPayloadBuilder issueFieldValues(final List<GitHubSetIssueFieldValue> issueFieldValues) {
        this.issueFieldValues = issueFieldValues;
        return this;
    }

    public GitHubSetIssueFieldValuesPayload build() {
        return new GitHubSetIssueFieldValuesPayload(issueFieldValues);
    }
}
