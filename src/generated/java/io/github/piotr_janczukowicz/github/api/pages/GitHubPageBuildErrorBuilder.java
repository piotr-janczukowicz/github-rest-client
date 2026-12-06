package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPageBuildErrorBuilder {

    private String message;

    private GitHubPageBuildErrorBuilder() {}

    public static GitHubPageBuildErrorBuilder builder() {
        return new GitHubPageBuildErrorBuilder();
    }

    public static GitHubPageBuildErrorBuilder builder(final GitHubPageBuildError from) {
        return new GitHubPageBuildErrorBuilder()
                .message(from.message());
    }

    public GitHubPageBuildErrorBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubPageBuildError build() {
        return new GitHubPageBuildError(message);
    }
}
