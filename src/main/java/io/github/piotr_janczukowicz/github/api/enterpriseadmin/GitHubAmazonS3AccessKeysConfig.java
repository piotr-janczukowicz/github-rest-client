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
public record GitHubAmazonS3AccessKeysConfig(
        String bucket,
        String region,
        String keyId,
        GitHubAmazonS3AccessKeysConfigAuthenticationType authenticationType,
        String encryptedSecretKey,
        String encryptedAccessKeyId)
        implements GitHubAmazonS3Config {
    public GitHubAmazonS3AccessKeysConfig {
        requireNonNull(bucket, "bucket");
        requireNonNull(region, "region");
        requireNonNull(keyId, "keyId");
        requireNonNull(authenticationType, "authenticationType");
        requireNonNull(encryptedSecretKey, "encryptedSecretKey");
        requireNonNull(encryptedAccessKeyId, "encryptedAccessKeyId");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code encryptedSecretKey}, {@code encryptedAccessKeyId} redacted
     */
    @Override
    public String toString() {
        return "GitHubAmazonS3AccessKeysConfig[bucket=" + bucket + ", region=" + region + ", keyId=" + keyId
                + ", authenticationType=" + authenticationType
                + ", encryptedSecretKey=<redacted>, encryptedAccessKeyId=<redacted>]";
    }
}
