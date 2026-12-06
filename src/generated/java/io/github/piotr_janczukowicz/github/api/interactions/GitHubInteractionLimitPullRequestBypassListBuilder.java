package io.github.piotr_janczukowicz.github.api.interactions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubInteractionLimitPullRequestBypassListBuilder {

    private List<String> users;

    private GitHubInteractionLimitPullRequestBypassListBuilder() {}

    public static GitHubInteractionLimitPullRequestBypassListBuilder builder() {
        return new GitHubInteractionLimitPullRequestBypassListBuilder();
    }

    public static GitHubInteractionLimitPullRequestBypassListBuilder builder(final GitHubInteractionLimitPullRequestBypassList from) {
        return new GitHubInteractionLimitPullRequestBypassListBuilder()
                .users(from.users());
    }

    public GitHubInteractionLimitPullRequestBypassListBuilder users(final List<String> users) {
        this.users = users;
        return this;
    }

    public GitHubInteractionLimitPullRequestBypassList build() {
        return new GitHubInteractionLimitPullRequestBypassList(users);
    }
}
