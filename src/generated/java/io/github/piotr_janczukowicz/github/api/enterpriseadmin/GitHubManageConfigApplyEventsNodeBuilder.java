package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubManageConfigApplyEventsNodeBuilder {

    private String node;
    private String lastRequestId;
    private List<GitHubManageConfigApplyEventsNodeEvent> events;

    private GitHubManageConfigApplyEventsNodeBuilder() {}

    public static GitHubManageConfigApplyEventsNodeBuilder builder() {
        return new GitHubManageConfigApplyEventsNodeBuilder();
    }

    public static GitHubManageConfigApplyEventsNodeBuilder builder(final GitHubManageConfigApplyEventsNode from) {
        return new GitHubManageConfigApplyEventsNodeBuilder()
                .node(from.node())
                .lastRequestId(from.lastRequestId())
                .events(from.events());
    }

    public GitHubManageConfigApplyEventsNodeBuilder node(final String node) {
        this.node = node;
        return this;
    }

    public GitHubManageConfigApplyEventsNodeBuilder lastRequestId(final String lastRequestId) {
        this.lastRequestId = lastRequestId;
        return this;
    }

    public GitHubManageConfigApplyEventsNodeBuilder events(final List<GitHubManageConfigApplyEventsNodeEvent> events) {
        this.events = events;
        return this;
    }

    public GitHubManageConfigApplyEventsNode build() {
        return new GitHubManageConfigApplyEventsNode(node, lastRequestId, events);
    }
}
