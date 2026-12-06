package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPushRuleBypassRequestRequesterBuilder {

    private Long actorId;
    private String actorName;

    private GitHubPushRuleBypassRequestRequesterBuilder() {}

    public static GitHubPushRuleBypassRequestRequesterBuilder builder() {
        return new GitHubPushRuleBypassRequestRequesterBuilder();
    }

    public static GitHubPushRuleBypassRequestRequesterBuilder builder(final GitHubPushRuleBypassRequestRequester from) {
        return new GitHubPushRuleBypassRequestRequesterBuilder()
                .actorId(from.actorId())
                .actorName(from.actorName());
    }

    public GitHubPushRuleBypassRequestRequesterBuilder actorId(final Long actorId) {
        this.actorId = actorId;
        return this;
    }

    public GitHubPushRuleBypassRequestRequesterBuilder actorName(final String actorName) {
        this.actorName = actorName;
        return this;
    }

    public GitHubPushRuleBypassRequestRequester build() {
        return new GitHubPushRuleBypassRequestRequester(actorId, actorName);
    }
}
