package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeSearchIndexStatusBuilder {

    private Boolean lexicalSearchOk;
    private String lexicalCommitSha;

    private GitHubCodeSearchIndexStatusBuilder() {}

    public static GitHubCodeSearchIndexStatusBuilder builder() {
        return new GitHubCodeSearchIndexStatusBuilder();
    }

    public static GitHubCodeSearchIndexStatusBuilder builder(final GitHubCodeSearchIndexStatus from) {
        return new GitHubCodeSearchIndexStatusBuilder()
                .lexicalSearchOk(from.lexicalSearchOk())
                .lexicalCommitSha(from.lexicalCommitSha());
    }

    public GitHubCodeSearchIndexStatusBuilder lexicalSearchOk(final Boolean lexicalSearchOk) {
        this.lexicalSearchOk = lexicalSearchOk;
        return this;
    }

    public GitHubCodeSearchIndexStatusBuilder lexicalCommitSha(final String lexicalCommitSha) {
        this.lexicalCommitSha = lexicalCommitSha;
        return this;
    }

    public GitHubCodeSearchIndexStatus build() {
        return new GitHubCodeSearchIndexStatus(lexicalSearchOk, lexicalCommitSha);
    }
}
