package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRevokeCredentialTypeForEnterpriseResponseBuilder {

    private String message;
    private String warning;

    private GitHubRevokeCredentialTypeForEnterpriseResponseBuilder() {}

    public static GitHubRevokeCredentialTypeForEnterpriseResponseBuilder builder() {
        return new GitHubRevokeCredentialTypeForEnterpriseResponseBuilder();
    }

    public static GitHubRevokeCredentialTypeForEnterpriseResponseBuilder builder(final GitHubRevokeCredentialTypeForEnterpriseResponse from) {
        return new GitHubRevokeCredentialTypeForEnterpriseResponseBuilder()
                .message(from.message())
                .warning(from.warning());
    }

    public GitHubRevokeCredentialTypeForEnterpriseResponseBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubRevokeCredentialTypeForEnterpriseResponseBuilder warning(final String warning) {
        this.warning = warning;
        return this;
    }

    public GitHubRevokeCredentialTypeForEnterpriseResponse build() {
        return new GitHubRevokeCredentialTypeForEnterpriseResponse(message, warning);
    }
}
