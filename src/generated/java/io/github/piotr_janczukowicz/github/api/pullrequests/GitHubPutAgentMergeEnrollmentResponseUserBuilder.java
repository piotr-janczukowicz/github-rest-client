package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPutAgentMergeEnrollmentResponseUserBuilder {

    private long id;

    private GitHubPutAgentMergeEnrollmentResponseUserBuilder() {}

    public static GitHubPutAgentMergeEnrollmentResponseUserBuilder builder() {
        return new GitHubPutAgentMergeEnrollmentResponseUserBuilder();
    }

    public static GitHubPutAgentMergeEnrollmentResponseUserBuilder builder(final GitHubPutAgentMergeEnrollmentResponseUser from) {
        return new GitHubPutAgentMergeEnrollmentResponseUserBuilder()
                .id(from.id());
    }

    public GitHubPutAgentMergeEnrollmentResponseUserBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPutAgentMergeEnrollmentResponseUser build() {
        return new GitHubPutAgentMergeEnrollmentResponseUser(id);
    }
}
