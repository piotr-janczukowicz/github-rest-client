package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DependencyGraphCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCheckLicenseComplianceForPackagesPayloadIsCopied() {
        final GitHubCheckLicenseComplianceForPackagesPayload fixture =
                DependencyGraphCatalogFixtures.checkLicenseComplianceForPackagesPayload();

        assertThat(GitHubCheckLicenseComplianceForPackagesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckLicenseComplianceForPackagesPurlResultIsCopied() {
        final GitHubCheckLicenseComplianceForPackagesPurlResult fixture =
                DependencyGraphCatalogFixtures.checkLicenseComplianceForPackagesPurlResult();

        assertThat(GitHubCheckLicenseComplianceForPackagesPurlResultBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckLicenseComplianceForPackagesResponseIsCopied() {
        final GitHubCheckLicenseComplianceForPackagesResponse fixture =
                DependencyGraphCatalogFixtures.checkLicenseComplianceForPackagesResponse();

        assertThat(GitHubCheckLicenseComplianceForPackagesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepositorySnapshotPayloadIsCopied() {
        final GitHubCreateRepositorySnapshotPayload fixture =
                DependencyGraphCatalogFixtures.createRepositorySnapshotPayload();

        assertThat(GitHubCreateRepositorySnapshotPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepositorySnapshotResponseIsCopied() {
        final GitHubCreateRepositorySnapshotResponse fixture =
                DependencyGraphCatalogFixtures.createRepositorySnapshotResponse();

        assertThat(GitHubCreateRepositorySnapshotResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependencyIsCopied() {
        final GitHubDependency fixture = DependencyGraphCatalogFixtures.dependency();

        assertThat(GitHubDependencyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependencyGraphDiffEntryIsCopied() {
        final GitHubDependencyGraphDiffEntry fixture = DependencyGraphCatalogFixtures.dependencyGraphDiffEntry();

        assertThat(GitHubDependencyGraphDiffEntryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependencyGraphDiffVulnerabilityIsCopied() {
        final GitHubDependencyGraphDiffVulnerability fixture =
                DependencyGraphCatalogFixtures.dependencyGraphDiffVulnerability();

        assertThat(GitHubDependencyGraphDiffVulnerabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependencyGraphSpdxSbomIsCopied() {
        final GitHubDependencyGraphSpdxSbom fixture = DependencyGraphCatalogFixtures.dependencyGraphSpdxSbom();

        assertThat(GitHubDependencyGraphSpdxSbomBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiffRangeFilterIsCopied() {
        final GitHubDiffRangeFilter fixture = DependencyGraphCatalogFixtures.diffRangeFilter();

        assertThat(GitHubDiffRangeFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseLicensePolicyItemIsCopied() {
        final GitHubEnterpriseLicensePolicyItem fixture = DependencyGraphCatalogFixtures.enterpriseLicensePolicyItem();

        assertThat(GitHubEnterpriseLicensePolicyItemBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseLicensePolicyItemLicenseIsCopied() {
        final GitHubEnterpriseLicensePolicyItemLicense fixture =
                DependencyGraphCatalogFixtures.enterpriseLicensePolicyItemLicense();

        assertThat(GitHubEnterpriseLicensePolicyItemLicenseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseLicensePolicyItemLicensesIsCopied() {
        final GitHubEnterpriseLicensePolicyItemLicenses fixture =
                DependencyGraphCatalogFixtures.enterpriseLicensePolicyItemLicenses();

        assertThat(GitHubEnterpriseLicensePolicyItemLicensesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseLicensePolicyItemPackageIsCopied() {
        final GitHubEnterpriseLicensePolicyItemPackage fixture =
                DependencyGraphCatalogFixtures.enterpriseLicensePolicyItemPackage();

        assertThat(GitHubEnterpriseLicensePolicyItemPackageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseLicensePolicyResponseIsCopied() {
        final GitHubEnterpriseLicensePolicyResponse fixture =
                DependencyGraphCatalogFixtures.enterpriseLicensePolicyResponse();

        assertThat(GitHubEnterpriseLicensePolicyResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGenerateSbomReportResponseIsCopied() {
        final GitHubGenerateSbomReportResponse fixture = DependencyGraphCatalogFixtures.generateSbomReportResponse();

        assertThat(GitHubGenerateSbomReportResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManifestIsCopied() {
        final GitHubManifest fixture = DependencyGraphCatalogFixtures.manifest();

        assertThat(GitHubManifestBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManifestFileIsCopied() {
        final GitHubManifestFile fixture = DependencyGraphCatalogFixtures.manifestFile();

        assertThat(GitHubManifestFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnapshotDetectorIsCopied() {
        final GitHubSnapshotDetector fixture = DependencyGraphCatalogFixtures.snapshotDetector();

        assertThat(GitHubSnapshotDetectorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnapshotJobIsCopied() {
        final GitHubSnapshotJob fixture = DependencyGraphCatalogFixtures.snapshotJob();

        assertThat(GitHubSnapshotJobBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSpdxSbomIsCopied() {
        final GitHubSpdxSbom fixture = DependencyGraphCatalogFixtures.spdxSbom();

        assertThat(GitHubSpdxSbomBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSpdxSbomCreationInfoIsCopied() {
        final GitHubSpdxSbomCreationInfo fixture = DependencyGraphCatalogFixtures.spdxSbomCreationInfo();

        assertThat(GitHubSpdxSbomCreationInfoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSpdxSbomExternalRefIsCopied() {
        final GitHubSpdxSbomExternalRef fixture = DependencyGraphCatalogFixtures.spdxSbomExternalRef();

        assertThat(GitHubSpdxSbomExternalRefBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSpdxSbomPackageIsCopied() {
        final GitHubSpdxSbomPackage fixture = DependencyGraphCatalogFixtures.spdxSbomPackage();

        assertThat(GitHubSpdxSbomPackageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSpdxSbomRelationshipIsCopied() {
        final GitHubSpdxSbomRelationship fixture = DependencyGraphCatalogFixtures.spdxSbomRelationship();

        assertThat(GitHubSpdxSbomRelationshipBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
