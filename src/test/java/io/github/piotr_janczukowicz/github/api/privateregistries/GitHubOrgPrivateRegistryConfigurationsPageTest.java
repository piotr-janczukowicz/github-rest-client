package io.github.piotr_janczukowicz.github.api.privateregistries;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrgPrivateRegistryConfigurationsPageTest {

    @Test
    void constructor_shouldRefuseNull_whenConfigurationsIsNull() {
        final GitHubOrgPrivateRegistryConfigurationsPageBuilder builder =
                GitHubOrgPrivateRegistryConfigurationsPageBuilder.builder(
                                PrivateRegistriesCatalogFixtures.orgPrivateRegistryConfigurationsPage())
                        .configurations(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("configurations");
    }
}
