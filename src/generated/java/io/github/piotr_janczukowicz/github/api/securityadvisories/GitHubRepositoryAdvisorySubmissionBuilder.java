package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryAdvisorySubmissionBuilder {

    private boolean accepted;

    private GitHubRepositoryAdvisorySubmissionBuilder() {}

    public static GitHubRepositoryAdvisorySubmissionBuilder builder() {
        return new GitHubRepositoryAdvisorySubmissionBuilder();
    }

    public static GitHubRepositoryAdvisorySubmissionBuilder builder(final GitHubRepositoryAdvisorySubmission from) {
        return new GitHubRepositoryAdvisorySubmissionBuilder()
                .accepted(from.accepted());
    }

    public GitHubRepositoryAdvisorySubmissionBuilder accepted(final boolean accepted) {
        this.accepted = accepted;
        return this;
    }

    public GitHubRepositoryAdvisorySubmission build() {
        return new GitHubRepositoryAdvisorySubmission(accepted);
    }
}
