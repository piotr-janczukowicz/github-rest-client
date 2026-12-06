package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodespaceMachineBuilder {

    private String name;
    private String displayName;
    private String operatingSystem;
    private long storageInBytes;
    private long memoryInBytes;
    private int cpus;
    private GitHubCodespaceMachinePrebuildAvailability prebuildAvailability;

    private GitHubCodespaceMachineBuilder() {}

    public static GitHubCodespaceMachineBuilder builder() {
        return new GitHubCodespaceMachineBuilder();
    }

    public static GitHubCodespaceMachineBuilder builder(final GitHubCodespaceMachine from) {
        return new GitHubCodespaceMachineBuilder()
                .name(from.name())
                .displayName(from.displayName())
                .operatingSystem(from.operatingSystem())
                .storageInBytes(from.storageInBytes())
                .memoryInBytes(from.memoryInBytes())
                .cpus(from.cpus())
                .prebuildAvailability(from.prebuildAvailability());
    }

    public GitHubCodespaceMachineBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCodespaceMachineBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubCodespaceMachineBuilder operatingSystem(final String operatingSystem) {
        this.operatingSystem = operatingSystem;
        return this;
    }

    public GitHubCodespaceMachineBuilder storageInBytes(final long storageInBytes) {
        this.storageInBytes = storageInBytes;
        return this;
    }

    public GitHubCodespaceMachineBuilder memoryInBytes(final long memoryInBytes) {
        this.memoryInBytes = memoryInBytes;
        return this;
    }

    public GitHubCodespaceMachineBuilder cpus(final int cpus) {
        this.cpus = cpus;
        return this;
    }

    public GitHubCodespaceMachineBuilder prebuildAvailability(final GitHubCodespaceMachinePrebuildAvailability prebuildAvailability) {
        this.prebuildAvailability = prebuildAvailability;
        return this;
    }

    public GitHubCodespaceMachine build() {
        return new GitHubCodespaceMachine(name, displayName, operatingSystem, storageInBytes, memoryInBytes, cpus, prebuildAvailability);
    }
}
