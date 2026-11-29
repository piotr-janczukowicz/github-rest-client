package io.github.piotr_janczukowicz.github.api.activity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubStargazerHistoryTest {

    @Test
    void constructor_shouldRefuseNull_whenDaysIsNull() {
        final GitHubStargazerHistoryBuilder builder = GitHubStargazerHistoryBuilder.builder(
                        ActivityCatalogFixtures.stargazerHistory())
                .days(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("days");
    }
}
