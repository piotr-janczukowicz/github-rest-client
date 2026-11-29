package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGlobalAdvisoryCredit(GitHubSimpleUser user, GitHubSecurityAdvisoryCreditType type) {
    public GitHubGlobalAdvisoryCredit {
        requireNonNull(user, "user");
        requireNonNull(type, "type");
    }
}
