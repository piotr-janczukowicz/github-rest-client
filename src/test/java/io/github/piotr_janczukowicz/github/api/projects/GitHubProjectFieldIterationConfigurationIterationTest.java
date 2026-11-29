package io.github.piotr_janczukowicz.github.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProjectFieldIterationConfigurationIterationTest {

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitHubProjectFieldIterationConfigurationIterationBuilder builder =
                GitHubProjectFieldIterationConfigurationIterationBuilder.builder(
                                ProjectsCatalogFixtures.projectFieldIterationConfigurationIteration())
                        .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }

    @Test
    void constructor_shouldRefuseNull_whenStartDateIsNull() {
        final GitHubProjectFieldIterationConfigurationIterationBuilder builder =
                GitHubProjectFieldIterationConfigurationIterationBuilder.builder(
                                ProjectsCatalogFixtures.projectFieldIterationConfigurationIteration())
                        .startDate(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("startDate");
    }
}
