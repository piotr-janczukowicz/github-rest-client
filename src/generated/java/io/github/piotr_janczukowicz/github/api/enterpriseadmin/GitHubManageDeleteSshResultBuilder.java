package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageDeleteSshResultBuilder {

    private String hostname;
    private String uuid;
    private String message;
    private String error;

    private GitHubManageDeleteSshResultBuilder() {}

    public static GitHubManageDeleteSshResultBuilder builder() {
        return new GitHubManageDeleteSshResultBuilder();
    }

    public static GitHubManageDeleteSshResultBuilder builder(final GitHubManageDeleteSshResult from) {
        return new GitHubManageDeleteSshResultBuilder()
                .hostname(from.hostname())
                .uuid(from.uuid())
                .message(from.message())
                .error(from.error());
    }

    public GitHubManageDeleteSshResultBuilder hostname(final String hostname) {
        this.hostname = hostname;
        return this;
    }

    public GitHubManageDeleteSshResultBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitHubManageDeleteSshResultBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubManageDeleteSshResultBuilder error(final String error) {
        this.error = error;
        return this;
    }

    public GitHubManageDeleteSshResult build() {
        return new GitHubManageDeleteSshResult(hostname, uuid, message, error);
    }
}
