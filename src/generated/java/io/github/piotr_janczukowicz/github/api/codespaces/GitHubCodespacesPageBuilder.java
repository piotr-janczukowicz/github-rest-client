package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCodespacesPageBuilder {

    private int totalCount;
    private List<GitHubCodespace> codespaces;

    private GitHubCodespacesPageBuilder() {}

    public static GitHubCodespacesPageBuilder builder() {
        return new GitHubCodespacesPageBuilder();
    }

    public static GitHubCodespacesPageBuilder builder(final GitHubCodespacesPage from) {
        return new GitHubCodespacesPageBuilder()
                .totalCount(from.totalCount())
                .codespaces(from.codespaces());
    }

    public GitHubCodespacesPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubCodespacesPageBuilder codespaces(final List<GitHubCodespace> codespaces) {
        this.codespaces = codespaces;
        return this;
    }

    public GitHubCodespacesPage build() {
        return new GitHubCodespacesPage(totalCount, codespaces);
    }
}
