package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubUpdatePatAccessPayload(GitHubOrganizationPatAccessUpdateAction action) {
    public GitHubUpdatePatAccessPayload {
        requireNonNull(action, "action");
    }
}
