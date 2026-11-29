package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonEmpty;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubGetAgentMergeEnrollmentResponse(
        List<GitHubGetAgentMergeEnrollmentResponseAllowedAction> allowedActions,
        Instant createdAt,
        Instant updatedAt,
        GitHubGetAgentMergeEnrollmentResponseUser user) {
    public GitHubGetAgentMergeEnrollmentResponse {
        requireNonEmpty(allowedActions, "allowedActions");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(user, "user");
    }
}
