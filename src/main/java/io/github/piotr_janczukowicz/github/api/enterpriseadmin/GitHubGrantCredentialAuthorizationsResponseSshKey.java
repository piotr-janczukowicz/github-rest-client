package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubGrantCredentialAuthorizationsResponseSshKey(
        long credentialId,
        GitHubGrantCredentialAuthorizationsCredentialType credentialType,
        String fingerprint,
        List<String> organizations)
        implements GitHubGrantCredentialAuthorizationsResponse {
    public GitHubGrantCredentialAuthorizationsResponseSshKey {
        requireNonNull(credentialType, "credentialType");
        requireNonNull(fingerprint, "fingerprint");
        requireNonNull(organizations, "organizations");
    }
}
