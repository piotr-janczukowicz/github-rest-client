package io.github.piotr_janczukowicz.github.api.dependabot;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubDismissalRequestResponse;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubDependabotDismissalRequest(
        @Nullable Long id,
        @Nullable Long number,
        @Nullable GitHubDependabotDismissalRequestRepository repository,
        @Nullable GitHubDependabotDismissalRequestOrganization organization,
        @Nullable GitHubDependabotDismissalRequestRequester requester,
        @Nullable String requestType,
        @Nullable List<GitHubDependabotDismissalRequestData> data,
        @Nullable String resourceIdentifier,
        @Nullable GitHubDependabotDismissalRequestStatus status,
        @Nullable String requesterComment,
        @Nullable Instant expiresAt,
        @Nullable Instant createdAt,
        @Nullable List<GitHubDismissalRequestResponse> responses,
        @Nullable String url,
        @Nullable String htmlUrl) {}
