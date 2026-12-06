package io.github.piotr_janczukowicz.github.api.dependabot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubDependabotSecretsPage(int totalCount, List<GitHubDependabotSecret> secrets) {
    public GitHubDependabotSecretsPage {
        requireNonNull(secrets, "secrets");
    }
}
