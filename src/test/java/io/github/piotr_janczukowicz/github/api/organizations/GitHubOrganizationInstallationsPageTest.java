package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrganizationInstallationsPageTest {

    @Test
    void constructor_shouldRefuseNull_whenInstallationsIsNull() {
        final GitHubOrganizationInstallationsPageBuilder builder = GitHubOrganizationInstallationsPageBuilder.builder(
                        OrganizationsCatalogFixtures.organizationInstallationsPage())
                .installations(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("installations");
    }
}
