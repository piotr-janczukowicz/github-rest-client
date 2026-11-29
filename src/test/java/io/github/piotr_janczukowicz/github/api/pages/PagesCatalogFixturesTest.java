package io.github.piotr_janczukowicz.github.api.pages;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PagesCatalogFixturesTest {

    @Test
    void createPagesDeploymentPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreatePagesDeploymentPayload fixture = PagesCatalogFixtures.createPagesDeploymentPayload();

        assertThat(GitHubCreatePagesDeploymentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createPagesSitePayload_shouldEqualItsBuilderCopy() {
        final GitHubCreatePagesSitePayload fixture = PagesCatalogFixtures.createPagesSitePayload();

        assertThat(GitHubCreatePagesSitePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createPagesSiteSource_shouldEqualItsBuilderCopy() {
        final GitHubCreatePagesSiteSource fixture = PagesCatalogFixtures.createPagesSiteSource();

        assertThat(GitHubCreatePagesSiteSourceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pageBuild_shouldEqualItsBuilderCopy() {
        final GitHubPageBuild fixture = PagesCatalogFixtures.pageBuild();

        assertThat(GitHubPageBuildBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pageBuildError_shouldEqualItsBuilderCopy() {
        final GitHubPageBuildError fixture = PagesCatalogFixtures.pageBuildError();

        assertThat(GitHubPageBuildErrorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pageBuildStatus_shouldEqualItsBuilderCopy() {
        final GitHubPageBuildStatus fixture = PagesCatalogFixtures.pageBuildStatus();

        assertThat(GitHubPageBuildStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pagesDeployment_shouldEqualItsBuilderCopy() {
        final GitHubPagesDeployment fixture = PagesCatalogFixtures.pagesDeployment();

        assertThat(GitHubPagesDeploymentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pagesDeploymentStatusResponse_shouldEqualItsBuilderCopy() {
        final GitHubPagesDeploymentStatusResponse fixture = PagesCatalogFixtures.pagesDeploymentStatusResponse();

        assertThat(GitHubPagesDeploymentStatusResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pagesHealthCheck_shouldEqualItsBuilderCopy() {
        final GitHubPagesHealthCheck fixture = PagesCatalogFixtures.pagesHealthCheck();

        assertThat(GitHubPagesHealthCheckBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pagesHealthCheckDomain_shouldEqualItsBuilderCopy() {
        final GitHubPagesHealthCheckDomain fixture = PagesCatalogFixtures.pagesHealthCheckDomain();

        assertThat(GitHubPagesHealthCheckDomainBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pagesHttpsCertificate_shouldEqualItsBuilderCopy() {
        final GitHubPagesHttpsCertificate fixture = PagesCatalogFixtures.pagesHttpsCertificate();

        assertThat(GitHubPagesHttpsCertificateBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pagesSite_shouldEqualItsBuilderCopy() {
        final GitHubPagesSite fixture = PagesCatalogFixtures.pagesSite();

        assertThat(GitHubPagesSiteBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pagesSource_shouldEqualItsBuilderCopy() {
        final GitHubPagesSource fixture = PagesCatalogFixtures.pagesSource();

        assertThat(GitHubPagesSourceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pagesSourceBranchAndPath_shouldEqualItsBuilderCopy() {
        final GitHubPagesSourceBranchAndPath fixture = PagesCatalogFixtures.pagesSourceBranchAndPath();

        assertThat(GitHubPagesSourceBranchAndPathBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updatePagesSitePayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdatePagesSitePayload fixture = PagesCatalogFixtures.updatePagesSitePayload();

        assertThat(GitHubUpdatePagesSitePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
