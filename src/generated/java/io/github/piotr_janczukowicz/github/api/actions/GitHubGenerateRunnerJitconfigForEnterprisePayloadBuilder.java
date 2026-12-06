package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGenerateRunnerJitconfigForEnterprisePayloadBuilder {

    private String name;
    private long runnerGroupId;
    private List<String> labels;
    private String workFolder;

    private GitHubGenerateRunnerJitconfigForEnterprisePayloadBuilder() {}

    public static GitHubGenerateRunnerJitconfigForEnterprisePayloadBuilder builder() {
        return new GitHubGenerateRunnerJitconfigForEnterprisePayloadBuilder();
    }

    public static GitHubGenerateRunnerJitconfigForEnterprisePayloadBuilder builder(final GitHubGenerateRunnerJitconfigForEnterprisePayload from) {
        return new GitHubGenerateRunnerJitconfigForEnterprisePayloadBuilder()
                .name(from.name())
                .runnerGroupId(from.runnerGroupId())
                .labels(from.labels())
                .workFolder(from.workFolder());
    }

    public GitHubGenerateRunnerJitconfigForEnterprisePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGenerateRunnerJitconfigForEnterprisePayloadBuilder runnerGroupId(final long runnerGroupId) {
        this.runnerGroupId = runnerGroupId;
        return this;
    }

    public GitHubGenerateRunnerJitconfigForEnterprisePayloadBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubGenerateRunnerJitconfigForEnterprisePayloadBuilder workFolder(final String workFolder) {
        this.workFolder = workFolder;
        return this;
    }

    public GitHubGenerateRunnerJitconfigForEnterprisePayload build() {
        return new GitHubGenerateRunnerJitconfigForEnterprisePayload(name, runnerGroupId, labels, workFolder);
    }
}
