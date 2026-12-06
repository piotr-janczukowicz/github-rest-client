package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubCodeScanningDefaultSetupBuilder {

    private GitHubCodeScanningDefaultSetupState state;
    private List<GitHubCodeScanningDefaultSetupLanguage> languages;
    private GitHubCodeScanningDefaultSetupRunnerType runnerType;
    private String runnerLabel;
    private GitHubCodeScanningDefaultSetupQuerySuite querySuite;
    private GitHubCodeScanningDefaultSetupThreatModel threatModel;
    private Instant updatedAt;
    private GitHubCodeScanningDefaultSetupSchedule schedule;

    private GitHubCodeScanningDefaultSetupBuilder() {}

    public static GitHubCodeScanningDefaultSetupBuilder builder() {
        return new GitHubCodeScanningDefaultSetupBuilder();
    }

    public static GitHubCodeScanningDefaultSetupBuilder builder(final GitHubCodeScanningDefaultSetup from) {
        return new GitHubCodeScanningDefaultSetupBuilder()
                .state(from.state())
                .languages(from.languages())
                .runnerType(from.runnerType())
                .runnerLabel(from.runnerLabel())
                .querySuite(from.querySuite())
                .threatModel(from.threatModel())
                .updatedAt(from.updatedAt())
                .schedule(from.schedule());
    }

    public GitHubCodeScanningDefaultSetupBuilder state(final GitHubCodeScanningDefaultSetupState state) {
        this.state = state;
        return this;
    }

    public GitHubCodeScanningDefaultSetupBuilder languages(final List<GitHubCodeScanningDefaultSetupLanguage> languages) {
        this.languages = languages;
        return this;
    }

    public GitHubCodeScanningDefaultSetupBuilder runnerType(final GitHubCodeScanningDefaultSetupRunnerType runnerType) {
        this.runnerType = runnerType;
        return this;
    }

    public GitHubCodeScanningDefaultSetupBuilder runnerLabel(final String runnerLabel) {
        this.runnerLabel = runnerLabel;
        return this;
    }

    public GitHubCodeScanningDefaultSetupBuilder querySuite(final GitHubCodeScanningDefaultSetupQuerySuite querySuite) {
        this.querySuite = querySuite;
        return this;
    }

    public GitHubCodeScanningDefaultSetupBuilder threatModel(final GitHubCodeScanningDefaultSetupThreatModel threatModel) {
        this.threatModel = threatModel;
        return this;
    }

    public GitHubCodeScanningDefaultSetupBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCodeScanningDefaultSetupBuilder schedule(final GitHubCodeScanningDefaultSetupSchedule schedule) {
        this.schedule = schedule;
        return this;
    }

    public GitHubCodeScanningDefaultSetup build() {
        return new GitHubCodeScanningDefaultSetup(state, languages, runnerType, runnerLabel, querySuite, threatModel, updatedAt, schedule);
    }
}
