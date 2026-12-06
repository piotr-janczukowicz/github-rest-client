package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubActionsHostedRunnerMachineSpecsForEnterpriseBuilder {

    private int totalCount;
    private List<GitHubActionsHostedRunnerMachineSpec> machineSpecs;

    private GitHubActionsHostedRunnerMachineSpecsForEnterpriseBuilder() {}

    public static GitHubActionsHostedRunnerMachineSpecsForEnterpriseBuilder builder() {
        return new GitHubActionsHostedRunnerMachineSpecsForEnterpriseBuilder();
    }

    public static GitHubActionsHostedRunnerMachineSpecsForEnterpriseBuilder builder(final GitHubActionsHostedRunnerMachineSpecsForEnterprise from) {
        return new GitHubActionsHostedRunnerMachineSpecsForEnterpriseBuilder()
                .totalCount(from.totalCount())
                .machineSpecs(from.machineSpecs());
    }

    public GitHubActionsHostedRunnerMachineSpecsForEnterpriseBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubActionsHostedRunnerMachineSpecsForEnterpriseBuilder machineSpecs(final List<GitHubActionsHostedRunnerMachineSpec> machineSpecs) {
        this.machineSpecs = machineSpecs;
        return this;
    }

    public GitHubActionsHostedRunnerMachineSpecsForEnterprise build() {
        return new GitHubActionsHostedRunnerMachineSpecsForEnterprise(totalCount, machineSpecs);
    }
}
