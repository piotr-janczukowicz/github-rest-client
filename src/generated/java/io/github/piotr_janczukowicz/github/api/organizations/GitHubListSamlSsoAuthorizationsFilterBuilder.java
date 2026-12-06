package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListSamlSsoAuthorizationsFilterBuilder {

    private String login;

    private GitHubListSamlSsoAuthorizationsFilterBuilder() {}

    public static GitHubListSamlSsoAuthorizationsFilterBuilder builder() {
        return new GitHubListSamlSsoAuthorizationsFilterBuilder();
    }

    public static GitHubListSamlSsoAuthorizationsFilterBuilder builder(final GitHubListSamlSsoAuthorizationsFilter from) {
        return new GitHubListSamlSsoAuthorizationsFilterBuilder()
                .login(from.login());
    }

    public GitHubListSamlSsoAuthorizationsFilterBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubListSamlSsoAuthorizationsFilter build() {
        return new GitHubListSamlSsoAuthorizationsFilter(login);
    }
}
