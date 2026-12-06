package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddProjectFieldIssueFieldBuilder {

    private long issueFieldId;

    private GitHubAddProjectFieldIssueFieldBuilder() {}

    public static GitHubAddProjectFieldIssueFieldBuilder builder() {
        return new GitHubAddProjectFieldIssueFieldBuilder();
    }

    public static GitHubAddProjectFieldIssueFieldBuilder builder(final GitHubAddProjectFieldIssueField from) {
        return new GitHubAddProjectFieldIssueFieldBuilder()
                .issueFieldId(from.issueFieldId());
    }

    public GitHubAddProjectFieldIssueFieldBuilder issueFieldId(final long issueFieldId) {
        this.issueFieldId = issueFieldId;
        return this;
    }

    public GitHubAddProjectFieldIssueField build() {
        return new GitHubAddProjectFieldIssueField(issueFieldId);
    }
}
