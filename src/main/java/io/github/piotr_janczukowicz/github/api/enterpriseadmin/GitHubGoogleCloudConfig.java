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
public record GitHubGoogleCloudConfig(String bucket, String keyId, String encryptedJsonCredentials)
        implements GitHubCreateAuditLogStreamVendorSpecific, GitHubUpdateAuditLogStreamVendorSpecific {
    public GitHubGoogleCloudConfig {
        requireNonNull(bucket, "bucket");
        requireNonNull(keyId, "keyId");
        requireNonNull(encryptedJsonCredentials, "encryptedJsonCredentials");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code encryptedJsonCredentials} redacted
     */
    @Override
    public String toString() {
        return "GitHubGoogleCloudConfig[bucket=" + bucket + ", keyId=" + keyId
                + ", encryptedJsonCredentials=<redacted>]";
    }
}
