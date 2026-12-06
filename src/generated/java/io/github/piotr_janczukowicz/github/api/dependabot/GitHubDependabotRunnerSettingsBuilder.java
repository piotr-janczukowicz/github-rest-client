package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubDependabotRunnerSettingsBuilder {

    private GitHubDependabotRunnerSettingsRunnerType runnerType;
    private List<String> runnerLabels;
    private String runnerGroup;

    private GitHubDependabotRunnerSettingsBuilder() {}

    public static GitHubDependabotRunnerSettingsBuilder builder() {
        return new GitHubDependabotRunnerSettingsBuilder();
    }

    public static GitHubDependabotRunnerSettingsBuilder builder(final GitHubDependabotRunnerSettings from) {
        return new GitHubDependabotRunnerSettingsBuilder()
                .runnerType(from.runnerType())
                .runnerLabels(from.runnerLabels())
                .runnerGroup(from.runnerGroup());
    }

    public GitHubDependabotRunnerSettingsBuilder runnerType(final GitHubDependabotRunnerSettingsRunnerType runnerType) {
        this.runnerType = runnerType;
        return this;
    }

    public GitHubDependabotRunnerSettingsBuilder runnerLabels(final List<String> runnerLabels) {
        this.runnerLabels = runnerLabels;
        return this;
    }

    public GitHubDependabotRunnerSettingsBuilder runnerGroup(final String runnerGroup) {
        this.runnerGroup = runnerGroup;
        return this;
    }

    public GitHubDependabotRunnerSettings build() {
        return new GitHubDependabotRunnerSettings(runnerType, runnerLabels, runnerGroup);
    }
}
