package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SecurityAdvisoriesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAdvisoryCweIsCopied() {
        final GitHubAdvisoryCwe fixture = SecurityAdvisoriesCatalogFixtures.advisoryCwe();

        assertThat(GitHubAdvisoryCweBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAdvisoryIdentifierIsCopied() {
        final GitHubAdvisoryIdentifier fixture = SecurityAdvisoriesCatalogFixtures.advisoryIdentifier();

        assertThat(GitHubAdvisoryIdentifierBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAdvisoryPackageIsCopied() {
        final GitHubAdvisoryPackage fixture = SecurityAdvisoriesCatalogFixtures.advisoryPackage();

        assertThat(GitHubAdvisoryPackageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreatePrivateVulnerabilityReportPayloadIsCopied() {
        final GitHubCreatePrivateVulnerabilityReportPayload fixture =
                SecurityAdvisoriesCatalogFixtures.createPrivateVulnerabilityReportPayload();

        assertThat(GitHubCreatePrivateVulnerabilityReportPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepositoryAdvisoryCommentPayloadIsCopied() {
        final GitHubCreateRepositoryAdvisoryCommentPayload fixture =
                SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryCommentPayload();

        assertThat(GitHubCreateRepositoryAdvisoryCommentPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepositoryAdvisoryPayloadIsCopied() {
        final GitHubCreateRepositoryAdvisoryPayload fixture =
                SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload();

        assertThat(GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGlobalAdvisoryIsCopied() {
        final GitHubGlobalAdvisory fixture = SecurityAdvisoriesCatalogFixtures.globalAdvisory();

        assertThat(GitHubGlobalAdvisoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGlobalAdvisoryCreditIsCopied() {
        final GitHubGlobalAdvisoryCredit fixture = SecurityAdvisoriesCatalogFixtures.globalAdvisoryCredit();

        assertThat(GitHubGlobalAdvisoryCreditBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListGlobalAdvisoriesFilterIsCopied() {
        final GitHubListGlobalAdvisoriesFilter fixture = SecurityAdvisoriesCatalogFixtures.listGlobalAdvisoriesFilter();

        assertThat(GitHubListGlobalAdvisoriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepositoryAdvisoriesFilterIsCopied() {
        final GitHubListRepositoryAdvisoriesFilter fixture =
                SecurityAdvisoriesCatalogFixtures.listRepositoryAdvisoriesFilter();

        assertThat(GitHubListRepositoryAdvisoriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepositoryAdvisoryCommentsFilterIsCopied() {
        final GitHubListRepositoryAdvisoryCommentsFilter fixture =
                SecurityAdvisoriesCatalogFixtures.listRepositoryAdvisoryCommentsFilter();

        assertThat(GitHubListRepositoryAdvisoryCommentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryAdvisoryIsCopied() {
        final GitHubRepositoryAdvisory fixture = SecurityAdvisoriesCatalogFixtures.repositoryAdvisory();

        assertThat(GitHubRepositoryAdvisoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryAdvisoryCommentIsCopied() {
        final GitHubRepositoryAdvisoryComment fixture = SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryComment();

        assertThat(GitHubRepositoryAdvisoryCommentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryAdvisoryCreditIsCopied() {
        final GitHubRepositoryAdvisoryCredit fixture = SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryCredit();

        assertThat(GitHubRepositoryAdvisoryCreditBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryAdvisoryCreditPayloadIsCopied() {
        final GitHubRepositoryAdvisoryCreditPayload fixture =
                SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryCreditPayload();

        assertThat(GitHubRepositoryAdvisoryCreditPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryAdvisoryCreditSummaryIsCopied() {
        final GitHubRepositoryAdvisoryCreditSummary fixture =
                SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryCreditSummary();

        assertThat(GitHubRepositoryAdvisoryCreditSummaryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryAdvisoryPackagePayloadIsCopied() {
        final GitHubRepositoryAdvisoryPackagePayload fixture =
                SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryPackagePayload();

        assertThat(GitHubRepositoryAdvisoryPackagePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryAdvisorySubmissionIsCopied() {
        final GitHubRepositoryAdvisorySubmission fixture =
                SecurityAdvisoriesCatalogFixtures.repositoryAdvisorySubmission();

        assertThat(GitHubRepositoryAdvisorySubmissionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryAdvisoryVulnerabilityIsCopied() {
        final GitHubRepositoryAdvisoryVulnerability fixture =
                SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryVulnerability();

        assertThat(GitHubRepositoryAdvisoryVulnerabilityBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryAdvisoryVulnerabilityPayloadIsCopied() {
        final GitHubRepositoryAdvisoryVulnerabilityPayload fixture =
                SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryVulnerabilityPayload();

        assertThat(GitHubRepositoryAdvisoryVulnerabilityPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositoryAdvisoryCommentPayloadIsCopied() {
        final GitHubUpdateRepositoryAdvisoryCommentPayload fixture =
                SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryCommentPayload();

        assertThat(GitHubUpdateRepositoryAdvisoryCommentPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositoryAdvisoryPayloadIsCopied() {
        final GitHubUpdateRepositoryAdvisoryPayload fixture =
                SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload();

        assertThat(GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityIsCopied() {
        final GitHubVulnerability fixture = SecurityAdvisoriesCatalogFixtures.vulnerability();

        assertThat(GitHubVulnerabilityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
