package io.github.piotr_janczukowicz.github.api.meta;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MetaCatalogFixturesTest {

    @Test
    void apiOverview_shouldEqualItsBuilderCopy() {
        final GitHubApiOverview fixture = MetaCatalogFixtures.apiOverview();

        assertThat(GitHubApiOverviewBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void apiOverviewActionsInbound_shouldEqualItsBuilderCopy() {
        final GitHubApiOverviewActionsInbound fixture = MetaCatalogFixtures.apiOverviewActionsInbound();

        assertThat(GitHubApiOverviewActionsInboundBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void apiOverviewArtifactAttestations_shouldEqualItsBuilderCopy() {
        final GitHubApiOverviewArtifactAttestations fixture = MetaCatalogFixtures.apiOverviewArtifactAttestations();

        assertThat(GitHubApiOverviewArtifactAttestationsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void apiOverviewDomains_shouldEqualItsBuilderCopy() {
        final GitHubApiOverviewDomains fixture = MetaCatalogFixtures.apiOverviewDomains();

        assertThat(GitHubApiOverviewDomainsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void apiRoot_shouldEqualItsBuilderCopy() {
        final GitHubApiRoot fixture = MetaCatalogFixtures.apiRoot();

        assertThat(GitHubApiRootBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getOctocatFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetOctocatFilter fixture = MetaCatalogFixtures.getOctocatFilter();

        assertThat(GitHubGetOctocatFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void sshKeyFingerprints_shouldEqualItsBuilderCopy() {
        final GitHubSshKeyFingerprints fixture = MetaCatalogFixtures.sshKeyFingerprints();

        assertThat(GitHubSshKeyFingerprintsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
