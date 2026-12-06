package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubCodeScanningDefaultSetupUpdateBuilder {

    private GitHubCodeScanningDefaultSetupUpdateState state;
    private GitHubCodeScanningDefaultSetupUpdateRunnerType runnerType;
    private OptionalNull<String> runnerLabel;
    private GitHubCodeScanningDefaultSetupUpdateQuerySuite querySuite;
    private GitHubCodeScanningDefaultSetupUpdateThreatModel threatModel;
    private List<GitHubCodeScanningDefaultSetupUpdateLanguage> languages;

    private GitHubCodeScanningDefaultSetupUpdateBuilder() {}

    public static GitHubCodeScanningDefaultSetupUpdateBuilder builder() {
        return new GitHubCodeScanningDefaultSetupUpdateBuilder();
    }

    public static GitHubCodeScanningDefaultSetupUpdateBuilder builder(final GitHubCodeScanningDefaultSetupUpdate from) {
        return new GitHubCodeScanningDefaultSetupUpdateBuilder()
                .state(from.state())
                .runnerType(from.runnerType())
                .runnerLabel(from.runnerLabel())
                .querySuite(from.querySuite())
                .threatModel(from.threatModel())
                .languages(from.languages());
    }

    public GitHubCodeScanningDefaultSetupUpdateBuilder state(final GitHubCodeScanningDefaultSetupUpdateState state) {
        this.state = state;
        return this;
    }

    public GitHubCodeScanningDefaultSetupUpdateBuilder runnerType(final GitHubCodeScanningDefaultSetupUpdateRunnerType runnerType) {
        this.runnerType = runnerType;
        return this;
    }

    public GitHubCodeScanningDefaultSetupUpdateBuilder runnerLabel(final OptionalNull<String> runnerLabel) {
        this.runnerLabel = runnerLabel;
        return this;
    }

    public GitHubCodeScanningDefaultSetupUpdateBuilder querySuite(final GitHubCodeScanningDefaultSetupUpdateQuerySuite querySuite) {
        this.querySuite = querySuite;
        return this;
    }

    public GitHubCodeScanningDefaultSetupUpdateBuilder threatModel(final GitHubCodeScanningDefaultSetupUpdateThreatModel threatModel) {
        this.threatModel = threatModel;
        return this;
    }

    public GitHubCodeScanningDefaultSetupUpdateBuilder languages(final List<GitHubCodeScanningDefaultSetupUpdateLanguage> languages) {
        this.languages = languages;
        return this;
    }

    public GitHubCodeScanningDefaultSetupUpdate build() {
        return new GitHubCodeScanningDefaultSetupUpdate(state, runnerType, runnerLabel, querySuite, threatModel, languages);
    }
}
