package io.github.piotr_janczukowicz.github.api.privateregistries;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PrivateRegistriesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrgPrivateRegistryPayloadIsCopied() {
        final GitHubCreateOrgPrivateRegistryPayload fixture =
                PrivateRegistriesCatalogFixtures.createOrgPrivateRegistryPayload();

        assertThat(GitHubCreateOrgPrivateRegistryPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrgPrivateRegistryConfigurationIsCopied() {
        final GitHubOrgPrivateRegistryConfiguration fixture =
                PrivateRegistriesCatalogFixtures.orgPrivateRegistryConfiguration();

        assertThat(GitHubOrgPrivateRegistryConfigurationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrgPrivateRegistryConfigurationWithSelectedRepositoriesIsCopied() {
        final GitHubOrgPrivateRegistryConfigurationWithSelectedRepositories fixture =
                PrivateRegistriesCatalogFixtures.orgPrivateRegistryConfigurationWithSelectedRepositories();

        assertThat(GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrgPrivateRegistryConfigurationsPageIsCopied() {
        final GitHubOrgPrivateRegistryConfigurationsPage fixture =
                PrivateRegistriesCatalogFixtures.orgPrivateRegistryConfigurationsPage();

        assertThat(GitHubOrgPrivateRegistryConfigurationsPageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPrivateRegistriesPublicKeyIsCopied() {
        final GitHubPrivateRegistriesPublicKey fixture = PrivateRegistriesCatalogFixtures.privateRegistriesPublicKey();

        assertThat(GitHubPrivateRegistriesPublicKeyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrgPrivateRegistryPayloadIsCopied() {
        final GitHubUpdateOrgPrivateRegistryPayload fixture =
                PrivateRegistriesCatalogFixtures.updateOrgPrivateRegistryPayload();

        assertThat(GitHubUpdateOrgPrivateRegistryPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
