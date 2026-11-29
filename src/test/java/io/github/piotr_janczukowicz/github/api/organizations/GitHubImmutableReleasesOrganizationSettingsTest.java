package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubImmutableReleasesOrganizationSettingsTest {

    @Test
    void constructor_shouldRefuseNull_whenEnforcedRepositoriesIsNull() {
        final GitHubImmutableReleasesOrganizationSettingsBuilder builder =
                GitHubImmutableReleasesOrganizationSettingsBuilder.builder(
                                OrganizationsCatalogFixtures.immutableReleasesOrganizationSettings())
                        .enforcedRepositories(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enforcedRepositories");
    }
}
