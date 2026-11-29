package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubUpdateEnterpriseFusionModelPoliciesResponseModel(
        String modelName,
        String displayName,
        GitHubUpdateEnterpriseFusionModelPoliciesResponseModelPolicyState policyState,
        GitHubUpdateEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState enterprisePolicyState,
        boolean editable,
        @Nullable Boolean requiredForCopilotFusionMax) {
    public GitHubUpdateEnterpriseFusionModelPoliciesResponseModel {
        requireNonNull(modelName, "modelName");
        requireNonNull(displayName, "displayName");
        requireNonNull(policyState, "policyState");
        requireNonNull(enterprisePolicyState, "enterprisePolicyState");
    }
}
