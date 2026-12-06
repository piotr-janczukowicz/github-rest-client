package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGenerateRunnerJitconfigForRepoPayloadBuilder {

    private String name;
    private long runnerGroupId;
    private List<String> labels;
    private String workFolder;

    private GitHubGenerateRunnerJitconfigForRepoPayloadBuilder() {}

    public static GitHubGenerateRunnerJitconfigForRepoPayloadBuilder builder() {
        return new GitHubGenerateRunnerJitconfigForRepoPayloadBuilder();
    }

    public static GitHubGenerateRunnerJitconfigForRepoPayloadBuilder builder(final GitHubGenerateRunnerJitconfigForRepoPayload from) {
        return new GitHubGenerateRunnerJitconfigForRepoPayloadBuilder()
                .name(from.name())
                .runnerGroupId(from.runnerGroupId())
                .labels(from.labels())
                .workFolder(from.workFolder());
    }

    public GitHubGenerateRunnerJitconfigForRepoPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGenerateRunnerJitconfigForRepoPayloadBuilder runnerGroupId(final long runnerGroupId) {
        this.runnerGroupId = runnerGroupId;
        return this;
    }

    public GitHubGenerateRunnerJitconfigForRepoPayloadBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubGenerateRunnerJitconfigForRepoPayloadBuilder workFolder(final String workFolder) {
        this.workFolder = workFolder;
        return this;
    }

    public GitHubGenerateRunnerJitconfigForRepoPayload build() {
        return new GitHubGenerateRunnerJitconfigForRepoPayload(name, runnerGroupId, labels, workFolder);
    }
}
