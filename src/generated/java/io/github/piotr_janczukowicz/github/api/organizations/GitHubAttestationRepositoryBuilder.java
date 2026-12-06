package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAttestationRepositoryBuilder {

    private Long id;
    private String name;

    private GitHubAttestationRepositoryBuilder() {}

    public static GitHubAttestationRepositoryBuilder builder() {
        return new GitHubAttestationRepositoryBuilder();
    }

    public static GitHubAttestationRepositoryBuilder builder(final GitHubAttestationRepository from) {
        return new GitHubAttestationRepositoryBuilder()
                .id(from.id())
                .name(from.name());
    }

    public GitHubAttestationRepositoryBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubAttestationRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubAttestationRepository build() {
        return new GitHubAttestationRepository(id, name);
    }
}
