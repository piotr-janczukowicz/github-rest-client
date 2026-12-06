package io.github.piotr_janczukowicz.github.api.interactions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class InteractionsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenInteractionLimitIsCopied() {
        final GitHubInteractionLimit fixture = InteractionsCatalogFixtures.interactionLimit();

        assertThat(GitHubInteractionLimitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInteractionLimitPullRequestBypassListIsCopied() {
        final GitHubInteractionLimitPullRequestBypassList fixture =
                InteractionsCatalogFixtures.interactionLimitPullRequestBypassList();

        assertThat(GitHubInteractionLimitPullRequestBypassListBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInteractionLimitResponseIsCopied() {
        final GitHubInteractionLimitResponse fixture = InteractionsCatalogFixtures.interactionLimitResponse();

        assertThat(GitHubInteractionLimitResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestCreationCapIsCopied() {
        final GitHubPullRequestCreationCap fixture = InteractionsCatalogFixtures.pullRequestCreationCap();

        assertThat(GitHubPullRequestCreationCapBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePullRequestCreationCapForOrgPayloadIsCopied() {
        final GitHubUpdatePullRequestCreationCapForOrgPayload fixture =
                InteractionsCatalogFixtures.updatePullRequestCreationCapForOrgPayload();

        assertThat(GitHubUpdatePullRequestCreationCapForOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
