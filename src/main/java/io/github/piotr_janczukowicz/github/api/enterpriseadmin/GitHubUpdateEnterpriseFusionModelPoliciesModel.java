package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubUpdateEnterpriseFusionModelPoliciesModel(
        String modelName, GitHubUpdateEnterpriseFusionModelPoliciesModelPolicyState policyState) {
    public GitHubUpdateEnterpriseFusionModelPoliciesModel {
        requireNonNull(modelName, "modelName");
        requireMinLength(modelName, 1, "modelName");
        requireNonNull(policyState, "policyState");
    }
}
