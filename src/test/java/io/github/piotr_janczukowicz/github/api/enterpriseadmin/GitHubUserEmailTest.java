package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUserEmailTest {

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final GitHubUserEmailBuilder builder = GitHubUserEmailBuilder.builder(
                        EnterpriseAdminCatalogFixtures.userEmail())
                .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final GitHubUserEmailBuilder builder = GitHubUserEmailBuilder.builder(
                        EnterpriseAdminCatalogFixtures.userEmail())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }
}
