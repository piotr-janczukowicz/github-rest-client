package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddCustomLabelsToSelfHostedRunnerForRepoPayloadBuilder {

    private List<String> labels;

    private GitHubAddCustomLabelsToSelfHostedRunnerForRepoPayloadBuilder() {}

    public static GitHubAddCustomLabelsToSelfHostedRunnerForRepoPayloadBuilder builder() {
        return new GitHubAddCustomLabelsToSelfHostedRunnerForRepoPayloadBuilder();
    }

    public static GitHubAddCustomLabelsToSelfHostedRunnerForRepoPayloadBuilder builder(final GitHubAddCustomLabelsToSelfHostedRunnerForRepoPayload from) {
        return new GitHubAddCustomLabelsToSelfHostedRunnerForRepoPayloadBuilder()
                .labels(from.labels());
    }

    public GitHubAddCustomLabelsToSelfHostedRunnerForRepoPayloadBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubAddCustomLabelsToSelfHostedRunnerForRepoPayload build() {
        return new GitHubAddCustomLabelsToSelfHostedRunnerForRepoPayload(labels);
    }
}
