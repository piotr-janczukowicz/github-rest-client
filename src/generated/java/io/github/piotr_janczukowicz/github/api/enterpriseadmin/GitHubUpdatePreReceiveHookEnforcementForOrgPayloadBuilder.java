package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdatePreReceiveHookEnforcementForOrgPayloadBuilder {

    private String enforcement;
    private Boolean allowDownstreamConfiguration;

    private GitHubUpdatePreReceiveHookEnforcementForOrgPayloadBuilder() {}

    public static GitHubUpdatePreReceiveHookEnforcementForOrgPayloadBuilder builder() {
        return new GitHubUpdatePreReceiveHookEnforcementForOrgPayloadBuilder();
    }

    public static GitHubUpdatePreReceiveHookEnforcementForOrgPayloadBuilder builder(final GitHubUpdatePreReceiveHookEnforcementForOrgPayload from) {
        return new GitHubUpdatePreReceiveHookEnforcementForOrgPayloadBuilder()
                .enforcement(from.enforcement())
                .allowDownstreamConfiguration(from.allowDownstreamConfiguration());
    }

    public GitHubUpdatePreReceiveHookEnforcementForOrgPayloadBuilder enforcement(final String enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubUpdatePreReceiveHookEnforcementForOrgPayloadBuilder allowDownstreamConfiguration(final Boolean allowDownstreamConfiguration) {
        this.allowDownstreamConfiguration = allowDownstreamConfiguration;
        return this;
    }

    public GitHubUpdatePreReceiveHookEnforcementForOrgPayload build() {
        return new GitHubUpdatePreReceiveHookEnforcementForOrgPayload(enforcement, allowDownstreamConfiguration);
    }
}
