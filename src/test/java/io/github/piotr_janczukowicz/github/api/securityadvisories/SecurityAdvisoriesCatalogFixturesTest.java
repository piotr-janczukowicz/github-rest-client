package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SecurityAdvisoriesCatalogFixturesTest {

    @Test
    void advisoryCwe_shouldEqualItsBuilderCopy() {
        final GitHubAdvisoryCwe fixture = SecurityAdvisoriesCatalogFixtures.advisoryCwe();

        assertThat(GitHubAdvisoryCweBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void advisoryIdentifier_shouldEqualItsBuilderCopy() {
        final GitHubAdvisoryIdentifier fixture = SecurityAdvisoriesCatalogFixtures.advisoryIdentifier();

        assertThat(GitHubAdvisoryIdentifierBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void advisoryPackage_shouldEqualItsBuilderCopy() {
        final GitHubAdvisoryPackage fixture = SecurityAdvisoriesCatalogFixtures.advisoryPackage();

        assertThat(GitHubAdvisoryPackageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createPrivateVulnerabilityReportPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreatePrivateVulnerabilityReportPayload fixture =
                SecurityAdvisoriesCatalogFixtures.createPrivateVulnerabilityReportPayload();

        assertThat(GitHubCreatePrivateVulnerabilityReportPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createRepositoryAdvisoryCommentPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateRepositoryAdvisoryCommentPayload fixture =
                SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryCommentPayload();

        assertThat(GitHubCreateRepositoryAdvisoryCommentPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createRepositoryAdvisoryPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateRepositoryAdvisoryPayload fixture =
                SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload();

        assertThat(GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void globalAdvisory_shouldEqualItsBuilderCopy() {
        final GitHubGlobalAdvisory fixture = SecurityAdvisoriesCatalogFixtures.globalAdvisory();

        assertThat(GitHubGlobalAdvisoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void globalAdvisoryCredit_shouldEqualItsBuilderCopy() {
        final GitHubGlobalAdvisoryCredit fixture = SecurityAdvisoriesCatalogFixtures.globalAdvisoryCredit();

        assertThat(GitHubGlobalAdvisoryCreditBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listGlobalAdvisoriesFilter_shouldEqualItsBuilderCopy() {
        final GitHubListGlobalAdvisoriesFilter fixture = SecurityAdvisoriesCatalogFixtures.listGlobalAdvisoriesFilter();

        assertThat(GitHubListGlobalAdvisoriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listRepositoryAdvisoriesFilter_shouldEqualItsBuilderCopy() {
        final GitHubListRepositoryAdvisoriesFilter fixture =
                SecurityAdvisoriesCatalogFixtures.listRepositoryAdvisoriesFilter();

        assertThat(GitHubListRepositoryAdvisoriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listRepositoryAdvisoryCommentsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListRepositoryAdvisoryCommentsFilter fixture =
                SecurityAdvisoriesCatalogFixtures.listRepositoryAdvisoryCommentsFilter();

        assertThat(GitHubListRepositoryAdvisoryCommentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryAdvisory_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryAdvisory fixture = SecurityAdvisoriesCatalogFixtures.repositoryAdvisory();

        assertThat(GitHubRepositoryAdvisoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryAdvisoryComment_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryAdvisoryComment fixture = SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryComment();

        assertThat(GitHubRepositoryAdvisoryCommentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryAdvisoryCredit_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryAdvisoryCredit fixture = SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryCredit();

        assertThat(GitHubRepositoryAdvisoryCreditBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryAdvisoryCreditPayload_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryAdvisoryCreditPayload fixture =
                SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryCreditPayload();

        assertThat(GitHubRepositoryAdvisoryCreditPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryAdvisoryCreditSummary_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryAdvisoryCreditSummary fixture =
                SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryCreditSummary();

        assertThat(GitHubRepositoryAdvisoryCreditSummaryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryAdvisoryPackagePayload_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryAdvisoryPackagePayload fixture =
                SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryPackagePayload();

        assertThat(GitHubRepositoryAdvisoryPackagePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryAdvisorySubmission_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryAdvisorySubmission fixture =
                SecurityAdvisoriesCatalogFixtures.repositoryAdvisorySubmission();

        assertThat(GitHubRepositoryAdvisorySubmissionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryAdvisoryVulnerability_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryAdvisoryVulnerability fixture =
                SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryVulnerability();

        assertThat(GitHubRepositoryAdvisoryVulnerabilityBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryAdvisoryVulnerabilityPayload_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryAdvisoryVulnerabilityPayload fixture =
                SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryVulnerabilityPayload();

        assertThat(GitHubRepositoryAdvisoryVulnerabilityPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateRepositoryAdvisoryCommentPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateRepositoryAdvisoryCommentPayload fixture =
                SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryCommentPayload();

        assertThat(GitHubUpdateRepositoryAdvisoryCommentPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateRepositoryAdvisoryPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateRepositoryAdvisoryPayload fixture =
                SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload();

        assertThat(GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void vulnerability_shouldEqualItsBuilderCopy() {
        final GitHubVulnerability fixture = SecurityAdvisoriesCatalogFixtures.vulnerability();

        assertThat(GitHubVulnerabilityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
