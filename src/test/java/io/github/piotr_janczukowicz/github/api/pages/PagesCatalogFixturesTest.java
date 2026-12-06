package io.github.piotr_janczukowicz.github.api.pages;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PagesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreatePagesDeploymentPayloadIsCopied() {
        final GitHubCreatePagesDeploymentPayload fixture = PagesCatalogFixtures.createPagesDeploymentPayload();

        assertThat(GitHubCreatePagesDeploymentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreatePagesSitePayloadIsCopied() {
        final GitHubCreatePagesSitePayload fixture = PagesCatalogFixtures.createPagesSitePayload();

        assertThat(GitHubCreatePagesSitePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreatePagesSiteSourceIsCopied() {
        final GitHubCreatePagesSiteSource fixture = PagesCatalogFixtures.createPagesSiteSource();

        assertThat(GitHubCreatePagesSiteSourceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPageBuildIsCopied() {
        final GitHubPageBuild fixture = PagesCatalogFixtures.pageBuild();

        assertThat(GitHubPageBuildBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPageBuildErrorIsCopied() {
        final GitHubPageBuildError fixture = PagesCatalogFixtures.pageBuildError();

        assertThat(GitHubPageBuildErrorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPageBuildStatusIsCopied() {
        final GitHubPageBuildStatus fixture = PagesCatalogFixtures.pageBuildStatus();

        assertThat(GitHubPageBuildStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPagesDeploymentIsCopied() {
        final GitHubPagesDeployment fixture = PagesCatalogFixtures.pagesDeployment();

        assertThat(GitHubPagesDeploymentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPagesDeploymentStatusResponseIsCopied() {
        final GitHubPagesDeploymentStatusResponse fixture = PagesCatalogFixtures.pagesDeploymentStatusResponse();

        assertThat(GitHubPagesDeploymentStatusResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPagesHealthCheckIsCopied() {
        final GitHubPagesHealthCheck fixture = PagesCatalogFixtures.pagesHealthCheck();

        assertThat(GitHubPagesHealthCheckBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPagesHealthCheckDomainIsCopied() {
        final GitHubPagesHealthCheckDomain fixture = PagesCatalogFixtures.pagesHealthCheckDomain();

        assertThat(GitHubPagesHealthCheckDomainBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPagesHttpsCertificateIsCopied() {
        final GitHubPagesHttpsCertificate fixture = PagesCatalogFixtures.pagesHttpsCertificate();

        assertThat(GitHubPagesHttpsCertificateBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPagesSiteIsCopied() {
        final GitHubPagesSite fixture = PagesCatalogFixtures.pagesSite();

        assertThat(GitHubPagesSiteBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPagesSourceIsCopied() {
        final GitHubPagesSource fixture = PagesCatalogFixtures.pagesSource();

        assertThat(GitHubPagesSourceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPagesSourceBranchAndPathIsCopied() {
        final GitHubPagesSourceBranchAndPath fixture = PagesCatalogFixtures.pagesSourceBranchAndPath();

        assertThat(GitHubPagesSourceBranchAndPathBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePagesSitePayloadIsCopied() {
        final GitHubUpdatePagesSitePayload fixture = PagesCatalogFixtures.updatePagesSitePayload();

        assertThat(GitHubUpdatePagesSitePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
