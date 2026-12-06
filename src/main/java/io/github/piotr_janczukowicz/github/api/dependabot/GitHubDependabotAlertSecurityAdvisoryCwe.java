package io.github.piotr_janczukowicz.github.api.dependabot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubDependabotAlertSecurityAdvisoryCwe(String cweId, String name) {
    public GitHubDependabotAlertSecurityAdvisoryCwe {
        requireNonNull(cweId, "cweId");
        requireNonNull(name, "name");
    }
}
