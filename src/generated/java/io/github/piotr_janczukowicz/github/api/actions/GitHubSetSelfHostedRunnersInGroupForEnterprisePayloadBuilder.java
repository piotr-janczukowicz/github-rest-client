package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetSelfHostedRunnersInGroupForEnterprisePayloadBuilder {

    private List<Long> runners;

    private GitHubSetSelfHostedRunnersInGroupForEnterprisePayloadBuilder() {}

    public static GitHubSetSelfHostedRunnersInGroupForEnterprisePayloadBuilder builder() {
        return new GitHubSetSelfHostedRunnersInGroupForEnterprisePayloadBuilder();
    }

    public static GitHubSetSelfHostedRunnersInGroupForEnterprisePayloadBuilder builder(final GitHubSetSelfHostedRunnersInGroupForEnterprisePayload from) {
        return new GitHubSetSelfHostedRunnersInGroupForEnterprisePayloadBuilder()
                .runners(from.runners());
    }

    public GitHubSetSelfHostedRunnersInGroupForEnterprisePayloadBuilder runners(final List<Long> runners) {
        this.runners = runners;
        return this;
    }

    public GitHubSetSelfHostedRunnersInGroupForEnterprisePayload build() {
        return new GitHubSetSelfHostedRunnersInGroupForEnterprisePayload(runners);
    }
}
