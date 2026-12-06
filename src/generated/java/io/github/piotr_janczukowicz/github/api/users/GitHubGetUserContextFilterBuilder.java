package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetUserContextFilterBuilder {

    private GitHubUserContextSubjectType subjectType;
    private String subjectId;

    private GitHubGetUserContextFilterBuilder() {}

    public static GitHubGetUserContextFilterBuilder builder() {
        return new GitHubGetUserContextFilterBuilder();
    }

    public static GitHubGetUserContextFilterBuilder builder(final GitHubGetUserContextFilter from) {
        return new GitHubGetUserContextFilterBuilder()
                .subjectType(from.subjectType())
                .subjectId(from.subjectId());
    }

    public GitHubGetUserContextFilterBuilder subjectType(final GitHubUserContextSubjectType subjectType) {
        this.subjectType = subjectType;
        return this;
    }

    public GitHubGetUserContextFilterBuilder subjectId(final String subjectId) {
        this.subjectId = subjectId;
        return this;
    }

    public GitHubGetUserContextFilter build() {
        return new GitHubGetUserContextFilter(subjectType, subjectId);
    }
}
