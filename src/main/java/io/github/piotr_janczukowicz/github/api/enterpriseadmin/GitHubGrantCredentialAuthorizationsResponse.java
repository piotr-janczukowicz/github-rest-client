package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonSubTypes({
    @JsonSubTypes.Type(value = GitHubGrantCredentialAuthorizationsResponseClassicPat.class, name = "classic_pat"),
    @JsonSubTypes.Type(value = GitHubGrantCredentialAuthorizationsResponseSshKey.class, name = "ssh_key")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "credential_type",
        visible = true,
        defaultImpl = GitHubGrantCredentialAuthorizationsResponseUnknown.class)
@Flavors(GitHubFlavor.GHEC)
public sealed interface GitHubGrantCredentialAuthorizationsResponse
        permits GitHubGrantCredentialAuthorizationsResponseClassicPat,
                GitHubGrantCredentialAuthorizationsResponseSshKey,
                GitHubGrantCredentialAuthorizationsResponseUnknown {}
