package io.github.piotr_janczukowicz.github.api.reactions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ReactionsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreateReactionForReleasePayloadIsCopied() {
        final GitHubCreateReactionForReleasePayload fixture =
                ReactionsCatalogFixtures.createReactionForReleasePayload();

        assertThat(GitHubCreateReactionForReleasePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateReactionPayloadIsCopied() {
        final GitHubCreateReactionPayload fixture = ReactionsCatalogFixtures.createReactionPayload();

        assertThat(GitHubCreateReactionPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListReactionsFilterIsCopied() {
        final GitHubListReactionsFilter fixture = ReactionsCatalogFixtures.listReactionsFilter();

        assertThat(GitHubListReactionsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListReactionsForReleaseFilterIsCopied() {
        final GitHubListReactionsForReleaseFilter fixture = ReactionsCatalogFixtures.listReactionsForReleaseFilter();

        assertThat(GitHubListReactionsForReleaseFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReactionIsCopied() {
        final GitHubReaction fixture = ReactionsCatalogFixtures.reaction();

        assertThat(GitHubReactionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
