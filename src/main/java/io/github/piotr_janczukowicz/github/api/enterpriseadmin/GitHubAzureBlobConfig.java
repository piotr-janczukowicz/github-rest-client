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
public record GitHubAzureBlobConfig(String keyId, String encryptedSasUrl, String container)
        implements GitHubCreateAuditLogStreamVendorSpecific, GitHubUpdateAuditLogStreamVendorSpecific {
    public GitHubAzureBlobConfig {
        requireNonNull(keyId, "keyId");
        requireNonNull(encryptedSasUrl, "encryptedSasUrl");
        requireNonNull(container, "container");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code encryptedSasUrl} redacted
     */
    @Override
    public String toString() {
        return "GitHubAzureBlobConfig[keyId=" + keyId + ", encryptedSasUrl=<redacted>, container=" + container + "]";
    }
}
