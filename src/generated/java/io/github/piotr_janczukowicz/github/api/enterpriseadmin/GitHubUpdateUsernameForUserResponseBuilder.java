package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateUsernameForUserResponseBuilder {

    private String message;
    private String url;

    private GitHubUpdateUsernameForUserResponseBuilder() {}

    public static GitHubUpdateUsernameForUserResponseBuilder builder() {
        return new GitHubUpdateUsernameForUserResponseBuilder();
    }

    public static GitHubUpdateUsernameForUserResponseBuilder builder(final GitHubUpdateUsernameForUserResponse from) {
        return new GitHubUpdateUsernameForUserResponseBuilder()
                .message(from.message())
                .url(from.url());
    }

    public GitHubUpdateUsernameForUserResponseBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubUpdateUsernameForUserResponseBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubUpdateUsernameForUserResponse build() {
        return new GitHubUpdateUsernameForUserResponse(message, url);
    }
}
