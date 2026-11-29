package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubNetworkConfigurationsPageTest {

    @Test
    void constructor_shouldRefuseNull_whenNetworkConfigurationsIsNull() {
        final GitHubNetworkConfigurationsPageBuilder builder = GitHubNetworkConfigurationsPageBuilder.builder(
                        OrganizationsCatalogFixtures.networkConfigurationsPage())
                .networkConfigurations(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("networkConfigurations");
    }
}
