package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSyncLdapMappingForTeamBuilder {

    private String status;

    private GitHubSyncLdapMappingForTeamBuilder() {}

    public static GitHubSyncLdapMappingForTeamBuilder builder() {
        return new GitHubSyncLdapMappingForTeamBuilder();
    }

    public static GitHubSyncLdapMappingForTeamBuilder builder(final GitHubSyncLdapMappingForTeam from) {
        return new GitHubSyncLdapMappingForTeamBuilder()
                .status(from.status());
    }

    public GitHubSyncLdapMappingForTeamBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubSyncLdapMappingForTeam build() {
        return new GitHubSyncLdapMappingForTeam(status);
    }
}
