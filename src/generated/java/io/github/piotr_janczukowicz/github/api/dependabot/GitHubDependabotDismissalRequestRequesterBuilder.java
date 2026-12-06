package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDependabotDismissalRequestRequesterBuilder {

    private Long actorId;
    private String actorName;

    private GitHubDependabotDismissalRequestRequesterBuilder() {}

    public static GitHubDependabotDismissalRequestRequesterBuilder builder() {
        return new GitHubDependabotDismissalRequestRequesterBuilder();
    }

    public static GitHubDependabotDismissalRequestRequesterBuilder builder(final GitHubDependabotDismissalRequestRequester from) {
        return new GitHubDependabotDismissalRequestRequesterBuilder()
                .actorId(from.actorId())
                .actorName(from.actorName());
    }

    public GitHubDependabotDismissalRequestRequesterBuilder actorId(final Long actorId) {
        this.actorId = actorId;
        return this;
    }

    public GitHubDependabotDismissalRequestRequesterBuilder actorName(final String actorName) {
        this.actorName = actorName;
        return this;
    }

    public GitHubDependabotDismissalRequestRequester build() {
        return new GitHubDependabotDismissalRequestRequester(actorId, actorName);
    }
}
