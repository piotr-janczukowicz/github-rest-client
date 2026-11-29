package io.github.piotr_janczukowicz.github.api.reactions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ReactionsCatalogFixturesTest {

    @Test
    void createForCommitCommentPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateForCommitCommentPayload fixture = ReactionsCatalogFixtures.createForCommitCommentPayload();

        assertThat(GitHubCreateForCommitCommentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createForReleasePayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateForReleasePayload fixture = ReactionsCatalogFixtures.createForReleasePayload();

        assertThat(GitHubCreateForReleasePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listForCommitCommentFilter_shouldEqualItsBuilderCopy() {
        final GitHubListForCommitCommentFilter fixture = ReactionsCatalogFixtures.listForCommitCommentFilter();

        assertThat(GitHubListForCommitCommentFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listForReleaseFilter_shouldEqualItsBuilderCopy() {
        final GitHubListForReleaseFilter fixture = ReactionsCatalogFixtures.listForReleaseFilter();

        assertThat(GitHubListForReleaseFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void reaction_shouldEqualItsBuilderCopy() {
        final GitHubReaction fixture = ReactionsCatalogFixtures.reaction();

        assertThat(GitHubReactionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
