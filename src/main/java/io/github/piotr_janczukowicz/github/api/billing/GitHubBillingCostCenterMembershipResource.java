package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubBillingCostCenterMembershipResource(
        GitHubBillingCostCenterMembershipResourceType type,
        GitHubBillingCostCenterMembershipResourceIdentifier identifier) {
    public GitHubBillingCostCenterMembershipResource {
        requireNonNull(type, "type");
        requireNonNull(identifier, "identifier");
    }
}
