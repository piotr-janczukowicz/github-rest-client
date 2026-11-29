package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAdvisoryIdentifierTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final GitHubAdvisoryIdentifierBuilder builder = GitHubAdvisoryIdentifierBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.advisoryIdentifier())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final GitHubAdvisoryIdentifierBuilder builder = GitHubAdvisoryIdentifierBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.advisoryIdentifier())
                .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
