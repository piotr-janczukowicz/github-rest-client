package io.github.piotr_janczukowicz.github.api.dependabot;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DependabotCatalogFixturesTest {

    @Test
    void createDismissalRequestPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateDismissalRequestPayload fixture = DependabotCatalogFixtures.createDismissalRequestPayload();

        assertThat(GitHubCreateDismissalRequestPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrUpdateOrgSecretPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrUpdateOrgSecretPayload fixture = DependabotCatalogFixtures.createOrUpdateOrgSecretPayload();

        assertThat(GitHubCreateOrUpdateOrgSecretPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrUpdateRepoSecretPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrUpdateRepoSecretPayload fixture =
                DependabotCatalogFixtures.createOrUpdateRepoSecretPayload();

        assertThat(GitHubCreateOrUpdateRepoSecretPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void dependabotAlert_shouldEqualItsBuilderCopy() {
        final GitHubDependabotAlert fixture = DependabotCatalogFixtures.dependabotAlert();

        assertThat(GitHubDependabotAlertBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void dependabotAlertAgentAssignment_shouldEqualItsBuilderCopy() {
        final GitHubDependabotAlertAgentAssignment fixture = DependabotCatalogFixtures.dependabotAlertAgentAssignment();

        assertThat(GitHubDependabotAlertAgentAssignmentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void dependabotAlertDependency_shouldEqualItsBuilderCopy() {
        final GitHubDependabotAlertDependency fixture = DependabotCatalogFixtures.dependabotAlertDependency();

        assertThat(GitHubDependabotAlertDependencyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void dependabotAlertDismissalRequest_shouldEqualItsBuilderCopy() {
        final GitHubDependabotAlertDismissalRequest fixture =
                DependabotCatalogFixtures.dependabotAlertDismissalRequest();

        assertThat(GitHubDependabotAlertDismissalRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void dependabotAlertDismissalRequestRequester_shouldEqualItsBuilderCopy() {
        final GitHubDependabotAlertDismissalRequestRequester fixture =
                DependabotCatalogFixtures.dependabotAlertDismissalRequestRequester();

        assertThat(GitHubDependabotAlertDismissalRequestRequesterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void dependabotAlertFirstPatchedVersion_shouldEqualItsBuilderCopy() {
        final GitHubDependabotAlertFirstPatchedVersion fixture =
                DependabotCatalogFixtures.dependabotAlertFirstPatchedVersion();

        assertThat(GitHubDependabotAlertFirstPatchedVersionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void dependabotAlertPackage_shouldEqualItsBuilderCopy() {
        final GitHubDependabotAlertPackage fixture = DependabotCatalogFixtures.dependabotAlertPackage();

        assertThat(GitHubDependabotAlertPackageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void dependabotAlertReachability_shouldEqualItsBuilderCopy() {
        final GitHubDependabotAlertReachability fixture = DependabotCatalogFixtures.dependabotAlertReachability();

        assertThat(GitHubDependabotAlertReachabilityBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void dependabotAlertSecurityAdvisory_shouldEqualItsBuilderCopy() {
        final GitHubDependabotAlertSecurityAdvisory fixture =
                DependabotCatalogFixtures.dependabotAlertSecurityAdvisory();

        assertThat(GitHubDependabotAlertSecurityAdvisoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void dependabotAlertSecurityAdvisoryCwe_shouldEqualItsBuilderCopy() {
        final GitHubDependabotAlertSecurityAdvisoryCwe fixture =
                DependabotCatalogFixtures.dependabotAlertSecurityAdvisoryCwe();

        assertThat(GitHubDependabotAlertSecurityAdvisoryCweBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void dependabotAlertSecurityAdvisoryIdentifier_shouldEqualItsBuilderCopy() {
        final GitHubDependabotAlertSecurityAdvisoryIdentifier fixture =
                DependabotCatalogFixtures.dependabotAlertSecurityAdvisoryIdentifier();

        assertThat(GitHubDependabotAlertSecurityAdvisoryIdentifierBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void dependabotAlertSecurityAdvisoryReference_shouldEqualItsBuilderCopy() {
        final GitHubDependabotAlertSecurityAdvisoryReference fixture =
                DependabotCatalogFixtures.dependabotAlertSecurityAdvisoryReference();

        assertThat(GitHubDependabotAlertSecurityAdvisoryReferenceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void dependabotAlertSecurityVulnerability_shouldEqualItsBuilderCopy() {
        final GitHubDependabotAlertSecurityVulnerability fixture =
                DependabotCatalogFixtures.dependabotAlertSecurityVulnerability();

        assertThat(GitHubDependabotAlertSecurityVulnerabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void dependabotAlertWithRepository_shouldEqualItsBuilderCopy() {
        final GitHubDependabotAlertWithRepository fixture = DependabotCatalogFixtures.dependabotAlertWithRepository();

        assertThat(GitHubDependabotAlertWithRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void dependabotAlertWithRepositoryReachability_shouldEqualItsBuilderCopy() {
        final GitHubDependabotAlertWithRepositoryReachability fixture =
                DependabotCatalogFixtures.dependabotAlertWithRepositoryReachability();

        assertThat(GitHubDependabotAlertWithRepositoryReachabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void dependabotDismissalRequest_shouldEqualItsBuilderCopy() {
        final GitHubDependabotDismissalRequest fixture = DependabotCatalogFixtures.dependabotDismissalRequest();

        assertThat(GitHubDependabotDismissalRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void dependabotDismissalRequestData_shouldEqualItsBuilderCopy() {
        final GitHubDependabotDismissalRequestData fixture = DependabotCatalogFixtures.dependabotDismissalRequestData();

        assertThat(GitHubDependabotDismissalRequestDataBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void dependabotDismissalRequestOrganization_shouldEqualItsBuilderCopy() {
        final GitHubDependabotDismissalRequestOrganization fixture =
                DependabotCatalogFixtures.dependabotDismissalRequestOrganization();

        assertThat(GitHubDependabotDismissalRequestOrganizationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void dependabotDismissalRequestRepository_shouldEqualItsBuilderCopy() {
        final GitHubDependabotDismissalRequestRepository fixture =
                DependabotCatalogFixtures.dependabotDismissalRequestRepository();

        assertThat(GitHubDependabotDismissalRequestRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void dependabotDismissalRequestRequester_shouldEqualItsBuilderCopy() {
        final GitHubDependabotDismissalRequestRequester fixture =
                DependabotCatalogFixtures.dependabotDismissalRequestRequester();

        assertThat(GitHubDependabotDismissalRequestRequesterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void dependabotPublicKey_shouldEqualItsBuilderCopy() {
        final GitHubDependabotPublicKey fixture = DependabotCatalogFixtures.dependabotPublicKey();

        assertThat(GitHubDependabotPublicKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void dependabotRepositoryAccessDetails_shouldEqualItsBuilderCopy() {
        final GitHubDependabotRepositoryAccessDetails fixture =
                DependabotCatalogFixtures.dependabotRepositoryAccessDetails();

        assertThat(GitHubDependabotRepositoryAccessDetailsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void dependabotRunnerSettings_shouldEqualItsBuilderCopy() {
        final GitHubDependabotRunnerSettings fixture = DependabotCatalogFixtures.dependabotRunnerSettings();

        assertThat(GitHubDependabotRunnerSettingsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void dependabotSecret_shouldEqualItsBuilderCopy() {
        final GitHubDependabotSecret fixture = DependabotCatalogFixtures.dependabotSecret();

        assertThat(GitHubDependabotSecretBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void dependabotSecretsPage_shouldEqualItsBuilderCopy() {
        final GitHubDependabotSecretsPage fixture = DependabotCatalogFixtures.dependabotSecretsPage();

        assertThat(GitHubDependabotSecretsPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void dependabotSelectedRepositoriesPage_shouldEqualItsBuilderCopy() {
        final GitHubDependabotSelectedRepositoriesPage fixture =
                DependabotCatalogFixtures.dependabotSelectedRepositoriesPage();

        assertThat(GitHubDependabotSelectedRepositoriesPageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listAlertsForEnterpriseFilter_shouldEqualItsBuilderCopy() {
        final GitHubListAlertsForEnterpriseFilter fixture = DependabotCatalogFixtures.listAlertsForEnterpriseFilter();

        assertThat(GitHubListAlertsForEnterpriseFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listAlertsForOrgFilter_shouldEqualItsBuilderCopy() {
        final GitHubListAlertsForOrgFilter fixture = DependabotCatalogFixtures.listAlertsForOrgFilter();

        assertThat(GitHubListAlertsForOrgFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listAlertsForRepoFilter_shouldEqualItsBuilderCopy() {
        final GitHubListAlertsForRepoFilter fixture = DependabotCatalogFixtures.listAlertsForRepoFilter();

        assertThat(GitHubListAlertsForRepoFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listDismissalRequestsForOrgFilter_shouldEqualItsBuilderCopy() {
        final GitHubListDismissalRequestsForOrgFilter fixture =
                DependabotCatalogFixtures.listDismissalRequestsForOrgFilter();

        assertThat(GitHubListDismissalRequestsForOrgFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listDismissalRequestsForRepoFilter_shouldEqualItsBuilderCopy() {
        final GitHubListDismissalRequestsForRepoFilter fixture =
                DependabotCatalogFixtures.listDismissalRequestsForRepoFilter();

        assertThat(GitHubListDismissalRequestsForRepoFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void orgDependabotSecret_shouldEqualItsBuilderCopy() {
        final GitHubOrgDependabotSecret fixture = DependabotCatalogFixtures.orgDependabotSecret();

        assertThat(GitHubOrgDependabotSecretBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void orgDependabotSecretsPage_shouldEqualItsBuilderCopy() {
        final GitHubOrgDependabotSecretsPage fixture = DependabotCatalogFixtures.orgDependabotSecretsPage();

        assertThat(GitHubOrgDependabotSecretsPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void reviewDismissalRequestPayload_shouldEqualItsBuilderCopy() {
        final GitHubReviewDismissalRequestPayload fixture = DependabotCatalogFixtures.reviewDismissalRequestPayload();

        assertThat(GitHubReviewDismissalRequestPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void reviewDismissalRequestResult_shouldEqualItsBuilderCopy() {
        final GitHubReviewDismissalRequestResult fixture = DependabotCatalogFixtures.reviewDismissalRequestResult();

        assertThat(GitHubReviewDismissalRequestResultBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void setRepositoryAccessDefaultLevelPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetRepositoryAccessDefaultLevelPayload fixture =
                DependabotCatalogFixtures.setRepositoryAccessDefaultLevelPayload();

        assertThat(GitHubSetRepositoryAccessDefaultLevelPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setRepositoryRunnerSettingsPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetRepositoryRunnerSettingsPayload fixture =
                DependabotCatalogFixtures.setRepositoryRunnerSettingsPayload();

        assertThat(GitHubSetRepositoryRunnerSettingsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setSelectedReposForOrgSecretPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetSelectedReposForOrgSecretPayload fixture =
                DependabotCatalogFixtures.setSelectedReposForOrgSecretPayload();

        assertThat(GitHubSetSelectedReposForOrgSecretPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateAlertPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateAlertPayload fixture = DependabotCatalogFixtures.updateAlertPayload();

        assertThat(GitHubUpdateAlertPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateRepositoryAccessPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateRepositoryAccessPayload fixture = DependabotCatalogFixtures.updateRepositoryAccessPayload();

        assertThat(GitHubUpdateRepositoryAccessPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
