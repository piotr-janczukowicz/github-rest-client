package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddAssigneesAssigneeDetailsBuilder {

    private String login;
    private String rationale;
    private Boolean suggest;
    private GitHubIssueUpdateConfidence confidence;

    private GitHubAddAssigneesAssigneeDetailsBuilder() {}

    public static GitHubAddAssigneesAssigneeDetailsBuilder builder() {
        return new GitHubAddAssigneesAssigneeDetailsBuilder();
    }

    public static GitHubAddAssigneesAssigneeDetailsBuilder builder(final GitHubAddAssigneesAssigneeDetails from) {
        return new GitHubAddAssigneesAssigneeDetailsBuilder()
                .login(from.login())
                .rationale(from.rationale())
                .suggest(from.suggest())
                .confidence(from.confidence());
    }

    public GitHubAddAssigneesAssigneeDetailsBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubAddAssigneesAssigneeDetailsBuilder rationale(final String rationale) {
        this.rationale = rationale;
        return this;
    }

    public GitHubAddAssigneesAssigneeDetailsBuilder suggest(final Boolean suggest) {
        this.suggest = suggest;
        return this;
    }

    public GitHubAddAssigneesAssigneeDetailsBuilder confidence(final GitHubIssueUpdateConfidence confidence) {
        this.confidence = confidence;
        return this;
    }

    public GitHubAddAssigneesAssigneeDetails build() {
        return new GitHubAddAssigneesAssigneeDetails(login, rationale, suggest, confidence);
    }
}
