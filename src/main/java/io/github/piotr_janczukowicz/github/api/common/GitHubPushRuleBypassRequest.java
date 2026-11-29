package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubPushRuleBypassRequest(
        @Nullable Long id,
        @Nullable Integer number,
        @Nullable GitHubPushRuleBypassRequestRepository repository,
        @Nullable GitHubPushRuleBypassRequestOrganization organization,
        @Nullable GitHubPushRuleBypassRequestRequester requester,
        @Nullable String requestType,
        @Nullable List<GitHubPushRuleBypassRequestData> data,
        @Nullable String resourceIdentifier,
        @Nullable GitHubPushRuleBypassRequestStatus status,
        @Nullable String requesterComment,
        @Nullable Instant expiresAt,
        @Nullable Instant createdAt,
        @Nullable List<GitHubBypassResponse> responses,
        @Nullable String url,
        @Nullable String htmlUrl) {}
