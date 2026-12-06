package io.github.piotr_janczukowicz.github.api.dependencygraph;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class DependencyGraphCatalogFixtures {

    private DependencyGraphCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubCheckLicenseComplianceForPackagesPayload checkLicenseComplianceForPackagesPayload() {
        return GitHubCheckLicenseComplianceForPackagesPayloadBuilder.builder()
                .purls(List.of("purl"))
                .build();
    }

    public static GitHubCheckLicenseComplianceForPackagesPurlResult checkLicenseComplianceForPackagesPurlResult() {
        return GitHubCheckLicenseComplianceForPackagesPurlResultBuilder.builder()
                .status(GitHubCheckLicenseComplianceForPackagesPurlResultStatus.ALLOWED)
                .license("license")
                .reason(GitHubCheckLicenseComplianceForPackagesPurlResultReason.ALLOWED_LICENSE)
                .build();
    }

    public static GitHubCheckLicenseComplianceForPackagesResponse checkLicenseComplianceForPackagesResponse() {
        return GitHubCheckLicenseComplianceForPackagesResponseBuilder.builder()
                .purls(Map.of("key", checkLicenseComplianceForPackagesPurlResult()))
                .build();
    }

    public static GitHubCreateRepositorySnapshotPayload createRepositorySnapshotPayload() {
        return GitHubCreateRepositorySnapshotPayloadBuilder.builder()
                .version(1)
                .job(snapshotJob())
                .sha("ddc951f4b1293222421f2c8df679786153acf689")
                .ref("refs/heads/main")
                .detector(snapshotDetector())
                .metadata(Map.of("key", "text"))
                .manifests(Map.of("key", manifest()))
                .scanned(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubCreateRepositorySnapshotResponse createRepositorySnapshotResponse() {
        return GitHubCreateRepositorySnapshotResponseBuilder.builder()
                .id(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .result("result")
                .message("message")
                .build();
    }

    public static GitHubDependency dependency() {
        return GitHubDependencyBuilder.builder()
                .packageUrl("pkg:/npm/%40actions/http-client@1.0.11")
                .metadata(Map.of("key", "text"))
                .relationship(GitHubDependencyRelationship.DIRECT)
                .scope(GitHubDependencyScope.RUNTIME)
                .dependencies(List.of("dependency"))
                .build();
    }

    public static GitHubDependencyGraphDiffEntry dependencyGraphDiffEntry() {
        return GitHubDependencyGraphDiffEntryBuilder.builder()
                .changeType(GitHubDependencyGraphDiffChangeType.ADDED)
                .manifest("path/to/package-lock.json")
                .ecosystem("npm")
                .name("@actions/core")
                .version("1.0.0")
                .packageUrl("pkg:/npm/%40actions/core@1.1.0")
                .license("MIT")
                .sourceRepositoryUrl("https://github.com/github/actions")
                .vulnerabilities(List.of(dependencyGraphDiffVulnerability()))
                .scope(GitHubDependencyGraphDiffScope.UNKNOWN)
                .build();
    }

    public static GitHubDependencyGraphDiffVulnerability dependencyGraphDiffVulnerability() {
        return GitHubDependencyGraphDiffVulnerabilityBuilder.builder()
                .severity("critical")
                .advisoryGhsaId("GHSA-rf4j-j272-fj86")
                .advisorySummary("A summary of the advisory.")
                .advisoryUrl("https://github.com/advisories/GHSA-rf4j-j272-fj86")
                .build();
    }

    public static GitHubDependencyGraphSpdxSbom dependencyGraphSpdxSbom() {
        return GitHubDependencyGraphSpdxSbomBuilder.builder().sbom(spdxSbom()).build();
    }

    public static GitHubDiffRangeFilter diffRangeFilter() {
        return GitHubDiffRangeFilterBuilder.builder().name("name").build();
    }

    public static GitHubEnterpriseLicensePolicyItem enterpriseLicensePolicyItem() {
        return GitHubEnterpriseLicensePolicyItemBuilder.builder()
                .licenses(enterpriseLicensePolicyItemLicenses())
                .packages(List.of(enterpriseLicensePolicyItemPackage()))
                .build();
    }

    public static GitHubEnterpriseLicensePolicyItemLicense enterpriseLicensePolicyItemLicense() {
        return GitHubEnterpriseLicensePolicyItemLicenseBuilder.builder()
                .spdxId("spdx_id")
                .addedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubEnterpriseLicensePolicyItemLicenses enterpriseLicensePolicyItemLicenses() {
        return GitHubEnterpriseLicensePolicyItemLicensesBuilder.builder()
                .allowed(List.of(enterpriseLicensePolicyItemLicense()))
                .build();
    }

    public static GitHubEnterpriseLicensePolicyItemPackage enterpriseLicensePolicyItemPackage() {
        return GitHubEnterpriseLicensePolicyItemPackageBuilder.builder()
                .packageManager(GitHubEnterpriseLicensePolicyItemPackageManager.UNKNOWN)
                .name("name")
                .action(GitHubEnterpriseLicensePolicyItemPackageAction.UNKNOWN)
                .reason("reason")
                .extraAllowedSpdxIds(List.of("extra_allowed_spdx_id"))
                .addedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubEnterpriseLicensePolicyResponse enterpriseLicensePolicyResponse() {
        return GitHubEnterpriseLicensePolicyResponseBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .licenses(enterpriseLicensePolicyItemLicenses())
                .packages(List.of(enterpriseLicensePolicyItemPackage()))
                .build();
    }

    public static GitHubGenerateSbomReportResponse generateSbomReportResponse() {
        return GitHubGenerateSbomReportResponseBuilder.builder()
                .sbomUrl("sbom_url")
                .build();
    }

    public static GitHubManifest manifest() {
        return GitHubManifestBuilder.builder()
                .name("package-lock.json")
                .file(manifestFile())
                .metadata(Map.of("key", "text"))
                .resolved(Map.of("key", dependency()))
                .build();
    }

    public static GitHubManifestFile manifestFile() {
        return GitHubManifestFileBuilder.builder()
                .sourceLocation("/src/build/package-lock.json")
                .build();
    }

    public static GitHubSnapshotDetector snapshotDetector() {
        return GitHubSnapshotDetectorBuilder.builder()
                .name("docker buildtime detector")
                .version("1.0.0")
                .url("http://example.com/docker-buildtimer-detector")
                .build();
    }

    public static GitHubSnapshotJob snapshotJob() {
        return GitHubSnapshotJobBuilder.builder()
                .id("5622a2b0-63f6-4732-8c34-a1ab27e102a11")
                .correlator("yourworkflowname_yourjobname")
                .htmlUrl("http://example.com/build")
                .build();
    }

    public static GitHubSpdxSbom spdxSbom() {
        return GitHubSpdxSbomBuilder.builder()
                .spdxId("SPDXRef-DOCUMENT")
                .spdxVersion("SPDX-2.3")
                .comment(
                        "Exact versions could not be resolved for some packages. For more information: https://docs.github.com/en/code-security/supply-chain-security/understanding-your-software-supply-chain/")
                .creationInfo(spdxSbomCreationInfo())
                .name("github/github")
                .dataLicense("CC0-1.0")
                .documentNamespace("https://spdx.org/spdxdocs/protobom/15e41dd2-f961-4f4d-b8dc-f8f57ad70d57")
                .packages(List.of(spdxSbomPackage()))
                .relationships(List.of(spdxSbomRelationship()))
                .build();
    }

    public static GitHubSpdxSbomCreationInfo spdxSbomCreationInfo() {
        return GitHubSpdxSbomCreationInfoBuilder.builder()
                .created(Instant.parse("2026-01-01T00:00:00Z"))
                .creators(List.of("GitHub"))
                .build();
    }

    public static GitHubSpdxSbomExternalRef spdxSbomExternalRef() {
        return GitHubSpdxSbomExternalRefBuilder.builder()
                .referenceCategory("PACKAGE-MANAGER")
                .referenceLocator("pkg:gem/rails@6.0.1")
                .referenceType("purl")
                .build();
    }

    public static GitHubSpdxSbomPackage spdxSbomPackage() {
        return GitHubSpdxSbomPackageBuilder.builder()
                .spdxId("SPDXRef-Package")
                .name("github/github")
                .versionInfo("1.0.0")
                .downloadLocation("NOASSERTION")
                .filesAnalyzed(true)
                .licenseConcluded("MIT")
                .licenseDeclared("NOASSERTION")
                .supplier("NOASSERTION")
                .copyrightText("Copyright (c) 1985 GitHub.com")
                .externalRefs(List.of(spdxSbomExternalRef()))
                .build();
    }

    public static GitHubSpdxSbomRelationship spdxSbomRelationship() {
        return GitHubSpdxSbomRelationshipBuilder.builder()
                .relationshipType("DEPENDS_ON")
                .spdxElementId("spdxElementId")
                .relatedSpdxElement("relatedSpdxElement")
                .build();
    }
}
