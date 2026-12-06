package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageSettingsGithubOauthBuilder {

    private String clientId;
    private String clientSecret;
    private String organizationName;
    private String organizationTeam;

    private GitHubManageSettingsGithubOauthBuilder() {}

    public static GitHubManageSettingsGithubOauthBuilder builder() {
        return new GitHubManageSettingsGithubOauthBuilder();
    }

    public static GitHubManageSettingsGithubOauthBuilder builder(final GitHubManageSettingsGithubOauth from) {
        return new GitHubManageSettingsGithubOauthBuilder()
                .clientId(from.clientId())
                .clientSecret(from.clientSecret())
                .organizationName(from.organizationName())
                .organizationTeam(from.organizationTeam());
    }

    public GitHubManageSettingsGithubOauthBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubManageSettingsGithubOauthBuilder clientSecret(final String clientSecret) {
        this.clientSecret = clientSecret;
        return this;
    }

    public GitHubManageSettingsGithubOauthBuilder organizationName(final String organizationName) {
        this.organizationName = organizationName;
        return this;
    }

    public GitHubManageSettingsGithubOauthBuilder organizationTeam(final String organizationTeam) {
        this.organizationTeam = organizationTeam;
        return this;
    }

    public GitHubManageSettingsGithubOauth build() {
        return new GitHubManageSettingsGithubOauth(clientId, clientSecret, organizationName, organizationTeam);
    }
}
