package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetAgentMergeEnrollmentResponseUserBuilder {

    private long id;

    private GitHubGetAgentMergeEnrollmentResponseUserBuilder() {}

    public static GitHubGetAgentMergeEnrollmentResponseUserBuilder builder() {
        return new GitHubGetAgentMergeEnrollmentResponseUserBuilder();
    }

    public static GitHubGetAgentMergeEnrollmentResponseUserBuilder builder(final GitHubGetAgentMergeEnrollmentResponseUser from) {
        return new GitHubGetAgentMergeEnrollmentResponseUserBuilder()
                .id(from.id());
    }

    public GitHubGetAgentMergeEnrollmentResponseUserBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubGetAgentMergeEnrollmentResponseUser build() {
        return new GitHubGetAgentMergeEnrollmentResponseUser(id);
    }
}
