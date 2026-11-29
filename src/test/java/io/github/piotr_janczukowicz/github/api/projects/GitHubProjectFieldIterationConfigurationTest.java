package io.github.piotr_janczukowicz.github.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProjectFieldIterationConfigurationTest {

    @Test
    void constructor_shouldRefuseNull_whenStartDateIsNull() {
        final GitHubProjectFieldIterationConfigurationBuilder builder =
                GitHubProjectFieldIterationConfigurationBuilder.builder(
                                ProjectsCatalogFixtures.projectFieldIterationConfiguration())
                        .startDate(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("startDate");
    }

    @Test
    void constructor_shouldCopyIterations_whenSourceChanges() {
        final List<GitHubProjectFieldIterationConfigurationIteration> source =
                new ArrayList<>(List.of(ProjectsCatalogFixtures.projectFieldIterationConfigurationIteration()));
        final GitHubProjectFieldIterationConfiguration value = GitHubProjectFieldIterationConfigurationBuilder.builder(
                        ProjectsCatalogFixtures.projectFieldIterationConfiguration())
                .iterations(source)
                .build();

        source.clear();

        assertThat(value.iterations())
                .isEqualTo(List.of(ProjectsCatalogFixtures.projectFieldIterationConfigurationIteration()));
    }
}
