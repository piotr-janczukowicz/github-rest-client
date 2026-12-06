package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryTopicsBuilder {

    private List<String> names;

    private GitHubRepositoryTopicsBuilder() {}

    public static GitHubRepositoryTopicsBuilder builder() {
        return new GitHubRepositoryTopicsBuilder();
    }

    public static GitHubRepositoryTopicsBuilder builder(final GitHubRepositoryTopics from) {
        return new GitHubRepositoryTopicsBuilder()
                .names(from.names());
    }

    public GitHubRepositoryTopicsBuilder names(final List<String> names) {
        this.names = names;
        return this;
    }

    public GitHubRepositoryTopics build() {
        return new GitHubRepositoryTopics(names);
    }
}
