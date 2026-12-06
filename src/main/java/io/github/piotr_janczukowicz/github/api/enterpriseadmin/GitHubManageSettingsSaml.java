package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
public record GitHubManageSettingsSaml(
        @Nullable String ssoUrl,
        @Nullable String certificate,
        @Nullable String certificatePath,
        @Nullable String issuer,
        @Nullable Boolean idpInitiatedSso,
        @Nullable Boolean disableAdminDemote) {}
