package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCodespaceMachinesPageBuilder {

    private int totalCount;
    private List<GitHubCodespaceMachine> machines;

    private GitHubCodespaceMachinesPageBuilder() {}

    public static GitHubCodespaceMachinesPageBuilder builder() {
        return new GitHubCodespaceMachinesPageBuilder();
    }

    public static GitHubCodespaceMachinesPageBuilder builder(final GitHubCodespaceMachinesPage from) {
        return new GitHubCodespaceMachinesPageBuilder()
                .totalCount(from.totalCount())
                .machines(from.machines());
    }

    public GitHubCodespaceMachinesPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubCodespaceMachinesPageBuilder machines(final List<GitHubCodespaceMachine> machines) {
        this.machines = machines;
        return this;
    }

    public GitHubCodespaceMachinesPage build() {
        return new GitHubCodespaceMachinesPage(totalCount, machines);
    }
}
