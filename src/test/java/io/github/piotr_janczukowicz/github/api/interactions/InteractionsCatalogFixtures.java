package io.github.piotr_janczukowicz.github.api.interactions;

import java.time.Instant;
import java.util.List;

public final class InteractionsCatalogFixtures {

    private InteractionsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubInteractionLimit interactionLimit() {
        return GitHubInteractionLimitBuilder.builder()
                .limit(GitHubInteractionGroup.EXISTING_USERS)
                .expiry(GitHubInteractionExpiry.ONE_DAY)
                .build();
    }

    public static GitHubInteractionLimitPullRequestBypassList interactionLimitPullRequestBypassList() {
        return GitHubInteractionLimitPullRequestBypassListBuilder.builder()
                .users(List.of("user"))
                .build();
    }

    public static GitHubInteractionLimitResponse interactionLimitResponse() {
        return GitHubInteractionLimitResponseBuilder.builder()
                .limit(GitHubInteractionGroup.EXISTING_USERS)
                .origin("repository")
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubPullRequestCreationCap pullRequestCreationCap() {
        return GitHubPullRequestCreationCapBuilder.builder()
                .enabled(true)
                .maxOpenPullRequests(1)
                .includeDrafts(true)
                .build();
    }

    public static GitHubUpdatePullRequestCreationCapForOrgPayload updatePullRequestCreationCapForOrgPayload() {
        return GitHubUpdatePullRequestCreationCapForOrgPayloadBuilder.builder()
                .enabled(true)
                .maxOpenPullRequests(1)
                .includeDrafts(true)
                .build();
    }
}
