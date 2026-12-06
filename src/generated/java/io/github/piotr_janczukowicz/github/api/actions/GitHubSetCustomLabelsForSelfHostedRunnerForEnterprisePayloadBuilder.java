package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayloadBuilder {

    private List<String> labels;

    private GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayloadBuilder() {}

    public static GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayloadBuilder builder() {
        return new GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayloadBuilder();
    }

    public static GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayloadBuilder builder(final GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayload from) {
        return new GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayloadBuilder()
                .labels(from.labels());
    }

    public GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayloadBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayload build() {
        return new GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayload(labels);
    }
}
