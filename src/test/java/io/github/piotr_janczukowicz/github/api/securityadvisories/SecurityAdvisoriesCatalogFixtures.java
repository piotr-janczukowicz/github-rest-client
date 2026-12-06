package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;

public final class SecurityAdvisoriesCatalogFixtures {

    private SecurityAdvisoriesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubAdvisoryCwe advisoryCwe() {
        return GitHubAdvisoryCweBuilder.builder().cweId("cwe_id").name("name").build();
    }

    public static GitHubAdvisoryIdentifier advisoryIdentifier() {
        return GitHubAdvisoryIdentifierBuilder.builder()
                .type(GitHubAdvisoryIdentifierType.CVE)
                .value("value")
                .build();
    }

    public static GitHubAdvisoryPackage advisoryPackage() {
        return GitHubAdvisoryPackageBuilder.builder()
                .ecosystem(GitHubSecurityAdvisoryEcosystem.RUBYGEMS)
                .name("name")
                .build();
    }

    public static GitHubCreatePrivateVulnerabilityReportPayload createPrivateVulnerabilityReportPayload() {
        return GitHubCreatePrivateVulnerabilityReportPayloadBuilder.builder()
                .summary("summary")
                .description("description")
                .vulnerabilities(OptionalNull.of(List.of(repositoryAdvisoryVulnerabilityPayload())))
                .cweIds(OptionalNull.of(List.of("cwe_id")))
                .severity(OptionalNull.of(GitHubRepositoryAdvisorySeverity.CRITICAL))
                .cvssVectorString(OptionalNull.of("cvss_vector_string"))
                .startPrivateFork(true)
                .build();
    }

    public static GitHubCreateRepositoryAdvisoryCommentPayload createRepositoryAdvisoryCommentPayload() {
        return GitHubCreateRepositoryAdvisoryCommentPayloadBuilder.builder()
                .body("body")
                .build();
    }

    public static GitHubCreateRepositoryAdvisoryPayload createRepositoryAdvisoryPayload() {
        return GitHubCreateRepositoryAdvisoryPayloadBuilder.builder()
                .summary("summary")
                .description("description")
                .cveId(OptionalNull.of("cve_id"))
                .vulnerabilities(List.of(repositoryAdvisoryVulnerabilityPayload()))
                .cweIds(OptionalNull.of(List.of("cwe_id")))
                .credits(OptionalNull.of(List.of(repositoryAdvisoryCreditPayload())))
                .severity(OptionalNull.of(GitHubRepositoryAdvisorySeverity.CRITICAL))
                .cvssVectorString(OptionalNull.of("cvss_vector_string"))
                .startPrivateFork(true)
                .build();
    }

    public static GitHubGlobalAdvisory globalAdvisory() {
        return GitHubGlobalAdvisoryBuilder.builder()
                .ghsaId("ghsa_id")
                .cveId("cve_id")
                .url("url")
                .htmlUrl("html_url")
                .repositoryAdvisoryUrl("repository_advisory_url")
                .summary("summary")
                .description("description")
                .type(GitHubGlobalAdvisoryType.REVIEWED)
                .severity(GitHubSecurityAdvisorySeverity.CRITICAL)
                .sourceCodeLocation("source_code_location")
                .identifiers(List.of(advisoryIdentifier()))
                .references(List.of("reference"))
                .publishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .githubReviewedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .nvdPublishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .withdrawnAt(Instant.parse("2026-01-01T00:00:00Z"))
                .vulnerabilities(List.of(vulnerability()))
                .cvssSeverities(CommonCatalogFixtures.cvssSeverities())
                .epss(CommonCatalogFixtures.securityAdvisoryEpss())
                .cwes(List.of(advisoryCwe()))
                .credits(List.of(globalAdvisoryCredit()))
                .build();
    }

    public static GitHubGlobalAdvisoryCredit globalAdvisoryCredit() {
        return GitHubGlobalAdvisoryCreditBuilder.builder()
                .user(CommonCatalogFixtures.simpleUser())
                .type(GitHubSecurityAdvisoryCreditType.ANALYST)
                .build();
    }

    public static GitHubListGlobalAdvisoriesFilter listGlobalAdvisoriesFilter() {
        return GitHubListGlobalAdvisoriesFilterBuilder.builder()
                .ghsaId("ghsa_id")
                .type(GitHubGlobalAdvisoryType.REVIEWED)
                .cveId("cve_id")
                .ecosystem(GitHubSecurityAdvisoryEcosystem.RUBYGEMS)
                .severity(GitHubListGlobalAdvisoriesSeverity.UNKNOWN)
                .cwes(List.of("text"))
                .isWithdrawn(true)
                .affects(List.of("text"))
                .published("published")
                .updated("updated")
                .modified("modified")
                .epssPercentage("epss_percentage")
                .epssPercentile("epss_percentile")
                .direction(GitHubDirection.ASC)
                .sort(GitHubGlobalAdvisoriesSort.UPDATED)
                .build();
    }

    public static GitHubListRepositoryAdvisoriesFilter listRepositoryAdvisoriesFilter() {
        return GitHubListRepositoryAdvisoriesFilterBuilder.builder()
                .direction(GitHubDirection.ASC)
                .sort(GitHubRepositoryAdvisoriesSort.CREATED)
                .state(GitHubRepositoryAdvisoriesFilterState.TRIAGE)
                .build();
    }

    public static GitHubListRepositoryAdvisoryCommentsFilter listRepositoryAdvisoryCommentsFilter() {
        return GitHubListRepositoryAdvisoryCommentsFilterBuilder.builder()
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubRepositoryAdvisory repositoryAdvisory() {
        return GitHubRepositoryAdvisoryBuilder.builder()
                .ghsaId("ghsa_id")
                .cveId("cve_id")
                .url("url")
                .htmlUrl("html_url")
                .summary("summary")
                .description("description")
                .severity(GitHubRepositoryAdvisorySeverity.CRITICAL)
                .author(CommonCatalogFixtures.simpleUser())
                .publisher(CommonCatalogFixtures.simpleUser())
                .identifiers(List.of(advisoryIdentifier()))
                .state(GitHubRepositoryAdvisoryState.PUBLISHED)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .publishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .withdrawnAt(Instant.parse("2026-01-01T00:00:00Z"))
                .submission(repositoryAdvisorySubmission())
                .vulnerabilities(List.of(repositoryAdvisoryVulnerability()))
                .cvssSeverities(CommonCatalogFixtures.cvssSeverities())
                .cwes(List.of(advisoryCwe()))
                .cweIds(List.of("cwe_id"))
                .credits(List.of(repositoryAdvisoryCreditSummary()))
                .creditsDetailed(List.of(repositoryAdvisoryCredit()))
                .collaboratingUsers(List.of(CommonCatalogFixtures.simpleUser()))
                .collaboratingTeams(List.of(CommonCatalogFixtures.team()))
                .privateFork(CommonCatalogFixtures.simpleRepository())
                .build();
    }

    public static GitHubRepositoryAdvisoryComment repositoryAdvisoryComment() {
        return GitHubRepositoryAdvisoryCommentBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .url(
                        "https://api.github.com/repos/octocat/Hello-World/security-advisories/GHSA-abcd-1234-5679/comments/1")
                .htmlUrl("html_url")
                .body("body")
                .user(CommonCatalogFixtures.simpleUser())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .advisoryUrl("advisory_url")
                .authorAssociation(GitHubAuthorAssociation.COLLABORATOR)
                .build();
    }

    public static GitHubRepositoryAdvisoryCredit repositoryAdvisoryCredit() {
        return GitHubRepositoryAdvisoryCreditBuilder.builder()
                .user(CommonCatalogFixtures.simpleUser())
                .type(GitHubSecurityAdvisoryCreditType.ANALYST)
                .state(GitHubRepositoryAdvisoryCreditState.ACCEPTED)
                .build();
    }

    public static GitHubRepositoryAdvisoryCreditPayload repositoryAdvisoryCreditPayload() {
        return GitHubRepositoryAdvisoryCreditPayloadBuilder.builder()
                .login("login")
                .type(GitHubSecurityAdvisoryCreditType.ANALYST)
                .build();
    }

    public static GitHubRepositoryAdvisoryCreditSummary repositoryAdvisoryCreditSummary() {
        return GitHubRepositoryAdvisoryCreditSummaryBuilder.builder()
                .login("login")
                .type(GitHubSecurityAdvisoryCreditType.ANALYST)
                .build();
    }

    public static GitHubRepositoryAdvisoryPackagePayload repositoryAdvisoryPackagePayload() {
        return GitHubRepositoryAdvisoryPackagePayloadBuilder.builder()
                .ecosystem(GitHubSecurityAdvisoryEcosystem.RUBYGEMS)
                .name(OptionalNull.of("name"))
                .build();
    }

    public static GitHubRepositoryAdvisorySubmission repositoryAdvisorySubmission() {
        return GitHubRepositoryAdvisorySubmissionBuilder.builder()
                .accepted(true)
                .build();
    }

    public static GitHubRepositoryAdvisoryVulnerability repositoryAdvisoryVulnerability() {
        return GitHubRepositoryAdvisoryVulnerabilityBuilder.builder()
                .packageValue(advisoryPackage())
                .vulnerableVersionRange("vulnerable_version_range")
                .patchedVersions("patched_versions")
                .vulnerableFunctions(List.of("vulnerable_function"))
                .build();
    }

    public static GitHubRepositoryAdvisoryVulnerabilityPayload repositoryAdvisoryVulnerabilityPayload() {
        return GitHubRepositoryAdvisoryVulnerabilityPayloadBuilder.builder()
                .packageValue(repositoryAdvisoryPackagePayload())
                .vulnerableVersionRange(OptionalNull.of("vulnerable_version_range"))
                .patchedVersions(OptionalNull.of("patched_versions"))
                .vulnerableFunctions(OptionalNull.of(List.of("vulnerable_function")))
                .build();
    }

    public static GitHubUpdateRepositoryAdvisoryCommentPayload updateRepositoryAdvisoryCommentPayload() {
        return GitHubUpdateRepositoryAdvisoryCommentPayloadBuilder.builder()
                .body("body")
                .build();
    }

    public static GitHubUpdateRepositoryAdvisoryPayload updateRepositoryAdvisoryPayload() {
        return GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder()
                .summary("summary")
                .description("description")
                .cveId(OptionalNull.of("cve_id"))
                .vulnerabilities(List.of(repositoryAdvisoryVulnerabilityPayload()))
                .cweIds(OptionalNull.of(List.of("cwe_id")))
                .credits(OptionalNull.of(List.of(repositoryAdvisoryCreditPayload())))
                .severity(OptionalNull.of(GitHubRepositoryAdvisorySeverity.CRITICAL))
                .cvssVectorString(OptionalNull.of("cvss_vector_string"))
                .state(GitHubRepositoryAdvisoryUpdateState.PUBLISHED)
                .collaboratingUsers(OptionalNull.of(List.of("collaborating_user")))
                .collaboratingTeams(OptionalNull.of(List.of("collaborating_team")))
                .build();
    }

    public static GitHubVulnerability vulnerability() {
        return GitHubVulnerabilityBuilder.builder()
                .packageValue(advisoryPackage())
                .vulnerableVersionRange("vulnerable_version_range")
                .firstPatchedVersion("first_patched_version")
                .vulnerableFunctions(List.of("vulnerable_function"))
                .build();
    }
}
