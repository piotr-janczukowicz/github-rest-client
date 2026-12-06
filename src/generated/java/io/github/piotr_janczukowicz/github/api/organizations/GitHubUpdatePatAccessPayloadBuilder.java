package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdatePatAccessPayloadBuilder {

    private GitHubOrganizationPatAccessUpdateAction action;

    private GitHubUpdatePatAccessPayloadBuilder() {}

    public static GitHubUpdatePatAccessPayloadBuilder builder() {
        return new GitHubUpdatePatAccessPayloadBuilder();
    }

    public static GitHubUpdatePatAccessPayloadBuilder builder(final GitHubUpdatePatAccessPayload from) {
        return new GitHubUpdatePatAccessPayloadBuilder()
                .action(from.action());
    }

    public GitHubUpdatePatAccessPayloadBuilder action(final GitHubOrganizationPatAccessUpdateAction action) {
        this.action = action;
        return this;
    }

    public GitHubUpdatePatAccessPayload build() {
        return new GitHubUpdatePatAccessPayload(action);
    }
}
