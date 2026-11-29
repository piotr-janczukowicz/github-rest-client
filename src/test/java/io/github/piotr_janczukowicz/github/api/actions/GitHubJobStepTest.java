package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubJobStepTest {

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final GitHubJobStepBuilder builder =
                GitHubJobStepBuilder.builder(ActionsCatalogFixtures.jobStep()).status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubJobStepBuilder builder =
                GitHubJobStepBuilder.builder(ActionsCatalogFixtures.jobStep()).name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }
}
