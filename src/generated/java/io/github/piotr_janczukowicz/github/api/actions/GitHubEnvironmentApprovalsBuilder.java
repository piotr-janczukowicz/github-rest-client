package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.util.List;

@Generated
public final class GitHubEnvironmentApprovalsBuilder {

    private List<GitHubEnvironmentApprovalsEnvironment> environments;
    private GitHubEnvironmentApprovalState state;
    private GitHubSimpleUser user;
    private String comment;

    private GitHubEnvironmentApprovalsBuilder() {}

    public static GitHubEnvironmentApprovalsBuilder builder() {
        return new GitHubEnvironmentApprovalsBuilder();
    }

    public static GitHubEnvironmentApprovalsBuilder builder(final GitHubEnvironmentApprovals from) {
        return new GitHubEnvironmentApprovalsBuilder()
                .environments(from.environments())
                .state(from.state())
                .user(from.user())
                .comment(from.comment());
    }

    public GitHubEnvironmentApprovalsBuilder environments(final List<GitHubEnvironmentApprovalsEnvironment> environments) {
        this.environments = environments;
        return this;
    }

    public GitHubEnvironmentApprovalsBuilder state(final GitHubEnvironmentApprovalState state) {
        this.state = state;
        return this;
    }

    public GitHubEnvironmentApprovalsBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubEnvironmentApprovalsBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitHubEnvironmentApprovals build() {
        return new GitHubEnvironmentApprovals(environments, state, user, comment);
    }
}
