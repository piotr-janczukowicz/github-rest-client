package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubForkEventBuilder {

    private String action;
    private GitHubForkEventForkee forkee;

    private GitHubForkEventBuilder() {}

    public static GitHubForkEventBuilder builder() {
        return new GitHubForkEventBuilder();
    }

    public static GitHubForkEventBuilder builder(final GitHubForkEvent from) {
        return new GitHubForkEventBuilder()
                .action(from.action())
                .forkee(from.forkee());
    }

    public GitHubForkEventBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitHubForkEventBuilder forkee(final GitHubForkEventForkee forkee) {
        this.forkee = forkee;
        return this;
    }

    public GitHubForkEvent build() {
        return new GitHubForkEvent(action, forkee);
    }
}
