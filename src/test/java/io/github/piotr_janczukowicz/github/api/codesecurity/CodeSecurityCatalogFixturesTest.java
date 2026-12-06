package io.github.piotr_janczukowicz.github.api.codesecurity;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CodeSecurityCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAttachConfigurationPayloadIsCopied() {
        final GitHubAttachConfigurationPayload fixture = CodeSecurityCatalogFixtures.attachConfigurationPayload();

        assertThat(GitHubAttachConfigurationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAttachEnterpriseConfigurationPayloadIsCopied() {
        final GitHubAttachEnterpriseConfigurationPayload fixture =
                CodeSecurityCatalogFixtures.attachEnterpriseConfigurationPayload();

        assertThat(GitHubAttachEnterpriseConfigurationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningDefaultSetupOptionsIsCopied() {
        final GitHubCodeScanningDefaultSetupOptions fixture =
                CodeSecurityCatalogFixtures.codeScanningDefaultSetupOptions();

        assertThat(GitHubCodeScanningDefaultSetupOptionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningOptionsIsCopied() {
        final GitHubCodeScanningOptions fixture = CodeSecurityCatalogFixtures.codeScanningOptions();

        assertThat(GitHubCodeScanningOptionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeSecurityConfigurationIsCopied() {
        final GitHubCodeSecurityConfiguration fixture = CodeSecurityCatalogFixtures.codeSecurityConfiguration();

        assertThat(GitHubCodeSecurityConfigurationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeSecurityConfigurationCodeScanningDefaultSetupOptionsIsCopied() {
        final GitHubCodeSecurityConfigurationCodeScanningDefaultSetupOptions fixture =
                CodeSecurityCatalogFixtures.codeSecurityConfigurationCodeScanningDefaultSetupOptions();

        assertThat(GitHubCodeSecurityConfigurationCodeScanningDefaultSetupOptionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeSecurityConfigurationCodeScanningOptionsIsCopied() {
        final GitHubCodeSecurityConfigurationCodeScanningOptions fixture =
                CodeSecurityCatalogFixtures.codeSecurityConfigurationCodeScanningOptions();

        assertThat(GitHubCodeSecurityConfigurationCodeScanningOptionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeSecurityConfigurationForRepositoryIsCopied() {
        final GitHubCodeSecurityConfigurationForRepository fixture =
                CodeSecurityCatalogFixtures.codeSecurityConfigurationForRepository();

        assertThat(GitHubCodeSecurityConfigurationForRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeSecurityConfigurationRepositoriesIsCopied() {
        final GitHubCodeSecurityConfigurationRepositories fixture =
                CodeSecurityCatalogFixtures.codeSecurityConfigurationRepositories();

        assertThat(GitHubCodeSecurityConfigurationRepositoriesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeSecurityDefaultConfigurationIsCopied() {
        final GitHubCodeSecurityDefaultConfiguration fixture =
                CodeSecurityCatalogFixtures.codeSecurityDefaultConfiguration();

        assertThat(GitHubCodeSecurityDefaultConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateConfigurationForEnterprisePayloadIsCopied() {
        final GitHubCreateConfigurationForEnterprisePayload fixture =
                CodeSecurityCatalogFixtures.createConfigurationForEnterprisePayload();

        assertThat(GitHubCreateConfigurationForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateConfigurationPayloadIsCopied() {
        final GitHubCreateConfigurationPayload fixture = CodeSecurityCatalogFixtures.createConfigurationPayload();

        assertThat(GitHubCreateConfigurationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependencyGraphAutosubmitActionOptionsIsCopied() {
        final GitHubDependencyGraphAutosubmitActionOptions fixture =
                CodeSecurityCatalogFixtures.dependencyGraphAutosubmitActionOptions();

        assertThat(GitHubDependencyGraphAutosubmitActionOptionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDetachConfigurationPayloadIsCopied() {
        final GitHubDetachConfigurationPayload fixture = CodeSecurityCatalogFixtures.detachConfigurationPayload();

        assertThat(GitHubDetachConfigurationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetConfigurationsForOrgFilterIsCopied() {
        final GitHubGetConfigurationsForOrgFilter fixture = CodeSecurityCatalogFixtures.getConfigurationsForOrgFilter();

        assertThat(GitHubGetConfigurationsForOrgFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetRepositoriesForConfigurationFilterIsCopied() {
        final GitHubGetRepositoriesForConfigurationFilter fixture =
                CodeSecurityCatalogFixtures.getRepositoriesForConfigurationFilter();

        assertThat(GitHubGetRepositoriesForConfigurationFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetRepositoriesForEnterpriseConfigurationFilterIsCopied() {
        final GitHubGetRepositoriesForEnterpriseConfigurationFilter fixture =
                CodeSecurityCatalogFixtures.getRepositoriesForEnterpriseConfigurationFilter();

        assertThat(GitHubGetRepositoriesForEnterpriseConfigurationFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningDelegatedBypassOptionsIsCopied() {
        final GitHubSecretScanningDelegatedBypassOptions fixture =
                CodeSecurityCatalogFixtures.secretScanningDelegatedBypassOptions();

        assertThat(GitHubSecretScanningDelegatedBypassOptionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningDelegatedBypassOptionsInputIsCopied() {
        final GitHubSecretScanningDelegatedBypassOptionsInput fixture =
                CodeSecurityCatalogFixtures.secretScanningDelegatedBypassOptionsInput();

        assertThat(GitHubSecretScanningDelegatedBypassOptionsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningDelegatedBypassReviewerIsCopied() {
        final GitHubSecretScanningDelegatedBypassReviewer fixture =
                CodeSecurityCatalogFixtures.secretScanningDelegatedBypassReviewer();

        assertThat(GitHubSecretScanningDelegatedBypassReviewerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningDelegatedBypassReviewerInputIsCopied() {
        final GitHubSecretScanningDelegatedBypassReviewerInput fixture =
                CodeSecurityCatalogFixtures.secretScanningDelegatedBypassReviewerInput();

        assertThat(GitHubSecretScanningDelegatedBypassReviewerInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetConfigurationAsDefaultForEnterprisePayloadIsCopied() {
        final GitHubSetConfigurationAsDefaultForEnterprisePayload fixture =
                CodeSecurityCatalogFixtures.setConfigurationAsDefaultForEnterprisePayload();

        assertThat(GitHubSetConfigurationAsDefaultForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetConfigurationAsDefaultForEnterpriseResponseIsCopied() {
        final GitHubSetConfigurationAsDefaultForEnterpriseResponse fixture =
                CodeSecurityCatalogFixtures.setConfigurationAsDefaultForEnterpriseResponse();

        assertThat(GitHubSetConfigurationAsDefaultForEnterpriseResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetConfigurationAsDefaultPayloadIsCopied() {
        final GitHubSetConfigurationAsDefaultPayload fixture =
                CodeSecurityCatalogFixtures.setConfigurationAsDefaultPayload();

        assertThat(GitHubSetConfigurationAsDefaultPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetConfigurationAsDefaultResponseIsCopied() {
        final GitHubSetConfigurationAsDefaultResponse fixture =
                CodeSecurityCatalogFixtures.setConfigurationAsDefaultResponse();

        assertThat(GitHubSetConfigurationAsDefaultResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateConfigurationPayloadIsCopied() {
        final GitHubUpdateConfigurationPayload fixture = CodeSecurityCatalogFixtures.updateConfigurationPayload();

        assertThat(GitHubUpdateConfigurationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseConfigurationPayloadIsCopied() {
        final GitHubUpdateEnterpriseConfigurationPayload fixture =
                CodeSecurityCatalogFixtures.updateEnterpriseConfigurationPayload();

        assertThat(GitHubUpdateEnterpriseConfigurationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
