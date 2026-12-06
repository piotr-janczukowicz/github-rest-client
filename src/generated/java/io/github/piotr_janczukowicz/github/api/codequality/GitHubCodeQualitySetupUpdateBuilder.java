package io.github.piotr_janczukowicz.github.api.codequality;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubCodeQualitySetupUpdateBuilder {

    private GitHubCodeQualitySetupUpdateState state;
    private GitHubCodeQualitySetupUpdateRunnerType runnerType;
    private OptionalNull<String> runnerLabel;
    private List<GitHubCodeQualitySetupUpdateLanguage> languages;
    private GitHubCodeQualitySetupUpdateAiFindingsOption aiFindingsOption;

    private GitHubCodeQualitySetupUpdateBuilder() {}

    public static GitHubCodeQualitySetupUpdateBuilder builder() {
        return new GitHubCodeQualitySetupUpdateBuilder();
    }

    public static GitHubCodeQualitySetupUpdateBuilder builder(final GitHubCodeQualitySetupUpdate from) {
        return new GitHubCodeQualitySetupUpdateBuilder()
                .state(from.state())
                .runnerType(from.runnerType())
                .runnerLabel(from.runnerLabel())
                .languages(from.languages())
                .aiFindingsOption(from.aiFindingsOption());
    }

    public GitHubCodeQualitySetupUpdateBuilder state(final GitHubCodeQualitySetupUpdateState state) {
        this.state = state;
        return this;
    }

    public GitHubCodeQualitySetupUpdateBuilder runnerType(final GitHubCodeQualitySetupUpdateRunnerType runnerType) {
        this.runnerType = runnerType;
        return this;
    }

    public GitHubCodeQualitySetupUpdateBuilder runnerLabel(final OptionalNull<String> runnerLabel) {
        this.runnerLabel = runnerLabel;
        return this;
    }

    public GitHubCodeQualitySetupUpdateBuilder languages(final List<GitHubCodeQualitySetupUpdateLanguage> languages) {
        this.languages = languages;
        return this;
    }

    public GitHubCodeQualitySetupUpdateBuilder aiFindingsOption(final GitHubCodeQualitySetupUpdateAiFindingsOption aiFindingsOption) {
        this.aiFindingsOption = aiFindingsOption;
        return this;
    }

    public GitHubCodeQualitySetupUpdate build() {
        return new GitHubCodeQualitySetupUpdate(state, runnerType, runnerLabel, languages, aiFindingsOption);
    }
}
