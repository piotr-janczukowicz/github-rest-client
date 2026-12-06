package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubDevcontainersPageBuilder {

    private int totalCount;
    private List<GitHubDevcontainer> devcontainers;

    private GitHubDevcontainersPageBuilder() {}

    public static GitHubDevcontainersPageBuilder builder() {
        return new GitHubDevcontainersPageBuilder();
    }

    public static GitHubDevcontainersPageBuilder builder(final GitHubDevcontainersPage from) {
        return new GitHubDevcontainersPageBuilder()
                .totalCount(from.totalCount())
                .devcontainers(from.devcontainers());
    }

    public GitHubDevcontainersPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubDevcontainersPageBuilder devcontainers(final List<GitHubDevcontainer> devcontainers) {
        this.devcontainers = devcontainers;
        return this;
    }

    public GitHubDevcontainersPage build() {
        return new GitHubDevcontainersPage(totalCount, devcontainers);
    }
}
