package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDependabotUpdateJobErrorBuilder {

    private String type;
    private String message;

    private GitHubDependabotUpdateJobErrorBuilder() {}

    public static GitHubDependabotUpdateJobErrorBuilder builder() {
        return new GitHubDependabotUpdateJobErrorBuilder();
    }

    public static GitHubDependabotUpdateJobErrorBuilder builder(final GitHubDependabotUpdateJobError from) {
        return new GitHubDependabotUpdateJobErrorBuilder()
                .type(from.type())
                .message(from.message());
    }

    public GitHubDependabotUpdateJobErrorBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubDependabotUpdateJobErrorBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubDependabotUpdateJobError build() {
        return new GitHubDependabotUpdateJobError(type, message);
    }
}
