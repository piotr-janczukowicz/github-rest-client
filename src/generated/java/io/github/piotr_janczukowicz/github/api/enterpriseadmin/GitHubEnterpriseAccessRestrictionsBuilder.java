package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseAccessRestrictionsBuilder {

    private String message;
    private String headerName;
    private String headerValue;

    private GitHubEnterpriseAccessRestrictionsBuilder() {}

    public static GitHubEnterpriseAccessRestrictionsBuilder builder() {
        return new GitHubEnterpriseAccessRestrictionsBuilder();
    }

    public static GitHubEnterpriseAccessRestrictionsBuilder builder(final GitHubEnterpriseAccessRestrictions from) {
        return new GitHubEnterpriseAccessRestrictionsBuilder()
                .message(from.message())
                .headerName(from.headerName())
                .headerValue(from.headerValue());
    }

    public GitHubEnterpriseAccessRestrictionsBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubEnterpriseAccessRestrictionsBuilder headerName(final String headerName) {
        this.headerName = headerName;
        return this;
    }

    public GitHubEnterpriseAccessRestrictionsBuilder headerValue(final String headerValue) {
        this.headerValue = headerValue;
        return this;
    }

    public GitHubEnterpriseAccessRestrictions build() {
        return new GitHubEnterpriseAccessRestrictions(message, headerName, headerValue);
    }
}
