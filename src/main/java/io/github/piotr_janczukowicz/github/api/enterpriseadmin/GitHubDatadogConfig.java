package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubDatadogConfig(String encryptedToken, GitHubDatadogConfigSite site, String keyId)
        implements GitHubCreateAuditLogStreamVendorSpecific, GitHubUpdateAuditLogStreamVendorSpecific {
    public GitHubDatadogConfig {
        requireNonNull(encryptedToken, "encryptedToken");
        requireNonNull(site, "site");
        requireNonNull(keyId, "keyId");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code encryptedToken} redacted
     */
    @Override
    public String toString() {
        return "GitHubDatadogConfig[encryptedToken=<redacted>, site=" + site + ", keyId=" + keyId + "]";
    }
}
