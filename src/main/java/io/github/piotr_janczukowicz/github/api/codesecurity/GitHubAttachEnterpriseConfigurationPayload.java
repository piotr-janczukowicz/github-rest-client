package io.github.piotr_janczukowicz.github.api.codesecurity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubAttachEnterpriseConfigurationPayload(GitHubAttachEnterpriseConfigurationScope scope) {
    public GitHubAttachEnterpriseConfigurationPayload {
        requireNonNull(scope, "scope");
    }
}
