package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAdvisoryCweTest {

    @Test
    void constructor_shouldRefuseNull_whenCweIdIsNull() {
        final GitHubAdvisoryCweBuilder builder = GitHubAdvisoryCweBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.advisoryCwe())
                .cweId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("cweId");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubAdvisoryCweBuilder builder = GitHubAdvisoryCweBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.advisoryCwe())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }
}
