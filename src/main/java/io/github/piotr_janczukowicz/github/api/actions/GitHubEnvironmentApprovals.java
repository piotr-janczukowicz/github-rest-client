package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubEnvironmentApprovals(
        List<GitHubEnvironmentApprovalsEnvironment> environments,
        GitHubEnvironmentApprovalState state,
        GitHubSimpleUser user,
        String comment) {
    public GitHubEnvironmentApprovals {
        requireNonNull(environments, "environments");
        requireNonNull(state, "state");
        requireNonNull(user, "user");
        requireNonNull(comment, "comment");
    }
}
