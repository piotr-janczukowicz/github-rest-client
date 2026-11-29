package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubBypassResponse;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubSecretScanningDismissalRequest(
        @Nullable Long id,
        @Nullable Integer number,
        @Nullable GitHubSecretScanningDismissalRequestRepository repository,
        @Nullable GitHubSecretScanningDismissalRequestOrganization organization,
        @Nullable GitHubSecretScanningDismissalRequestRequester requester,
        @Nullable String requestType,
        @Nullable List<GitHubSecretScanningDismissalRequestData> data,
        @Nullable String resourceIdentifier,
        @Nullable GitHubSecretScanningDismissalRequestStatus status,
        @Nullable String requesterComment,
        @Nullable Instant expiresAt,
        @Nullable Instant createdAt,
        @Nullable List<GitHubBypassResponse> responses,
        @Nullable String url,
        @Nullable String htmlUrl) {}
