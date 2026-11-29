package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireUniqueItems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubGrantCredentialAuthorizationsPayload(
        GitHubGrantCredentialAuthorizationsCredentialId credentialId,
        GitHubGrantCredentialAuthorizationsCredentialType credentialType,
        List<String> organizations) {
    private static final String PARAM_ORGANIZATIONS = "organizations";

    public GitHubGrantCredentialAuthorizationsPayload {
        requireNonNull(credentialId, "credentialId");
        requireNonNull(credentialType, "credentialType");
        organizations = ListUtils.copyOf(
                requireUniqueItems(requireSizeBetween(organizations, 1, 50, PARAM_ORGANIZATIONS), PARAM_ORGANIZATIONS),
                PARAM_ORGANIZATIONS);
    }
}
