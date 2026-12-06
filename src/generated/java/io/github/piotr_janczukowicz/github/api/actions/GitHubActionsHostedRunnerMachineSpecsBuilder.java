package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubActionsHostedRunnerMachineSpecsBuilder {

    private int totalCount;
    private List<GitHubActionsHostedRunnerMachineSpec> machineSpecs;

    private GitHubActionsHostedRunnerMachineSpecsBuilder() {}

    public static GitHubActionsHostedRunnerMachineSpecsBuilder builder() {
        return new GitHubActionsHostedRunnerMachineSpecsBuilder();
    }

    public static GitHubActionsHostedRunnerMachineSpecsBuilder builder(final GitHubActionsHostedRunnerMachineSpecs from) {
        return new GitHubActionsHostedRunnerMachineSpecsBuilder()
                .totalCount(from.totalCount())
                .machineSpecs(from.machineSpecs());
    }

    public GitHubActionsHostedRunnerMachineSpecsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubActionsHostedRunnerMachineSpecsBuilder machineSpecs(final List<GitHubActionsHostedRunnerMachineSpec> machineSpecs) {
        this.machineSpecs = machineSpecs;
        return this;
    }

    public GitHubActionsHostedRunnerMachineSpecs build() {
        return new GitHubActionsHostedRunnerMachineSpecs(totalCount, machineSpecs);
    }
}
