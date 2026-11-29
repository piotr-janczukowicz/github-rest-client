package io.github.piotr_janczukowicz.github.api.privateregistries;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PrivateRegistriesCatalogFixturesTest {

    @Test
    void createOrgPrivateRegistryPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrgPrivateRegistryPayload fixture =
                PrivateRegistriesCatalogFixtures.createOrgPrivateRegistryPayload();

        assertThat(GitHubCreateOrgPrivateRegistryPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void orgPrivateRegistryConfiguration_shouldEqualItsBuilderCopy() {
        final GitHubOrgPrivateRegistryConfiguration fixture =
                PrivateRegistriesCatalogFixtures.orgPrivateRegistryConfiguration();

        assertThat(GitHubOrgPrivateRegistryConfigurationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void orgPrivateRegistryConfigurationWithSelectedRepositories_shouldEqualItsBuilderCopy() {
        final GitHubOrgPrivateRegistryConfigurationWithSelectedRepositories fixture =
                PrivateRegistriesCatalogFixtures.orgPrivateRegistryConfigurationWithSelectedRepositories();

        assertThat(GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void orgPrivateRegistryConfigurationsPage_shouldEqualItsBuilderCopy() {
        final GitHubOrgPrivateRegistryConfigurationsPage fixture =
                PrivateRegistriesCatalogFixtures.orgPrivateRegistryConfigurationsPage();

        assertThat(GitHubOrgPrivateRegistryConfigurationsPageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void privateRegistriesPublicKey_shouldEqualItsBuilderCopy() {
        final GitHubPrivateRegistriesPublicKey fixture = PrivateRegistriesCatalogFixtures.privateRegistriesPublicKey();

        assertThat(GitHubPrivateRegistriesPublicKeyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrgPrivateRegistryPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateOrgPrivateRegistryPayload fixture =
                PrivateRegistriesCatalogFixtures.updateOrgPrivateRegistryPayload();

        assertThat(GitHubUpdateOrgPrivateRegistryPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
