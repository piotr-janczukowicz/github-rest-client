package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByIdResponseSessionErrorBuilder {

    private String message;

    private GitHubGetTaskByIdResponseSessionErrorBuilder() {}

    public static GitHubGetTaskByIdResponseSessionErrorBuilder builder() {
        return new GitHubGetTaskByIdResponseSessionErrorBuilder();
    }

    public static GitHubGetTaskByIdResponseSessionErrorBuilder builder(final GitHubGetTaskByIdResponseSessionError from) {
        return new GitHubGetTaskByIdResponseSessionErrorBuilder()
                .message(from.message());
    }

    public GitHubGetTaskByIdResponseSessionErrorBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubGetTaskByIdResponseSessionError build() {
        return new GitHubGetTaskByIdResponseSessionError(message);
    }
}
