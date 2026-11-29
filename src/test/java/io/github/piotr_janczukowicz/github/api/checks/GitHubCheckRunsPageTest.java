package io.github.piotr_janczukowicz.github.api.checks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCheckRunsPageTest {

    @Test
    void constructor_shouldRefuseNull_whenCheckRunsIsNull() {
        final GitHubCheckRunsPageBuilder builder = GitHubCheckRunsPageBuilder.builder(
                        ChecksCatalogFixtures.checkRunsPage())
                .checkRuns(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("checkRuns");
    }
}
