package io.github.piotr_janczukowicz.github.api.interactions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdatePullRequestCreationCapForOrgPayloadBuilder {

    private boolean enabled;
    private Integer maxOpenPullRequests;
    private Boolean includeDrafts;

    private GitHubUpdatePullRequestCreationCapForOrgPayloadBuilder() {}

    public static GitHubUpdatePullRequestCreationCapForOrgPayloadBuilder builder() {
        return new GitHubUpdatePullRequestCreationCapForOrgPayloadBuilder();
    }

    public static GitHubUpdatePullRequestCreationCapForOrgPayloadBuilder builder(final GitHubUpdatePullRequestCreationCapForOrgPayload from) {
        return new GitHubUpdatePullRequestCreationCapForOrgPayloadBuilder()
                .enabled(from.enabled())
                .maxOpenPullRequests(from.maxOpenPullRequests())
                .includeDrafts(from.includeDrafts());
    }

    public GitHubUpdatePullRequestCreationCapForOrgPayloadBuilder enabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubUpdatePullRequestCreationCapForOrgPayloadBuilder maxOpenPullRequests(final Integer maxOpenPullRequests) {
        this.maxOpenPullRequests = maxOpenPullRequests;
        return this;
    }

    public GitHubUpdatePullRequestCreationCapForOrgPayloadBuilder includeDrafts(final Boolean includeDrafts) {
        this.includeDrafts = includeDrafts;
        return this;
    }

    public GitHubUpdatePullRequestCreationCapForOrgPayload build() {
        return new GitHubUpdatePullRequestCreationCapForOrgPayload(enabled, maxOpenPullRequests, includeDrafts);
    }
}
