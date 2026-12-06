package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetCustomLabelsForSelfHostedRunnerForOrgPayloadBuilder {

    private List<String> labels;

    private GitHubSetCustomLabelsForSelfHostedRunnerForOrgPayloadBuilder() {}

    public static GitHubSetCustomLabelsForSelfHostedRunnerForOrgPayloadBuilder builder() {
        return new GitHubSetCustomLabelsForSelfHostedRunnerForOrgPayloadBuilder();
    }

    public static GitHubSetCustomLabelsForSelfHostedRunnerForOrgPayloadBuilder builder(final GitHubSetCustomLabelsForSelfHostedRunnerForOrgPayload from) {
        return new GitHubSetCustomLabelsForSelfHostedRunnerForOrgPayloadBuilder()
                .labels(from.labels());
    }

    public GitHubSetCustomLabelsForSelfHostedRunnerForOrgPayloadBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubSetCustomLabelsForSelfHostedRunnerForOrgPayload build() {
        return new GitHubSetCustomLabelsForSelfHostedRunnerForOrgPayload(labels);
    }
}
