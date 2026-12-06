package io.github.piotr_janczukowicz.github.api.meta;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MetaCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenApiOverviewIsCopied() {
        final GitHubApiOverview fixture = MetaCatalogFixtures.apiOverview();

        assertThat(GitHubApiOverviewBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApiOverviewActionsInboundIsCopied() {
        final GitHubApiOverviewActionsInbound fixture = MetaCatalogFixtures.apiOverviewActionsInbound();

        assertThat(GitHubApiOverviewActionsInboundBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApiOverviewArtifactAttestationsIsCopied() {
        final GitHubApiOverviewArtifactAttestations fixture = MetaCatalogFixtures.apiOverviewArtifactAttestations();

        assertThat(GitHubApiOverviewArtifactAttestationsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApiOverviewDomainsIsCopied() {
        final GitHubApiOverviewDomains fixture = MetaCatalogFixtures.apiOverviewDomains();

        assertThat(GitHubApiOverviewDomainsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApiRootIsCopied() {
        final GitHubApiRoot fixture = MetaCatalogFixtures.apiRoot();

        assertThat(GitHubApiRootBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetOctocatFilterIsCopied() {
        final GitHubGetOctocatFilter fixture = MetaCatalogFixtures.getOctocatFilter();

        assertThat(GitHubGetOctocatFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSshKeyFingerprintsIsCopied() {
        final GitHubSshKeyFingerprints fixture = MetaCatalogFixtures.sshKeyFingerprints();

        assertThat(GitHubSshKeyFingerprintsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
