package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public final class PagesCatalogFixtures {

    private PagesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubCreatePagesDeploymentPayload createPagesDeploymentPayload() {
        return GitHubCreatePagesDeploymentPayloadBuilder.builder()
                .artifactId(3_000_000_000L)
                .artifactUrl("artifact_url")
                .environment("environment")
                .pagesBuildVersion("pages_build_version")
                .oidcToken("oidc_token")
                .build();
    }

    public static GitHubCreatePagesSitePayload createPagesSitePayload() {
        return GitHubCreatePagesSitePayloadBuilder.builder()
                .source(createPagesSiteSource())
                .build();
    }

    public static GitHubCreatePagesSiteSource createPagesSiteSource() {
        return GitHubCreatePagesSiteSourceBuilder.builder()
                .branch("branch")
                .path(GitHubPagesSourcePath.ROOT)
                .build();
    }

    public static GitHubPageBuild pageBuild() {
        return GitHubPageBuildBuilder.builder()
                .url("url")
                .status("status")
                .error(pageBuildError())
                .pusher(CommonCatalogFixtures.simpleUser())
                .commit("commit")
                .duration(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubPageBuildError pageBuildError() {
        return GitHubPageBuildErrorBuilder.builder().message("message").build();
    }

    public static GitHubPageBuildStatus pageBuildStatus() {
        return GitHubPageBuildStatusBuilder.builder()
                .url("https://api.github.com/repos/github/hello-world/pages/builds/latest")
                .status("queued")
                .build();
    }

    public static GitHubPagesDeployment pagesDeployment() {
        return GitHubPagesDeploymentBuilder.builder()
                .id(GitHubPagesDeploymentId.of(2L))
                .statusUrl(
                        "https://api.github.com/repos/github/hello-world/pages/deployments/4fd754f7e594640989b406850d0bc8f06a121251")
                .pageUrl("github.github.io")
                .previewUrl("monalisa-1231a2312sa32-23sda74.drafts.github.io")
                .build();
    }

    public static GitHubPagesDeploymentStatusResponse pagesDeploymentStatusResponse() {
        return GitHubPagesDeploymentStatusResponseBuilder.builder()
                .status(GitHubPagesDeploymentStatus.DEPLOYMENT_IN_PROGRESS)
                .build();
    }

    public static GitHubPagesHealthCheck pagesHealthCheck() {
        return GitHubPagesHealthCheckBuilder.builder()
                .domain(pagesHealthCheckDomain())
                .altDomain(pagesHealthCheckDomain())
                .build();
    }

    public static GitHubPagesHealthCheckDomain pagesHealthCheckDomain() {
        return GitHubPagesHealthCheckDomainBuilder.builder()
                .host("host")
                .uri("uri")
                .nameservers("nameservers")
                .dnsResolves(true)
                .isProxied(true)
                .isCloudflareIp(true)
                .isFastlyIp(true)
                .isOldIpAddress(true)
                .isARecord(true)
                .hasCnameRecord(true)
                .hasMxRecordsPresent(true)
                .isValidDomain(true)
                .isApexDomain(true)
                .shouldBeARecord(true)
                .isCnameToGithubUserDomain(true)
                .isCnameToPagesDotGithubDotCom(true)
                .isCnameToFastly(true)
                .isPointedToGithubPagesIp(true)
                .isNonGithubPagesIpPresent(true)
                .isPagesDomain(true)
                .isServedByPages(true)
                .isValid(true)
                .reason("reason")
                .respondsToHttps(true)
                .enforcesHttps(true)
                .httpsError("https_error")
                .isHttpsEligible(true)
                .caaError("caa_error")
                .build();
    }

    public static GitHubPagesHttpsCertificate pagesHttpsCertificate() {
        return GitHubPagesHttpsCertificateBuilder.builder()
                .state(GitHubPagesHttpsCertificateState.NEW)
                .description("Certificate is approved")
                .domains(List.of("domain"))
                .expiresAt(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitHubPagesSite pagesSite() {
        return GitHubPagesSiteBuilder.builder()
                .url("https://api.github.com/repos/github/hello-world/pages")
                .status(GitHubPagesSiteStatus.BUILT)
                .cname("example.com")
                .protectedDomainState(GitHubPagesProtectedDomainState.PENDING)
                .pendingDomainUnverifiedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .custom404(true)
                .htmlUrl("https://example.com")
                .buildType(GitHubPagesBuildType.LEGACY)
                .source(pagesSource())
                .isPublic(true)
                .httpsCertificate(pagesHttpsCertificate())
                .httpsEnforced(true)
                .build();
    }

    public static GitHubPagesSource pagesSource() {
        return GitHubPagesSourceBuilder.builder().branch("branch").path("path").build();
    }

    public static GitHubPagesSourceBranchAndPath pagesSourceBranchAndPath() {
        return GitHubPagesSourceBranchAndPathBuilder.builder()
                .branch("branch")
                .path(GitHubPagesSourcePath.ROOT)
                .build();
    }

    public static GitHubUpdatePagesSitePayload updatePagesSitePayload() {
        return GitHubUpdatePagesSitePayloadBuilder.builder()
                .buildType(GitHubPagesBuildType.LEGACY)
                .build();
    }
}
