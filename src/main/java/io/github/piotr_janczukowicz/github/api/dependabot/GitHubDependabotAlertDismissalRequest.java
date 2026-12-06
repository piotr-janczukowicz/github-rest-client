package io.github.piotr_janczukowicz.github.api.dependabot;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubDependabotAlertDismissalRequest(
        @Nullable Long id,
        @Nullable GitHubDependabotAlertDismissalRequestStatus status,
        @Nullable GitHubDependabotAlertDismissalRequestRequester requester,
        @Nullable Instant createdAt,
        @Nullable String url) {}
