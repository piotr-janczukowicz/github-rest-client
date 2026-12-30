package io.github.piotr_janczukowicz.github.api.dependabot;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DependabotCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreateDismissalRequestPayloadIsCopied() {
        final GitHubCreateDismissalRequestPayload fixture = DependabotCatalogFixtures.createDismissalRequestPayload();

        assertThat(GitHubCreateDismissalRequestPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateOrgSecretPayloadIsCopied() {
        final GitHubCreateOrUpdateOrgSecretPayload fixture = DependabotCatalogFixtures.createOrUpdateOrgSecretPayload();

        assertThat(GitHubCreateOrUpdateOrgSecretPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateRepoSecretPayloadIsCopied() {
        final GitHubCreateOrUpdateRepoSecretPayload fixture =
                DependabotCatalogFixtures.createOrUpdateRepoSecretPayload();

        assertThat(GitHubCreateOrUpdateRepoSecretPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotAlertIsCopied() {
        final GitHubDependabotAlert fixture = DependabotCatalogFixtures.dependabotAlert();

        assertThat(GitHubDependabotAlertBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotAlertAgentAssignmentIsCopied() {
        final GitHubDependabotAlertAgentAssignment fixture = DependabotCatalogFixtures.dependabotAlertAgentAssignment();

        assertThat(GitHubDependabotAlertAgentAssignmentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotAlertDependencyIsCopied() {
        final GitHubDependabotAlertDependency fixture = DependabotCatalogFixtures.dependabotAlertDependency();

        assertThat(GitHubDependabotAlertDependencyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotAlertDismissalRequestIsCopied() {
        final GitHubDependabotAlertDismissalRequest fixture =
                DependabotCatalogFixtures.dependabotAlertDismissalRequest();

        assertThat(GitHubDependabotAlertDismissalRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotAlertDismissalRequestRequesterIsCopied() {
        final GitHubDependabotAlertDismissalRequestRequester fixture =
                DependabotCatalogFixtures.dependabotAlertDismissalRequestRequester();

        assertThat(GitHubDependabotAlertDismissalRequestRequesterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotAlertFirstPatchedVersionIsCopied() {
        final GitHubDependabotAlertFirstPatchedVersion fixture =
                DependabotCatalogFixtures.dependabotAlertFirstPatchedVersion();

        assertThat(GitHubDependabotAlertFirstPatchedVersionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotAlertPackageIsCopied() {
        final GitHubDependabotAlertPackage fixture = DependabotCatalogFixtures.dependabotAlertPackage();

        assertThat(GitHubDependabotAlertPackageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotAlertReachabilityIsCopied() {
        final GitHubDependabotAlertReachability fixture = DependabotCatalogFixtures.dependabotAlertReachability();

        assertThat(GitHubDependabotAlertReachabilityBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotAlertSecurityAdvisoryIsCopied() {
        final GitHubDependabotAlertSecurityAdvisory fixture =
                DependabotCatalogFixtures.dependabotAlertSecurityAdvisory();

        assertThat(GitHubDependabotAlertSecurityAdvisoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotAlertSecurityAdvisoryCweIsCopied() {
        final GitHubDependabotAlertSecurityAdvisoryCwe fixture =
                DependabotCatalogFixtures.dependabotAlertSecurityAdvisoryCwe();

        assertThat(GitHubDependabotAlertSecurityAdvisoryCweBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotAlertSecurityAdvisoryIdentifierIsCopied() {
        final GitHubDependabotAlertSecurityAdvisoryIdentifier fixture =
                DependabotCatalogFixtures.dependabotAlertSecurityAdvisoryIdentifier();

        assertThat(GitHubDependabotAlertSecurityAdvisoryIdentifierBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotAlertSecurityAdvisoryReferenceIsCopied() {
        final GitHubDependabotAlertSecurityAdvisoryReference fixture =
                DependabotCatalogFixtures.dependabotAlertSecurityAdvisoryReference();

        assertThat(GitHubDependabotAlertSecurityAdvisoryReferenceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotAlertSecurityVulnerabilityIsCopied() {
        final GitHubDependabotAlertSecurityVulnerability fixture =
                DependabotCatalogFixtures.dependabotAlertSecurityVulnerability();

        assertThat(GitHubDependabotAlertSecurityVulnerabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotAlertWithRepositoryIsCopied() {
        final GitHubDependabotAlertWithRepository fixture = DependabotCatalogFixtures.dependabotAlertWithRepository();

        assertThat(GitHubDependabotAlertWithRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotAlertWithRepositoryReachabilityIsCopied() {
        final GitHubDependabotAlertWithRepositoryReachability fixture =
                DependabotCatalogFixtures.dependabotAlertWithRepositoryReachability();

        assertThat(GitHubDependabotAlertWithRepositoryReachabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotDismissalRequestIsCopied() {
        final GitHubDependabotDismissalRequest fixture = DependabotCatalogFixtures.dependabotDismissalRequest();

        assertThat(GitHubDependabotDismissalRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotDismissalRequestDataIsCopied() {
        final GitHubDependabotDismissalRequestData fixture = DependabotCatalogFixtures.dependabotDismissalRequestData();

        assertThat(GitHubDependabotDismissalRequestDataBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotDismissalRequestOrganizationIsCopied() {
        final GitHubDependabotDismissalRequestOrganization fixture =
                DependabotCatalogFixtures.dependabotDismissalRequestOrganization();

        assertThat(GitHubDependabotDismissalRequestOrganizationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotDismissalRequestRepositoryIsCopied() {
        final GitHubDependabotDismissalRequestRepository fixture =
                DependabotCatalogFixtures.dependabotDismissalRequestRepository();

        assertThat(GitHubDependabotDismissalRequestRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotDismissalRequestRequesterIsCopied() {
        final GitHubDependabotDismissalRequestRequester fixture =
                DependabotCatalogFixtures.dependabotDismissalRequestRequester();

        assertThat(GitHubDependabotDismissalRequestRequesterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotMultiEcosystemGroupUpdateIsCopied() {
        final GitHubDependabotMultiEcosystemGroupUpdate fixture =
                DependabotCatalogFixtures.dependabotMultiEcosystemGroupUpdate();

        assertThat(GitHubDependabotMultiEcosystemGroupUpdateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotPublicKeyIsCopied() {
        final GitHubDependabotPublicKey fixture = DependabotCatalogFixtures.dependabotPublicKey();

        assertThat(GitHubDependabotPublicKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotRepositoryAccessDetailsIsCopied() {
        final GitHubDependabotRepositoryAccessDetails fixture =
                DependabotCatalogFixtures.dependabotRepositoryAccessDetails();

        assertThat(GitHubDependabotRepositoryAccessDetailsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotRunnerSettingsIsCopied() {
        final GitHubDependabotRunnerSettings fixture = DependabotCatalogFixtures.dependabotRunnerSettings();

        assertThat(GitHubDependabotRunnerSettingsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotSecretIsCopied() {
        final GitHubDependabotSecret fixture = DependabotCatalogFixtures.dependabotSecret();

        assertThat(GitHubDependabotSecretBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotSecretsPageIsCopied() {
        final GitHubDependabotSecretsPage fixture = DependabotCatalogFixtures.dependabotSecretsPage();

        assertThat(GitHubDependabotSecretsPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotSelectedRepositoriesPageIsCopied() {
        final GitHubDependabotSelectedRepositoriesPage fixture =
                DependabotCatalogFixtures.dependabotSelectedRepositoriesPage();

        assertThat(GitHubDependabotSelectedRepositoriesPageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotUpdateJobIsCopied() {
        final GitHubDependabotUpdateJob fixture = DependabotCatalogFixtures.dependabotUpdateJob();

        assertThat(GitHubDependabotUpdateJobBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependabotUpdateJobErrorIsCopied() {
        final GitHubDependabotUpdateJobError fixture = DependabotCatalogFixtures.dependabotUpdateJobError();

        assertThat(GitHubDependabotUpdateJobErrorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAlertsForEnterpriseFilterIsCopied() {
        final GitHubListAlertsForEnterpriseFilter fixture = DependabotCatalogFixtures.listAlertsForEnterpriseFilter();

        assertThat(GitHubListAlertsForEnterpriseFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAlertsForOrgFilterIsCopied() {
        final GitHubListAlertsForOrgFilter fixture = DependabotCatalogFixtures.listAlertsForOrgFilter();

        assertThat(GitHubListAlertsForOrgFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListDependabotAlertsForRepoFilterIsCopied() {
        final GitHubListDependabotAlertsForRepoFilter fixture =
                DependabotCatalogFixtures.listDependabotAlertsForRepoFilter();

        assertThat(GitHubListDependabotAlertsForRepoFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListDismissalRequestsForOrgFilterIsCopied() {
        final GitHubListDismissalRequestsForOrgFilter fixture =
                DependabotCatalogFixtures.listDismissalRequestsForOrgFilter();

        assertThat(GitHubListDismissalRequestsForOrgFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListDismissalRequestsForRepoFilterIsCopied() {
        final GitHubListDismissalRequestsForRepoFilter fixture =
                DependabotCatalogFixtures.listDismissalRequestsForRepoFilter();

        assertThat(GitHubListDismissalRequestsForRepoFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrgDependabotSecretIsCopied() {
        final GitHubOrgDependabotSecret fixture = DependabotCatalogFixtures.orgDependabotSecret();

        assertThat(GitHubOrgDependabotSecretBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrgDependabotSecretsPageIsCopied() {
        final GitHubOrgDependabotSecretsPage fixture = DependabotCatalogFixtures.orgDependabotSecretsPage();

        assertThat(GitHubOrgDependabotSecretsPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReviewDismissalRequestPayloadIsCopied() {
        final GitHubReviewDismissalRequestPayload fixture = DependabotCatalogFixtures.reviewDismissalRequestPayload();

        assertThat(GitHubReviewDismissalRequestPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReviewDismissalRequestResultIsCopied() {
        final GitHubReviewDismissalRequestResult fixture = DependabotCatalogFixtures.reviewDismissalRequestResult();

        assertThat(GitHubReviewDismissalRequestResultBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetRepositoryAccessDefaultLevelPayloadIsCopied() {
        final GitHubSetRepositoryAccessDefaultLevelPayload fixture =
                DependabotCatalogFixtures.setRepositoryAccessDefaultLevelPayload();

        assertThat(GitHubSetRepositoryAccessDefaultLevelPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetRepositoryRunnerSettingsPayloadIsCopied() {
        final GitHubSetRepositoryRunnerSettingsPayload fixture =
                DependabotCatalogFixtures.setRepositoryRunnerSettingsPayload();

        assertThat(GitHubSetRepositoryRunnerSettingsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetSelectedReposForOrgSecretPayloadIsCopied() {
        final GitHubSetSelectedReposForOrgSecretPayload fixture =
                DependabotCatalogFixtures.setSelectedReposForOrgSecretPayload();

        assertThat(GitHubSetSelectedReposForOrgSecretPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTriggerVersionUpdatePayloadIsCopied() {
        final GitHubTriggerVersionUpdatePayload fixture = DependabotCatalogFixtures.triggerVersionUpdatePayload();

        assertThat(GitHubTriggerVersionUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateAlertPayloadIsCopied() {
        final GitHubUpdateAlertPayload fixture = DependabotCatalogFixtures.updateAlertPayload();

        assertThat(GitHubUpdateAlertPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositoryAccessPayloadIsCopied() {
        final GitHubUpdateRepositoryAccessPayload fixture = DependabotCatalogFixtures.updateRepositoryAccessPayload();

        assertThat(GitHubUpdateRepositoryAccessPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
