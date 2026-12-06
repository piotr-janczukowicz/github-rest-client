package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayloadBuilder {

    private List<String> labels;

    private GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayloadBuilder() {}

    public static GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayloadBuilder builder() {
        return new GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayloadBuilder();
    }

    public static GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayloadBuilder builder(final GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayload from) {
        return new GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayloadBuilder()
                .labels(from.labels());
    }

    public GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayloadBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayload build() {
        return new GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayload(labels);
    }
}
