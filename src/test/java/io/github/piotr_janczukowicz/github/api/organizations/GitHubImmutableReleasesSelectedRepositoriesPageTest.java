package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubImmutableReleasesSelectedRepositoriesPageTest {

    @Test
    void constructor_shouldRefuseNull_whenRepositoriesIsNull() {
        final GitHubImmutableReleasesSelectedRepositoriesPageBuilder builder =
                GitHubImmutableReleasesSelectedRepositoriesPageBuilder.builder(
                                OrganizationsCatalogFixtures.immutableReleasesSelectedRepositoriesPage())
                        .repositories(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositories");
    }
}
