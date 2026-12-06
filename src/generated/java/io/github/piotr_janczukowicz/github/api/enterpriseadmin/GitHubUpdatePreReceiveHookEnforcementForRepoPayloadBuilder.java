package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdatePreReceiveHookEnforcementForRepoPayloadBuilder {

    private GitHubUpdatePreReceiveHookEnforcementForRepoEnforcement enforcement;

    private GitHubUpdatePreReceiveHookEnforcementForRepoPayloadBuilder() {}

    public static GitHubUpdatePreReceiveHookEnforcementForRepoPayloadBuilder builder() {
        return new GitHubUpdatePreReceiveHookEnforcementForRepoPayloadBuilder();
    }

    public static GitHubUpdatePreReceiveHookEnforcementForRepoPayloadBuilder builder(final GitHubUpdatePreReceiveHookEnforcementForRepoPayload from) {
        return new GitHubUpdatePreReceiveHookEnforcementForRepoPayloadBuilder()
                .enforcement(from.enforcement());
    }

    public GitHubUpdatePreReceiveHookEnforcementForRepoPayloadBuilder enforcement(final GitHubUpdatePreReceiveHookEnforcementForRepoEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubUpdatePreReceiveHookEnforcementForRepoPayload build() {
        return new GitHubUpdatePreReceiveHookEnforcementForRepoPayload(enforcement);
    }
}
