package io.github.piotr_janczukowicz.github.api.interactions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class InteractionsCatalogFixturesTest {

    @Test
    void interactionLimit_shouldEqualItsBuilderCopy() {
        final GitHubInteractionLimit fixture = InteractionsCatalogFixtures.interactionLimit();

        assertThat(GitHubInteractionLimitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void interactionLimitPullRequestBypassList_shouldEqualItsBuilderCopy() {
        final GitHubInteractionLimitPullRequestBypassList fixture =
                InteractionsCatalogFixtures.interactionLimitPullRequestBypassList();

        assertThat(GitHubInteractionLimitPullRequestBypassListBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void interactionLimitResponse_shouldEqualItsBuilderCopy() {
        final GitHubInteractionLimitResponse fixture = InteractionsCatalogFixtures.interactionLimitResponse();

        assertThat(GitHubInteractionLimitResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestCreationCap_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestCreationCap fixture = InteractionsCatalogFixtures.pullRequestCreationCap();

        assertThat(GitHubPullRequestCreationCapBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updatePullRequestCreationCapForOrgPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdatePullRequestCreationCapForOrgPayload fixture =
                InteractionsCatalogFixtures.updatePullRequestCreationCapForOrgPayload();

        assertThat(GitHubUpdatePullRequestCreationCapForOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
