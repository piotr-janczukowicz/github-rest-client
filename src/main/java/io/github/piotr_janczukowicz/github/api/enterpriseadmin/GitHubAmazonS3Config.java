package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(value = GitHubAmazonS3OidcConfig.class, name = "oidc"),
    @JsonSubTypes.Type(value = GitHubAmazonS3AccessKeysConfig.class, name = "access_keys")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "authentication_type",
        visible = true)
public sealed interface GitHubAmazonS3Config permits GitHubAmazonS3OidcConfig, GitHubAmazonS3AccessKeysConfig {}
