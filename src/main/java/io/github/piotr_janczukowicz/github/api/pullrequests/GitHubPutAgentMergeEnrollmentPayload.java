package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonEmpty;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireUniqueItems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubPutAgentMergeEnrollmentPayload(List<GitHubPutAgentMergeEnrollmentAllowedAction> allowedActions) {
    private static final String PARAM_ALLOWED_ACTIONS = "allowedActions";

    public GitHubPutAgentMergeEnrollmentPayload {
        allowedActions = ListUtils.copyOf(
                requireUniqueItems(requireNonEmpty(allowedActions, PARAM_ALLOWED_ACTIONS), PARAM_ALLOWED_ACTIONS),
                PARAM_ALLOWED_ACTIONS);
    }
}
