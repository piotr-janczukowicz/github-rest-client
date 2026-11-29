package io.github.piotr_janczukowicz.github.api.checks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCheckSuitePreferenceTest {

    @Test
    void constructor_shouldRefuseNull_whenPreferencesIsNull() {
        final GitHubCheckSuitePreferenceBuilder builder = GitHubCheckSuitePreferenceBuilder.builder(
                        ChecksCatalogFixtures.checkSuitePreference())
                .preferences(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("preferences");
    }

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIsNull() {
        final GitHubCheckSuitePreferenceBuilder builder = GitHubCheckSuitePreferenceBuilder.builder(
                        ChecksCatalogFixtures.checkSuitePreference())
                .repository(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repository");
    }
}
