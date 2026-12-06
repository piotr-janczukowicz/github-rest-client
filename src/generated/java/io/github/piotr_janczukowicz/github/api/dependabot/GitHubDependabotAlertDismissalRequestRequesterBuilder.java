package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDependabotAlertDismissalRequestRequesterBuilder {

    private Long id;
    private String login;

    private GitHubDependabotAlertDismissalRequestRequesterBuilder() {}

    public static GitHubDependabotAlertDismissalRequestRequesterBuilder builder() {
        return new GitHubDependabotAlertDismissalRequestRequesterBuilder();
    }

    public static GitHubDependabotAlertDismissalRequestRequesterBuilder builder(final GitHubDependabotAlertDismissalRequestRequester from) {
        return new GitHubDependabotAlertDismissalRequestRequesterBuilder()
                .id(from.id())
                .login(from.login());
    }

    public GitHubDependabotAlertDismissalRequestRequesterBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubDependabotAlertDismissalRequestRequesterBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubDependabotAlertDismissalRequestRequester build() {
        return new GitHubDependabotAlertDismissalRequestRequester(id, login);
    }
}
