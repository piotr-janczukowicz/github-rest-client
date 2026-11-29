package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
@Deprecated
public record GitHubPatchSecurityAnalysisSettingsForEnterprisePayload(
        @Nullable Boolean advancedSecurityEnabledForNewRepositories,
        @Nullable Boolean advancedSecurityEnabledNewUserNamespaceRepos,
        @Nullable Boolean dependabotAlertsEnabledForNewRepositories,
        @Nullable Boolean secretScanningEnabledForNewRepositories,
        @Nullable Boolean secretScanningPushProtectionEnabledForNewRepositories,
        @Nullable OptionalNull<String> secretScanningPushProtectionCustomLink,
        @Nullable OptionalNull<Boolean> secretScanningNonProviderPatternsEnabledForNewRepositories) {}
