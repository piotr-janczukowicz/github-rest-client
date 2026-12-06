package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDependencyGraphAutosubmitActionOptionsBuilder {

    private Boolean labeledRunners;

    private GitHubDependencyGraphAutosubmitActionOptionsBuilder() {}

    public static GitHubDependencyGraphAutosubmitActionOptionsBuilder builder() {
        return new GitHubDependencyGraphAutosubmitActionOptionsBuilder();
    }

    public static GitHubDependencyGraphAutosubmitActionOptionsBuilder builder(final GitHubDependencyGraphAutosubmitActionOptions from) {
        return new GitHubDependencyGraphAutosubmitActionOptionsBuilder()
                .labeledRunners(from.labeledRunners());
    }

    public GitHubDependencyGraphAutosubmitActionOptionsBuilder labeledRunners(final Boolean labeledRunners) {
        this.labeledRunners = labeledRunners;
        return this;
    }

    public GitHubDependencyGraphAutosubmitActionOptions build() {
        return new GitHubDependencyGraphAutosubmitActionOptions(labeledRunners);
    }
}
