package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddCustomLabelsToSelfHostedRunnerForOrgPayloadBuilder {

    private List<String> labels;

    private GitHubAddCustomLabelsToSelfHostedRunnerForOrgPayloadBuilder() {}

    public static GitHubAddCustomLabelsToSelfHostedRunnerForOrgPayloadBuilder builder() {
        return new GitHubAddCustomLabelsToSelfHostedRunnerForOrgPayloadBuilder();
    }

    public static GitHubAddCustomLabelsToSelfHostedRunnerForOrgPayloadBuilder builder(final GitHubAddCustomLabelsToSelfHostedRunnerForOrgPayload from) {
        return new GitHubAddCustomLabelsToSelfHostedRunnerForOrgPayloadBuilder()
                .labels(from.labels());
    }

    public GitHubAddCustomLabelsToSelfHostedRunnerForOrgPayloadBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubAddCustomLabelsToSelfHostedRunnerForOrgPayload build() {
        return new GitHubAddCustomLabelsToSelfHostedRunnerForOrgPayload(labels);
    }
}
