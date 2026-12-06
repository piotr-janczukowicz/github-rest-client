package io.github.piotr_janczukowicz.github.api.reactions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateReactionForReleasePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenContentIsNull() {
        final GitHubCreateReactionForReleasePayloadBuilder builder =
                GitHubCreateReactionForReleasePayloadBuilder.builder(
                                ReactionsCatalogFixtures.createReactionForReleasePayload())
                        .content(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("content");
    }
}
