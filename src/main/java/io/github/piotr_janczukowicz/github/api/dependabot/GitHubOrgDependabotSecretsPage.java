package io.github.piotr_janczukowicz.github.api.dependabot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubOrgDependabotSecretsPage(int totalCount, List<GitHubOrgDependabotSecret> secrets) {
    public GitHubOrgDependabotSecretsPage {
        requireNonNull(secrets, "secrets");
    }
}
