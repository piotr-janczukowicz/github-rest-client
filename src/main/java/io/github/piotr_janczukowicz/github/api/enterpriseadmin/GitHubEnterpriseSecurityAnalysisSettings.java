package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
@Deprecated
public record GitHubEnterpriseSecurityAnalysisSettings(
        boolean advancedSecurityEnabledForNewRepositories,
        @Nullable Boolean advancedSecurityEnabledForNewUserNamespaceRepositories,
        boolean dependabotAlertsEnabledForNewRepositories,
        boolean secretScanningEnabledForNewRepositories,
        boolean secretScanningPushProtectionEnabledForNewRepositories,
        @Nullable String secretScanningPushProtectionCustomLink,
        @Nullable Boolean secretScanningNonProviderPatternsEnabledForNewRepositories,
        @Nullable Boolean secretScanningValidityChecksEnabled) {}
