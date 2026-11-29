package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubRepositoryAdvisoryCredit(
        GitHubSimpleUser user, GitHubSecurityAdvisoryCreditType type, GitHubRepositoryAdvisoryCreditState state) {
    public GitHubRepositoryAdvisoryCredit {
        requireNonNull(user, "user");
        requireNonNull(type, "type");
        requireNonNull(state, "state");
    }
}
