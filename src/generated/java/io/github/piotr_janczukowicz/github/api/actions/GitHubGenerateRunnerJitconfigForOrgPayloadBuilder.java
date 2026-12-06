package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGenerateRunnerJitconfigForOrgPayloadBuilder {

    private String name;
    private long runnerGroupId;
    private List<String> labels;
    private String workFolder;

    private GitHubGenerateRunnerJitconfigForOrgPayloadBuilder() {}

    public static GitHubGenerateRunnerJitconfigForOrgPayloadBuilder builder() {
        return new GitHubGenerateRunnerJitconfigForOrgPayloadBuilder();
    }

    public static GitHubGenerateRunnerJitconfigForOrgPayloadBuilder builder(final GitHubGenerateRunnerJitconfigForOrgPayload from) {
        return new GitHubGenerateRunnerJitconfigForOrgPayloadBuilder()
                .name(from.name())
                .runnerGroupId(from.runnerGroupId())
                .labels(from.labels())
                .workFolder(from.workFolder());
    }

    public GitHubGenerateRunnerJitconfigForOrgPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGenerateRunnerJitconfigForOrgPayloadBuilder runnerGroupId(final long runnerGroupId) {
        this.runnerGroupId = runnerGroupId;
        return this;
    }

    public GitHubGenerateRunnerJitconfigForOrgPayloadBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubGenerateRunnerJitconfigForOrgPayloadBuilder workFolder(final String workFolder) {
        this.workFolder = workFolder;
        return this;
    }

    public GitHubGenerateRunnerJitconfigForOrgPayload build() {
        return new GitHubGenerateRunnerJitconfigForOrgPayload(name, runnerGroupId, labels, workFolder);
    }
}
