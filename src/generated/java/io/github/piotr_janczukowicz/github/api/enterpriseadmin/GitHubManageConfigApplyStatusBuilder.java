package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubManageConfigApplyStatusBuilder {

    private Boolean running;
    private Boolean successful;
    private List<GitHubManageConfigApplyStatusNode> nodes;

    private GitHubManageConfigApplyStatusBuilder() {}

    public static GitHubManageConfigApplyStatusBuilder builder() {
        return new GitHubManageConfigApplyStatusBuilder();
    }

    public static GitHubManageConfigApplyStatusBuilder builder(final GitHubManageConfigApplyStatus from) {
        return new GitHubManageConfigApplyStatusBuilder()
                .running(from.running())
                .successful(from.successful())
                .nodes(from.nodes());
    }

    public GitHubManageConfigApplyStatusBuilder running(final Boolean running) {
        this.running = running;
        return this;
    }

    public GitHubManageConfigApplyStatusBuilder successful(final Boolean successful) {
        this.successful = successful;
        return this;
    }

    public GitHubManageConfigApplyStatusBuilder nodes(final List<GitHubManageConfigApplyStatusNode> nodes) {
        this.nodes = nodes;
        return this;
    }

    public GitHubManageConfigApplyStatus build() {
        return new GitHubManageConfigApplyStatus(running, successful, nodes);
    }
}
