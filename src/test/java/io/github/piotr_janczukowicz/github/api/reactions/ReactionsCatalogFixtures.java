package io.github.piotr_janczukowicz.github.api.reactions;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import java.time.Instant;

public final class ReactionsCatalogFixtures {

    private ReactionsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubCreateReactionForReleasePayload createReactionForReleasePayload() {
        return GitHubCreateReactionForReleasePayloadBuilder.builder()
                .content(GitHubReleaseReactionContent.PLUS_ONE)
                .build();
    }

    public static GitHubCreateReactionPayload createReactionPayload() {
        return GitHubCreateReactionPayloadBuilder.builder()
                .content(GitHubReactionContent.PLUS_ONE)
                .build();
    }

    public static GitHubListReactionsFilter listReactionsFilter() {
        return GitHubListReactionsFilterBuilder.builder()
                .content(GitHubReactionContent.PLUS_ONE)
                .build();
    }

    public static GitHubListReactionsForReleaseFilter listReactionsForReleaseFilter() {
        return GitHubListReactionsForReleaseFilterBuilder.builder()
                .content(GitHubReleaseReactionContent.PLUS_ONE)
                .build();
    }

    public static GitHubReaction reaction() {
        return GitHubReactionBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDg6UmVhY3Rpb24x")
                .user(CommonCatalogFixtures.simpleUser())
                .content(GitHubReactionContent.PLUS_ONE)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }
}
