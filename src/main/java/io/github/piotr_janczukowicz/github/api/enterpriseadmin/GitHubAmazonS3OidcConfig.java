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
public record GitHubAmazonS3OidcConfig(
        String bucket,
        String region,
        String keyId,
        GitHubAmazonS3OidcConfigAuthenticationType authenticationType,
        String arnRole)
        implements GitHubAmazonS3Config {
    public GitHubAmazonS3OidcConfig {
        requireNonNull(bucket, "bucket");
        requireNonNull(region, "region");
        requireNonNull(keyId, "keyId");
        requireNonNull(authenticationType, "authenticationType");
        requireNonNull(arnRole, "arnRole");
    }
}
