package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubManageConfigApplyEventsBuilder {

    private List<GitHubManageConfigApplyEventsNode> nodes;

    private GitHubManageConfigApplyEventsBuilder() {}

    public static GitHubManageConfigApplyEventsBuilder builder() {
        return new GitHubManageConfigApplyEventsBuilder();
    }

    public static GitHubManageConfigApplyEventsBuilder builder(final GitHubManageConfigApplyEvents from) {
        return new GitHubManageConfigApplyEventsBuilder()
                .nodes(from.nodes());
    }

    public GitHubManageConfigApplyEventsBuilder nodes(final List<GitHubManageConfigApplyEventsNode> nodes) {
        this.nodes = nodes;
        return this;
    }

    public GitHubManageConfigApplyEvents build() {
        return new GitHubManageConfigApplyEvents(nodes);
    }
}
