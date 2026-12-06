package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateImpersonationOAuthTokenPayloadBuilder {

    private List<String> scopes;

    private GitHubCreateImpersonationOAuthTokenPayloadBuilder() {}

    public static GitHubCreateImpersonationOAuthTokenPayloadBuilder builder() {
        return new GitHubCreateImpersonationOAuthTokenPayloadBuilder();
    }

    public static GitHubCreateImpersonationOAuthTokenPayloadBuilder builder(final GitHubCreateImpersonationOAuthTokenPayload from) {
        return new GitHubCreateImpersonationOAuthTokenPayloadBuilder()
                .scopes(from.scopes());
    }

    public GitHubCreateImpersonationOAuthTokenPayloadBuilder scopes(final List<String> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitHubCreateImpersonationOAuthTokenPayload build() {
        return new GitHubCreateImpersonationOAuthTokenPayload(scopes);
    }
}
