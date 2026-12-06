package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubHookResponseBuilder {

    private Integer code;
    private String status;
    private String message;

    private GitHubHookResponseBuilder() {}

    public static GitHubHookResponseBuilder builder() {
        return new GitHubHookResponseBuilder();
    }

    public static GitHubHookResponseBuilder builder(final GitHubHookResponse from) {
        return new GitHubHookResponseBuilder()
                .code(from.code())
                .status(from.status())
                .message(from.message());
    }

    public GitHubHookResponseBuilder code(final Integer code) {
        this.code = code;
        return this;
    }

    public GitHubHookResponseBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubHookResponseBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubHookResponse build() {
        return new GitHubHookResponse(code, status, message);
    }
}
