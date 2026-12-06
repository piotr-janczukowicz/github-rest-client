package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByRepoAndIdResponseSessionErrorBuilder {

    private String message;

    private GitHubGetTaskByRepoAndIdResponseSessionErrorBuilder() {}

    public static GitHubGetTaskByRepoAndIdResponseSessionErrorBuilder builder() {
        return new GitHubGetTaskByRepoAndIdResponseSessionErrorBuilder();
    }

    public static GitHubGetTaskByRepoAndIdResponseSessionErrorBuilder builder(final GitHubGetTaskByRepoAndIdResponseSessionError from) {
        return new GitHubGetTaskByRepoAndIdResponseSessionErrorBuilder()
                .message(from.message());
    }

    public GitHubGetTaskByRepoAndIdResponseSessionErrorBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseSessionError build() {
        return new GitHubGetTaskByRepoAndIdResponseSessionError(message);
    }
}
