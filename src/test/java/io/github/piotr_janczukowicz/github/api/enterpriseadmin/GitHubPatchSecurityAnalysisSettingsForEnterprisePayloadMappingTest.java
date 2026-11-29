package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubPatchSecurityAnalysisSettingsForEnterprisePayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutSecretScanningPushProtectionCustomLink_whenItIsNull() {
        final GitHubPatchSecurityAnalysisSettingsForEnterprisePayload value =
                GitHubPatchSecurityAnalysisSettingsForEnterprisePayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.patchSecurityAnalysisSettingsForEnterprisePayload())
                        .secretScanningPushProtectionCustomLink(null)
                        .build();
        final JsonNode expected = tree(
                "patch-security-analysis-settings-for-enterprise-payload-secret-scanning-push-protection-custom-link-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenSecretScanningPushProtectionCustomLinkIsAbsent() {
        final GitHubPatchSecurityAnalysisSettingsForEnterprisePayload decoded = decode(
                "patch-security-analysis-settings-for-enterprise-payload-secret-scanning-push-protection-custom-link-absent.json",
                GitHubPatchSecurityAnalysisSettingsForEnterprisePayload.class);

        assertThat(decoded.secretScanningPushProtectionCustomLink()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenSecretScanningPushProtectionCustomLinkIsOfNull() {
        final GitHubPatchSecurityAnalysisSettingsForEnterprisePayload value =
                GitHubPatchSecurityAnalysisSettingsForEnterprisePayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.patchSecurityAnalysisSettingsForEnterprisePayload())
                        .secretScanningPushProtectionCustomLink(OptionalNull.ofNull())
                        .build();
        final JsonNode expected = tree(
                "patch-security-analysis-settings-for-enterprise-payload-secret-scanning-push-protection-custom-link-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenSecretScanningPushProtectionCustomLinkIsJsonNull() {
        final GitHubPatchSecurityAnalysisSettingsForEnterprisePayload decoded = decode(
                "patch-security-analysis-settings-for-enterprise-payload-secret-scanning-push-protection-custom-link-null.json",
                GitHubPatchSecurityAnalysisSettingsForEnterprisePayload.class);

        assertThat(decoded.secretScanningPushProtectionCustomLink()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutSecretScanningNonProviderPatternsEnabledForNewRepositories_whenItIsNull() {
        final GitHubPatchSecurityAnalysisSettingsForEnterprisePayload value =
                GitHubPatchSecurityAnalysisSettingsForEnterprisePayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.patchSecurityAnalysisSettingsForEnterprisePayload())
                        .secretScanningNonProviderPatternsEnabledForNewRepositories(null)
                        .build();
        final JsonNode expected = tree(
                "patch-security-analysis-settings-for-enterprise-payload-secret-scanning-non-provider-patterns-enabled-for-new-repositories-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenSecretScanningNonProviderPatternsEnabledForNewRepositoriesIsAbsent() {
        final GitHubPatchSecurityAnalysisSettingsForEnterprisePayload decoded = decode(
                "patch-security-analysis-settings-for-enterprise-payload-secret-scanning-non-provider-patterns-enabled-for-new-repositories-absent.json",
                GitHubPatchSecurityAnalysisSettingsForEnterprisePayload.class);

        assertThat(decoded.secretScanningNonProviderPatternsEnabledForNewRepositories())
                .isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenSecretScanningNonProviderPatternsEnabledForNewRepositoriesIsOfNull() {
        final GitHubPatchSecurityAnalysisSettingsForEnterprisePayload value =
                GitHubPatchSecurityAnalysisSettingsForEnterprisePayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.patchSecurityAnalysisSettingsForEnterprisePayload())
                        .secretScanningNonProviderPatternsEnabledForNewRepositories(OptionalNull.ofNull())
                        .build();
        final JsonNode expected = tree(
                "patch-security-analysis-settings-for-enterprise-payload-secret-scanning-non-provider-patterns-enabled-for-new-repositories-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenSecretScanningNonProviderPatternsEnabledForNewRepositoriesIsJsonNull() {
        final GitHubPatchSecurityAnalysisSettingsForEnterprisePayload decoded = decode(
                "patch-security-analysis-settings-for-enterprise-payload-secret-scanning-non-provider-patterns-enabled-for-new-repositories-null.json",
                GitHubPatchSecurityAnalysisSettingsForEnterprisePayload.class);

        assertThat(decoded.secretScanningNonProviderPatternsEnabledForNewRepositories())
                .isEqualTo(OptionalNull.ofNull());
    }
}
