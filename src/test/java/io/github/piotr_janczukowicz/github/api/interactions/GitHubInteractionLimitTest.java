package io.github.piotr_janczukowicz.github.api.interactions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubInteractionLimitTest {

    @Test
    void constructor_shouldRefuseNull_whenLimitIsNull() {
        final GitHubInteractionLimitBuilder builder = GitHubInteractionLimitBuilder.builder(
                        InteractionsCatalogFixtures.interactionLimit())
                .limit(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("limit");
    }
}
