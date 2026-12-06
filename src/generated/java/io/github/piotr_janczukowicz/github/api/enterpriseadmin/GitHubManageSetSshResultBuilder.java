package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageSetSshResultBuilder {

    private String hostname;
    private String uuid;
    private String message;
    private String error;
    private Boolean modified;

    private GitHubManageSetSshResultBuilder() {}

    public static GitHubManageSetSshResultBuilder builder() {
        return new GitHubManageSetSshResultBuilder();
    }

    public static GitHubManageSetSshResultBuilder builder(final GitHubManageSetSshResult from) {
        return new GitHubManageSetSshResultBuilder()
                .hostname(from.hostname())
                .uuid(from.uuid())
                .message(from.message())
                .error(from.error())
                .modified(from.modified());
    }

    public GitHubManageSetSshResultBuilder hostname(final String hostname) {
        this.hostname = hostname;
        return this;
    }

    public GitHubManageSetSshResultBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitHubManageSetSshResultBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubManageSetSshResultBuilder error(final String error) {
        this.error = error;
        return this;
    }

    public GitHubManageSetSshResultBuilder modified(final Boolean modified) {
        this.modified = modified;
        return this;
    }

    public GitHubManageSetSshResult build() {
        return new GitHubManageSetSshResult(hostname, uuid, message, error, modified);
    }
}
