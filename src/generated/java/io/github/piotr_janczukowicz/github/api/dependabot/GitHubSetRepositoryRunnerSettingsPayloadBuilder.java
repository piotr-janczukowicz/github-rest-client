package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubSetRepositoryRunnerSettingsPayloadBuilder {

    private GitHubSetRepositoryRunnerSettingsRunnerType runnerType;
    private List<String> runnerLabels;
    private OptionalNull<String> runnerGroup;

    private GitHubSetRepositoryRunnerSettingsPayloadBuilder() {}

    public static GitHubSetRepositoryRunnerSettingsPayloadBuilder builder() {
        return new GitHubSetRepositoryRunnerSettingsPayloadBuilder();
    }

    public static GitHubSetRepositoryRunnerSettingsPayloadBuilder builder(final GitHubSetRepositoryRunnerSettingsPayload from) {
        return new GitHubSetRepositoryRunnerSettingsPayloadBuilder()
                .runnerType(from.runnerType())
                .runnerLabels(from.runnerLabels())
                .runnerGroup(from.runnerGroup());
    }

    public GitHubSetRepositoryRunnerSettingsPayloadBuilder runnerType(final GitHubSetRepositoryRunnerSettingsRunnerType runnerType) {
        this.runnerType = runnerType;
        return this;
    }

    public GitHubSetRepositoryRunnerSettingsPayloadBuilder runnerLabels(final List<String> runnerLabels) {
        this.runnerLabels = runnerLabels;
        return this;
    }

    public GitHubSetRepositoryRunnerSettingsPayloadBuilder runnerGroup(final OptionalNull<String> runnerGroup) {
        this.runnerGroup = runnerGroup;
        return this;
    }

    public GitHubSetRepositoryRunnerSettingsPayload build() {
        return new GitHubSetRepositoryRunnerSettingsPayload(runnerType, runnerLabels, runnerGroup);
    }
}
