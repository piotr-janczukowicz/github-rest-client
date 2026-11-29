package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSyncEnterpriseInnersourceVulnerabilitiesPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenVulnerabilitiesIsNull() {
        final GitHubSyncEnterpriseInnersourceVulnerabilitiesPayloadBuilder builder =
                GitHubSyncEnterpriseInnersourceVulnerabilitiesPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.syncEnterpriseInnersourceVulnerabilitiesPayload())
                        .vulnerabilities(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("vulnerabilities");
    }

    @Test
    void constructor_shouldRefuse_whenVulnerabilitiesHasTooFewItems() {
        final GitHubSyncEnterpriseInnersourceVulnerabilitiesPayloadBuilder builder =
                GitHubSyncEnterpriseInnersourceVulnerabilitiesPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.syncEnterpriseInnersourceVulnerabilitiesPayload())
                        .vulnerabilities(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenVulnerabilitiesHasTooManyItems() {
        final GitHubSyncEnterpriseInnersourceVulnerabilitiesPayloadBuilder builder =
                GitHubSyncEnterpriseInnersourceVulnerabilitiesPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.syncEnterpriseInnersourceVulnerabilitiesPayload())
                        .vulnerabilities(Collections.nCopies(101, EnterpriseAdminCatalogFixtures.osvVulnerability()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyVulnerabilities_whenSourceChanges() {
        final List<GitHubOsvVulnerability> source =
                new ArrayList<>(List.of(EnterpriseAdminCatalogFixtures.osvVulnerability()));
        final GitHubSyncEnterpriseInnersourceVulnerabilitiesPayload value =
                GitHubSyncEnterpriseInnersourceVulnerabilitiesPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.syncEnterpriseInnersourceVulnerabilitiesPayload())
                        .vulnerabilities(source)
                        .build();

        source.clear();

        assertThat(value.vulnerabilities()).isEqualTo(List.of(EnterpriseAdminCatalogFixtures.osvVulnerability()));
    }
}
