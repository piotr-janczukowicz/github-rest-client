package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetSelfHostedRunnersInGroupForOrgPayloadBuilder {

    private List<Long> runners;

    private GitHubSetSelfHostedRunnersInGroupForOrgPayloadBuilder() {}

    public static GitHubSetSelfHostedRunnersInGroupForOrgPayloadBuilder builder() {
        return new GitHubSetSelfHostedRunnersInGroupForOrgPayloadBuilder();
    }

    public static GitHubSetSelfHostedRunnersInGroupForOrgPayloadBuilder builder(final GitHubSetSelfHostedRunnersInGroupForOrgPayload from) {
        return new GitHubSetSelfHostedRunnersInGroupForOrgPayloadBuilder()
                .runners(from.runners());
    }

    public GitHubSetSelfHostedRunnersInGroupForOrgPayloadBuilder runners(final List<Long> runners) {
        this.runners = runners;
        return this;
    }

    public GitHubSetSelfHostedRunnersInGroupForOrgPayload build() {
        return new GitHubSetSelfHostedRunnersInGroupForOrgPayload(runners);
    }
}
