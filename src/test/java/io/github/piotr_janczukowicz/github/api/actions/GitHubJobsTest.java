package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubJobsTest {

    @Test
    void constructor_shouldRefuseNull_whenJobsIsNull() {
        final GitHubJobsBuilder builder =
                GitHubJobsBuilder.builder(ActionsCatalogFixtures.jobs()).jobs(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("jobs");
    }
}
