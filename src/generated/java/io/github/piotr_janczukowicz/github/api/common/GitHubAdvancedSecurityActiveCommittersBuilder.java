package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAdvancedSecurityActiveCommittersBuilder {

    private Integer totalAdvancedSecurityCommitters;
    private Integer totalCount;
    private Integer maximumAdvancedSecurityCommitters;
    private Integer purchasedAdvancedSecurityCommitters;
    private List<GitHubAdvancedSecurityActiveCommittersRepository> repositories;

    private GitHubAdvancedSecurityActiveCommittersBuilder() {}

    public static GitHubAdvancedSecurityActiveCommittersBuilder builder() {
        return new GitHubAdvancedSecurityActiveCommittersBuilder();
    }

    public static GitHubAdvancedSecurityActiveCommittersBuilder builder(final GitHubAdvancedSecurityActiveCommitters from) {
        return new GitHubAdvancedSecurityActiveCommittersBuilder()
                .totalAdvancedSecurityCommitters(from.totalAdvancedSecurityCommitters())
                .totalCount(from.totalCount())
                .maximumAdvancedSecurityCommitters(from.maximumAdvancedSecurityCommitters())
                .purchasedAdvancedSecurityCommitters(from.purchasedAdvancedSecurityCommitters())
                .repositories(from.repositories());
    }

    public GitHubAdvancedSecurityActiveCommittersBuilder totalAdvancedSecurityCommitters(final Integer totalAdvancedSecurityCommitters) {
        this.totalAdvancedSecurityCommitters = totalAdvancedSecurityCommitters;
        return this;
    }

    public GitHubAdvancedSecurityActiveCommittersBuilder totalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubAdvancedSecurityActiveCommittersBuilder maximumAdvancedSecurityCommitters(final Integer maximumAdvancedSecurityCommitters) {
        this.maximumAdvancedSecurityCommitters = maximumAdvancedSecurityCommitters;
        return this;
    }

    public GitHubAdvancedSecurityActiveCommittersBuilder purchasedAdvancedSecurityCommitters(final Integer purchasedAdvancedSecurityCommitters) {
        this.purchasedAdvancedSecurityCommitters = purchasedAdvancedSecurityCommitters;
        return this;
    }

    public GitHubAdvancedSecurityActiveCommittersBuilder repositories(final List<GitHubAdvancedSecurityActiveCommittersRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubAdvancedSecurityActiveCommitters build() {
        return new GitHubAdvancedSecurityActiveCommitters(totalAdvancedSecurityCommitters, totalCount, maximumAdvancedSecurityCommitters, purchasedAdvancedSecurityCommitters, repositories);
    }
}
