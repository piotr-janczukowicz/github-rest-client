package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayloadBuilder {

    private List<GitHubCreateOrUpdateIdpGroupConnectionsInOrgGroup> groups;

    private GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayloadBuilder() {}

    public static GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayloadBuilder builder() {
        return new GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayloadBuilder();
    }

    public static GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayloadBuilder builder(final GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayload from) {
        return new GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayloadBuilder()
                .groups(from.groups());
    }

    public GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayloadBuilder groups(final List<GitHubCreateOrUpdateIdpGroupConnectionsInOrgGroup> groups) {
        this.groups = groups;
        return this;
    }

    public GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayload build() {
        return new GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayload(groups);
    }
}
