package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetCustomLabelsForSelfHostedRunnerForRepoPayloadBuilder {

    private List<String> labels;

    private GitHubSetCustomLabelsForSelfHostedRunnerForRepoPayloadBuilder() {}

    public static GitHubSetCustomLabelsForSelfHostedRunnerForRepoPayloadBuilder builder() {
        return new GitHubSetCustomLabelsForSelfHostedRunnerForRepoPayloadBuilder();
    }

    public static GitHubSetCustomLabelsForSelfHostedRunnerForRepoPayloadBuilder builder(final GitHubSetCustomLabelsForSelfHostedRunnerForRepoPayload from) {
        return new GitHubSetCustomLabelsForSelfHostedRunnerForRepoPayloadBuilder()
                .labels(from.labels());
    }

    public GitHubSetCustomLabelsForSelfHostedRunnerForRepoPayloadBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubSetCustomLabelsForSelfHostedRunnerForRepoPayload build() {
        return new GitHubSetCustomLabelsForSelfHostedRunnerForRepoPayload(labels);
    }
}
