package io.github.piotr_janczukowicz.github.api.codesecurity;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CodeSecurityCatalogFixturesTest {

    @Test
    void attachConfigurationPayload_shouldEqualItsBuilderCopy() {
        final GitHubAttachConfigurationPayload fixture = CodeSecurityCatalogFixtures.attachConfigurationPayload();

        assertThat(GitHubAttachConfigurationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void attachEnterpriseConfigurationPayload_shouldEqualItsBuilderCopy() {
        final GitHubAttachEnterpriseConfigurationPayload fixture =
                CodeSecurityCatalogFixtures.attachEnterpriseConfigurationPayload();

        assertThat(GitHubAttachEnterpriseConfigurationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningDefaultSetupOptions_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningDefaultSetupOptions fixture =
                CodeSecurityCatalogFixtures.codeScanningDefaultSetupOptions();

        assertThat(GitHubCodeScanningDefaultSetupOptionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningOptions_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningOptions fixture = CodeSecurityCatalogFixtures.codeScanningOptions();

        assertThat(GitHubCodeScanningOptionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codeSecurityConfiguration_shouldEqualItsBuilderCopy() {
        final GitHubCodeSecurityConfiguration fixture = CodeSecurityCatalogFixtures.codeSecurityConfiguration();

        assertThat(GitHubCodeSecurityConfigurationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codeSecurityConfigurationCodeScanningDefaultSetupOptions_shouldEqualItsBuilderCopy() {
        final GitHubCodeSecurityConfigurationCodeScanningDefaultSetupOptions fixture =
                CodeSecurityCatalogFixtures.codeSecurityConfigurationCodeScanningDefaultSetupOptions();

        assertThat(GitHubCodeSecurityConfigurationCodeScanningDefaultSetupOptionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codeSecurityConfigurationCodeScanningOptions_shouldEqualItsBuilderCopy() {
        final GitHubCodeSecurityConfigurationCodeScanningOptions fixture =
                CodeSecurityCatalogFixtures.codeSecurityConfigurationCodeScanningOptions();

        assertThat(GitHubCodeSecurityConfigurationCodeScanningOptionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codeSecurityConfigurationForRepository_shouldEqualItsBuilderCopy() {
        final GitHubCodeSecurityConfigurationForRepository fixture =
                CodeSecurityCatalogFixtures.codeSecurityConfigurationForRepository();

        assertThat(GitHubCodeSecurityConfigurationForRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codeSecurityConfigurationRepositories_shouldEqualItsBuilderCopy() {
        final GitHubCodeSecurityConfigurationRepositories fixture =
                CodeSecurityCatalogFixtures.codeSecurityConfigurationRepositories();

        assertThat(GitHubCodeSecurityConfigurationRepositoriesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codeSecurityDefaultConfiguration_shouldEqualItsBuilderCopy() {
        final GitHubCodeSecurityDefaultConfiguration fixture =
                CodeSecurityCatalogFixtures.codeSecurityDefaultConfiguration();

        assertThat(GitHubCodeSecurityDefaultConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createConfigurationForEnterprisePayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateConfigurationForEnterprisePayload fixture =
                CodeSecurityCatalogFixtures.createConfigurationForEnterprisePayload();

        assertThat(GitHubCreateConfigurationForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createConfigurationPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateConfigurationPayload fixture = CodeSecurityCatalogFixtures.createConfigurationPayload();

        assertThat(GitHubCreateConfigurationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void dependencyGraphAutosubmitActionOptions_shouldEqualItsBuilderCopy() {
        final GitHubDependencyGraphAutosubmitActionOptions fixture =
                CodeSecurityCatalogFixtures.dependencyGraphAutosubmitActionOptions();

        assertThat(GitHubDependencyGraphAutosubmitActionOptionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void detachConfigurationPayload_shouldEqualItsBuilderCopy() {
        final GitHubDetachConfigurationPayload fixture = CodeSecurityCatalogFixtures.detachConfigurationPayload();

        assertThat(GitHubDetachConfigurationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getConfigurationsForOrgFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetConfigurationsForOrgFilter fixture = CodeSecurityCatalogFixtures.getConfigurationsForOrgFilter();

        assertThat(GitHubGetConfigurationsForOrgFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getRepositoriesForConfigurationFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetRepositoriesForConfigurationFilter fixture =
                CodeSecurityCatalogFixtures.getRepositoriesForConfigurationFilter();

        assertThat(GitHubGetRepositoriesForConfigurationFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getRepositoriesForEnterpriseConfigurationFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetRepositoriesForEnterpriseConfigurationFilter fixture =
                CodeSecurityCatalogFixtures.getRepositoriesForEnterpriseConfigurationFilter();

        assertThat(GitHubGetRepositoriesForEnterpriseConfigurationFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningDelegatedBypassOptions_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningDelegatedBypassOptions fixture =
                CodeSecurityCatalogFixtures.secretScanningDelegatedBypassOptions();

        assertThat(GitHubSecretScanningDelegatedBypassOptionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningDelegatedBypassOptionsInput_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningDelegatedBypassOptionsInput fixture =
                CodeSecurityCatalogFixtures.secretScanningDelegatedBypassOptionsInput();

        assertThat(GitHubSecretScanningDelegatedBypassOptionsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningDelegatedBypassReviewer_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningDelegatedBypassReviewer fixture =
                CodeSecurityCatalogFixtures.secretScanningDelegatedBypassReviewer();

        assertThat(GitHubSecretScanningDelegatedBypassReviewerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningDelegatedBypassReviewerInput_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningDelegatedBypassReviewerInput fixture =
                CodeSecurityCatalogFixtures.secretScanningDelegatedBypassReviewerInput();

        assertThat(GitHubSecretScanningDelegatedBypassReviewerInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setConfigurationAsDefaultForEnterprisePayload_shouldEqualItsBuilderCopy() {
        final GitHubSetConfigurationAsDefaultForEnterprisePayload fixture =
                CodeSecurityCatalogFixtures.setConfigurationAsDefaultForEnterprisePayload();

        assertThat(GitHubSetConfigurationAsDefaultForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setConfigurationAsDefaultForEnterpriseResponse_shouldEqualItsBuilderCopy() {
        final GitHubSetConfigurationAsDefaultForEnterpriseResponse fixture =
                CodeSecurityCatalogFixtures.setConfigurationAsDefaultForEnterpriseResponse();

        assertThat(GitHubSetConfigurationAsDefaultForEnterpriseResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setConfigurationAsDefaultPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetConfigurationAsDefaultPayload fixture =
                CodeSecurityCatalogFixtures.setConfigurationAsDefaultPayload();

        assertThat(GitHubSetConfigurationAsDefaultPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setConfigurationAsDefaultResponse_shouldEqualItsBuilderCopy() {
        final GitHubSetConfigurationAsDefaultResponse fixture =
                CodeSecurityCatalogFixtures.setConfigurationAsDefaultResponse();

        assertThat(GitHubSetConfigurationAsDefaultResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateConfigurationPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateConfigurationPayload fixture = CodeSecurityCatalogFixtures.updateConfigurationPayload();

        assertThat(GitHubUpdateConfigurationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseConfigurationPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseConfigurationPayload fixture =
                CodeSecurityCatalogFixtures.updateEnterpriseConfigurationPayload();

        assertThat(GitHubUpdateEnterpriseConfigurationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
