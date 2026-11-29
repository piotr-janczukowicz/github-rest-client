package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrganizationExternalPropertyInstallationTest {

    @Test
    void constructor_shouldRefuseNull_whenDisplayNameIsNull() {
        final GitHubOrganizationExternalPropertyInstallationBuilder builder =
                GitHubOrganizationExternalPropertyInstallationBuilder.builder(
                                OrganizationsCatalogFixtures.organizationExternalPropertyInstallation())
                        .displayName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("displayName");
    }

    @Test
    void constructor_shouldRefuseNull_whenInstallationIsNull() {
        final GitHubOrganizationExternalPropertyInstallationBuilder builder =
                GitHubOrganizationExternalPropertyInstallationBuilder.builder(
                                OrganizationsCatalogFixtures.organizationExternalPropertyInstallation())
                        .installation(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("installation");
    }
}
