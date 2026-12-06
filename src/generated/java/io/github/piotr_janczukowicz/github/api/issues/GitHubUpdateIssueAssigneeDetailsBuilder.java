package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateIssueAssigneeDetailsBuilder {

    private String login;
    private String rationale;
    private Boolean suggest;
    private GitHubIssueUpdateConfidence confidence;

    private GitHubUpdateIssueAssigneeDetailsBuilder() {}

    public static GitHubUpdateIssueAssigneeDetailsBuilder builder() {
        return new GitHubUpdateIssueAssigneeDetailsBuilder();
    }

    public static GitHubUpdateIssueAssigneeDetailsBuilder builder(final GitHubUpdateIssueAssigneeDetails from) {
        return new GitHubUpdateIssueAssigneeDetailsBuilder()
                .login(from.login())
                .rationale(from.rationale())
                .suggest(from.suggest())
                .confidence(from.confidence());
    }

    public GitHubUpdateIssueAssigneeDetailsBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubUpdateIssueAssigneeDetailsBuilder rationale(final String rationale) {
        this.rationale = rationale;
        return this;
    }

    public GitHubUpdateIssueAssigneeDetailsBuilder suggest(final Boolean suggest) {
        this.suggest = suggest;
        return this;
    }

    public GitHubUpdateIssueAssigneeDetailsBuilder confidence(final GitHubIssueUpdateConfidence confidence) {
        this.confidence = confidence;
        return this;
    }

    public GitHubUpdateIssueAssigneeDetails build() {
        return new GitHubUpdateIssueAssigneeDetails(login, rationale, suggest, confidence);
    }
}
