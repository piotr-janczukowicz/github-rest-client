package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DependencyGraphCatalogFixturesTest {

    @Test
    void checkLicenseComplianceForPackagesPayload_shouldEqualItsBuilderCopy() {
        final GitHubCheckLicenseComplianceForPackagesPayload fixture =
                DependencyGraphCatalogFixtures.checkLicenseComplianceForPackagesPayload();

        assertThat(GitHubCheckLicenseComplianceForPackagesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void checkLicenseComplianceForPackagesPurlResult_shouldEqualItsBuilderCopy() {
        final GitHubCheckLicenseComplianceForPackagesPurlResult fixture =
                DependencyGraphCatalogFixtures.checkLicenseComplianceForPackagesPurlResult();

        assertThat(GitHubCheckLicenseComplianceForPackagesPurlResultBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void checkLicenseComplianceForPackagesResponse_shouldEqualItsBuilderCopy() {
        final GitHubCheckLicenseComplianceForPackagesResponse fixture =
                DependencyGraphCatalogFixtures.checkLicenseComplianceForPackagesResponse();

        assertThat(GitHubCheckLicenseComplianceForPackagesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createRepositorySnapshotPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateRepositorySnapshotPayload fixture =
                DependencyGraphCatalogFixtures.createRepositorySnapshotPayload();

        assertThat(GitHubCreateRepositorySnapshotPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createRepositorySnapshotResponse_shouldEqualItsBuilderCopy() {
        final GitHubCreateRepositorySnapshotResponse fixture =
                DependencyGraphCatalogFixtures.createRepositorySnapshotResponse();

        assertThat(GitHubCreateRepositorySnapshotResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void dependency_shouldEqualItsBuilderCopy() {
        final GitHubDependency fixture = DependencyGraphCatalogFixtures.dependency();

        assertThat(GitHubDependencyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void dependencyGraphDiffEntry_shouldEqualItsBuilderCopy() {
        final GitHubDependencyGraphDiffEntry fixture = DependencyGraphCatalogFixtures.dependencyGraphDiffEntry();

        assertThat(GitHubDependencyGraphDiffEntryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void dependencyGraphDiffVulnerability_shouldEqualItsBuilderCopy() {
        final GitHubDependencyGraphDiffVulnerability fixture =
                DependencyGraphCatalogFixtures.dependencyGraphDiffVulnerability();

        assertThat(GitHubDependencyGraphDiffVulnerabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void dependencyGraphSpdxSbom_shouldEqualItsBuilderCopy() {
        final GitHubDependencyGraphSpdxSbom fixture = DependencyGraphCatalogFixtures.dependencyGraphSpdxSbom();

        assertThat(GitHubDependencyGraphSpdxSbomBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void diffRangeFilter_shouldEqualItsBuilderCopy() {
        final GitHubDiffRangeFilter fixture = DependencyGraphCatalogFixtures.diffRangeFilter();

        assertThat(GitHubDiffRangeFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void enterpriseLicensePolicyItem_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseLicensePolicyItem fixture = DependencyGraphCatalogFixtures.enterpriseLicensePolicyItem();

        assertThat(GitHubEnterpriseLicensePolicyItemBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseLicensePolicyItemLicense_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseLicensePolicyItemLicense fixture =
                DependencyGraphCatalogFixtures.enterpriseLicensePolicyItemLicense();

        assertThat(GitHubEnterpriseLicensePolicyItemLicenseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseLicensePolicyItemLicenses_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseLicensePolicyItemLicenses fixture =
                DependencyGraphCatalogFixtures.enterpriseLicensePolicyItemLicenses();

        assertThat(GitHubEnterpriseLicensePolicyItemLicensesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseLicensePolicyItemPackage_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseLicensePolicyItemPackage fixture =
                DependencyGraphCatalogFixtures.enterpriseLicensePolicyItemPackage();

        assertThat(GitHubEnterpriseLicensePolicyItemPackageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseLicensePolicyResponse_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseLicensePolicyResponse fixture =
                DependencyGraphCatalogFixtures.enterpriseLicensePolicyResponse();

        assertThat(GitHubEnterpriseLicensePolicyResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void generateSbomReportResponse_shouldEqualItsBuilderCopy() {
        final GitHubGenerateSbomReportResponse fixture = DependencyGraphCatalogFixtures.generateSbomReportResponse();

        assertThat(GitHubGenerateSbomReportResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manifest_shouldEqualItsBuilderCopy() {
        final GitHubManifest fixture = DependencyGraphCatalogFixtures.manifest();

        assertThat(GitHubManifestBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manifestFile_shouldEqualItsBuilderCopy() {
        final GitHubManifestFile fixture = DependencyGraphCatalogFixtures.manifestFile();

        assertThat(GitHubManifestFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void snapshotDetector_shouldEqualItsBuilderCopy() {
        final GitHubSnapshotDetector fixture = DependencyGraphCatalogFixtures.snapshotDetector();

        assertThat(GitHubSnapshotDetectorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void snapshotJob_shouldEqualItsBuilderCopy() {
        final GitHubSnapshotJob fixture = DependencyGraphCatalogFixtures.snapshotJob();

        assertThat(GitHubSnapshotJobBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void spdxSbom_shouldEqualItsBuilderCopy() {
        final GitHubSpdxSbom fixture = DependencyGraphCatalogFixtures.spdxSbom();

        assertThat(GitHubSpdxSbomBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void spdxSbomCreationInfo_shouldEqualItsBuilderCopy() {
        final GitHubSpdxSbomCreationInfo fixture = DependencyGraphCatalogFixtures.spdxSbomCreationInfo();

        assertThat(GitHubSpdxSbomCreationInfoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void spdxSbomExternalRef_shouldEqualItsBuilderCopy() {
        final GitHubSpdxSbomExternalRef fixture = DependencyGraphCatalogFixtures.spdxSbomExternalRef();

        assertThat(GitHubSpdxSbomExternalRefBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void spdxSbomPackage_shouldEqualItsBuilderCopy() {
        final GitHubSpdxSbomPackage fixture = DependencyGraphCatalogFixtures.spdxSbomPackage();

        assertThat(GitHubSpdxSbomPackageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void spdxSbomRelationship_shouldEqualItsBuilderCopy() {
        final GitHubSpdxSbomRelationship fixture = DependencyGraphCatalogFixtures.spdxSbomRelationship();

        assertThat(GitHubSpdxSbomRelationshipBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
