package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAdvancedSecurityActiveCommittersRepositoryBuilder {

    private String name;
    private int advancedSecurityCommitters;
    private List<GitHubAdvancedSecurityActiveCommittersUser> advancedSecurityCommittersBreakdown;

    private GitHubAdvancedSecurityActiveCommittersRepositoryBuilder() {}

    public static GitHubAdvancedSecurityActiveCommittersRepositoryBuilder builder() {
        return new GitHubAdvancedSecurityActiveCommittersRepositoryBuilder();
    }

    public static GitHubAdvancedSecurityActiveCommittersRepositoryBuilder builder(final GitHubAdvancedSecurityActiveCommittersRepository from) {
        return new GitHubAdvancedSecurityActiveCommittersRepositoryBuilder()
                .name(from.name())
                .advancedSecurityCommitters(from.advancedSecurityCommitters())
                .advancedSecurityCommittersBreakdown(from.advancedSecurityCommittersBreakdown());
    }

    public GitHubAdvancedSecurityActiveCommittersRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubAdvancedSecurityActiveCommittersRepositoryBuilder advancedSecurityCommitters(final int advancedSecurityCommitters) {
        this.advancedSecurityCommitters = advancedSecurityCommitters;
        return this;
    }

    public GitHubAdvancedSecurityActiveCommittersRepositoryBuilder advancedSecurityCommittersBreakdown(final List<GitHubAdvancedSecurityActiveCommittersUser> advancedSecurityCommittersBreakdown) {
        this.advancedSecurityCommittersBreakdown = advancedSecurityCommittersBreakdown;
        return this;
    }

    public GitHubAdvancedSecurityActiveCommittersRepository build() {
        return new GitHubAdvancedSecurityActiveCommittersRepository(name, advancedSecurityCommitters, advancedSecurityCommittersBreakdown);
    }
}
