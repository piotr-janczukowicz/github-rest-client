package io.github.piotr_janczukowicz.github.api.codequality;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubCodeQualitySetupBuilder {

    private GitHubCodeQualitySetupState state;
    private List<GitHubCodeQualitySetupLanguage> languages;
    private GitHubCodeQualitySetupRunnerType runnerType;
    private String runnerLabel;
    private Instant updatedAt;
    private GitHubCodeQualitySetupSchedule schedule;
    private GitHubCodeQualitySetupAiFindingsOption aiFindingsOption;

    private GitHubCodeQualitySetupBuilder() {}

    public static GitHubCodeQualitySetupBuilder builder() {
        return new GitHubCodeQualitySetupBuilder();
    }

    public static GitHubCodeQualitySetupBuilder builder(final GitHubCodeQualitySetup from) {
        return new GitHubCodeQualitySetupBuilder()
                .state(from.state())
                .languages(from.languages())
                .runnerType(from.runnerType())
                .runnerLabel(from.runnerLabel())
                .updatedAt(from.updatedAt())
                .schedule(from.schedule())
                .aiFindingsOption(from.aiFindingsOption());
    }

    public GitHubCodeQualitySetupBuilder state(final GitHubCodeQualitySetupState state) {
        this.state = state;
        return this;
    }

    public GitHubCodeQualitySetupBuilder languages(final List<GitHubCodeQualitySetupLanguage> languages) {
        this.languages = languages;
        return this;
    }

    public GitHubCodeQualitySetupBuilder runnerType(final GitHubCodeQualitySetupRunnerType runnerType) {
        this.runnerType = runnerType;
        return this;
    }

    public GitHubCodeQualitySetupBuilder runnerLabel(final String runnerLabel) {
        this.runnerLabel = runnerLabel;
        return this;
    }

    public GitHubCodeQualitySetupBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCodeQualitySetupBuilder schedule(final GitHubCodeQualitySetupSchedule schedule) {
        this.schedule = schedule;
        return this;
    }

    public GitHubCodeQualitySetupBuilder aiFindingsOption(final GitHubCodeQualitySetupAiFindingsOption aiFindingsOption) {
        this.aiFindingsOption = aiFindingsOption;
        return this;
    }

    public GitHubCodeQualitySetup build() {
        return new GitHubCodeQualitySetup(state, languages, runnerType, runnerLabel, updatedAt, schedule, aiFindingsOption);
    }
}
