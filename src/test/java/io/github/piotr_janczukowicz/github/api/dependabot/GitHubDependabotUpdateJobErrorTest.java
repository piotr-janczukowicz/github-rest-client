package io.github.piotr_janczukowicz.github.api.dependabot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDependabotUpdateJobErrorTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final GitHubDependabotUpdateJobErrorBuilder builder = GitHubDependabotUpdateJobErrorBuilder.builder(
                        DependabotCatalogFixtures.dependabotUpdateJobError())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void constructor_shouldRefuseNull_whenMessageIsNull() {
        final GitHubDependabotUpdateJobErrorBuilder builder = GitHubDependabotUpdateJobErrorBuilder.builder(
                        DependabotCatalogFixtures.dependabotUpdateJobError())
                .message(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("message");
    }
}
