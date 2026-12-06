package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodespaceGitStatusBuilder {

    private Integer ahead;
    private Integer behind;
    private Boolean hasUnpushedChanges;
    private Boolean hasUncommittedChanges;
    private String ref;

    private GitHubCodespaceGitStatusBuilder() {}

    public static GitHubCodespaceGitStatusBuilder builder() {
        return new GitHubCodespaceGitStatusBuilder();
    }

    public static GitHubCodespaceGitStatusBuilder builder(final GitHubCodespaceGitStatus from) {
        return new GitHubCodespaceGitStatusBuilder()
                .ahead(from.ahead())
                .behind(from.behind())
                .hasUnpushedChanges(from.hasUnpushedChanges())
                .hasUncommittedChanges(from.hasUncommittedChanges())
                .ref(from.ref());
    }

    public GitHubCodespaceGitStatusBuilder ahead(final Integer ahead) {
        this.ahead = ahead;
        return this;
    }

    public GitHubCodespaceGitStatusBuilder behind(final Integer behind) {
        this.behind = behind;
        return this;
    }

    public GitHubCodespaceGitStatusBuilder hasUnpushedChanges(final Boolean hasUnpushedChanges) {
        this.hasUnpushedChanges = hasUnpushedChanges;
        return this;
    }

    public GitHubCodespaceGitStatusBuilder hasUncommittedChanges(final Boolean hasUncommittedChanges) {
        this.hasUncommittedChanges = hasUncommittedChanges;
        return this;
    }

    public GitHubCodespaceGitStatusBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubCodespaceGitStatus build() {
        return new GitHubCodespaceGitStatus(ahead, behind, hasUnpushedChanges, hasUncommittedChanges, ref);
    }
}
