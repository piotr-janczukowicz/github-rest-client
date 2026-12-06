package io.github.piotr_janczukowicz.github.api.dependabot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubDependabotAlertSecurityAdvisoryIdentifier(
        GitHubDependabotAlertSecurityAdvisoryIdentifierType type, String value) {
    public GitHubDependabotAlertSecurityAdvisoryIdentifier {
        requireNonNull(type, "type");
        requireNonNull(value, "value");
    }
}
