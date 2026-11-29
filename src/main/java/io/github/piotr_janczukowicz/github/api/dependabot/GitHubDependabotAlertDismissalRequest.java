package io.github.piotr_janczukowicz.github.api.dependabot;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubDependabotAlertDismissalRequest(
        @Nullable Long id,
        @Nullable GitHubDependabotAlertDismissalRequestStatus status,
        @Nullable GitHubDependabotAlertDismissalRequestRequester requester,
        @Nullable Instant createdAt,
        @Nullable String url) {}
