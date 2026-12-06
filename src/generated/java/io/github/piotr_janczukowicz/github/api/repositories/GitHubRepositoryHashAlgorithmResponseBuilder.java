package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryHashAlgorithmResponseBuilder {

    private GitHubRepositoryHashAlgorithm hashAlgorithm;

    private GitHubRepositoryHashAlgorithmResponseBuilder() {}

    public static GitHubRepositoryHashAlgorithmResponseBuilder builder() {
        return new GitHubRepositoryHashAlgorithmResponseBuilder();
    }

    public static GitHubRepositoryHashAlgorithmResponseBuilder builder(final GitHubRepositoryHashAlgorithmResponse from) {
        return new GitHubRepositoryHashAlgorithmResponseBuilder()
                .hashAlgorithm(from.hashAlgorithm());
    }

    public GitHubRepositoryHashAlgorithmResponseBuilder hashAlgorithm(final GitHubRepositoryHashAlgorithm hashAlgorithm) {
        this.hashAlgorithm = hashAlgorithm;
        return this;
    }

    public GitHubRepositoryHashAlgorithmResponse build() {
        return new GitHubRepositoryHashAlgorithmResponse(hashAlgorithm);
    }
}
