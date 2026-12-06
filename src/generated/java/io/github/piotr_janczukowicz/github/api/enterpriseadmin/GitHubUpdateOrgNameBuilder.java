package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateOrgNameBuilder {

    private String message;
    private String url;

    private GitHubUpdateOrgNameBuilder() {}

    public static GitHubUpdateOrgNameBuilder builder() {
        return new GitHubUpdateOrgNameBuilder();
    }

    public static GitHubUpdateOrgNameBuilder builder(final GitHubUpdateOrgName from) {
        return new GitHubUpdateOrgNameBuilder()
                .message(from.message())
                .url(from.url());
    }

    public GitHubUpdateOrgNameBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubUpdateOrgNameBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubUpdateOrgName build() {
        return new GitHubUpdateOrgName(message, url);
    }
}
