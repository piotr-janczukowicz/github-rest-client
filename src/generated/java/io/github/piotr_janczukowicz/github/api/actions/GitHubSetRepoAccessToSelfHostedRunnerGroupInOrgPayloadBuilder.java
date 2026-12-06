package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayloadBuilder {

    private List<Long> selectedRepositoryIds;

    private GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayloadBuilder() {}

    public static GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayloadBuilder builder() {
        return new GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayloadBuilder();
    }

    public static GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayloadBuilder builder(final GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayload from) {
        return new GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayloadBuilder()
                .selectedRepositoryIds(from.selectedRepositoryIds());
    }

    public GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayloadBuilder selectedRepositoryIds(final List<Long> selectedRepositoryIds) {
        this.selectedRepositoryIds = selectedRepositoryIds;
        return this;
    }

    public GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayload build() {
        return new GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayload(selectedRepositoryIds);
    }
}
