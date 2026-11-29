package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayload(List<Long> selectedOrganizationIds) {
    public GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayload {
        selectedOrganizationIds = ListUtils.copyOf(selectedOrganizationIds, "selectedOrganizationIds");
    }
}
