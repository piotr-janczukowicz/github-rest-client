package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsHostedRunnerMachineSpecBuilder {

    private String id;
    private int cpuCores;
    private int memoryGb;
    private int storageGb;

    private GitHubActionsHostedRunnerMachineSpecBuilder() {}

    public static GitHubActionsHostedRunnerMachineSpecBuilder builder() {
        return new GitHubActionsHostedRunnerMachineSpecBuilder();
    }

    public static GitHubActionsHostedRunnerMachineSpecBuilder builder(final GitHubActionsHostedRunnerMachineSpec from) {
        return new GitHubActionsHostedRunnerMachineSpecBuilder()
                .id(from.id())
                .cpuCores(from.cpuCores())
                .memoryGb(from.memoryGb())
                .storageGb(from.storageGb());
    }

    public GitHubActionsHostedRunnerMachineSpecBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubActionsHostedRunnerMachineSpecBuilder cpuCores(final int cpuCores) {
        this.cpuCores = cpuCores;
        return this;
    }

    public GitHubActionsHostedRunnerMachineSpecBuilder memoryGb(final int memoryGb) {
        this.memoryGb = memoryGb;
        return this;
    }

    public GitHubActionsHostedRunnerMachineSpecBuilder storageGb(final int storageGb) {
        this.storageGb = storageGb;
        return this;
    }

    public GitHubActionsHostedRunnerMachineSpec build() {
        return new GitHubActionsHostedRunnerMachineSpec(id, cpuCores, memoryGb, storageGb);
    }
}
