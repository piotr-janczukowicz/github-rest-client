package io.github.piotr_janczukowicz.github.api.branches;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubBranchRestrictionPolicyApp(
        @Nullable Long id,
        @Nullable String slug,
        @Nullable String nodeId,
        @Nullable GitHubBranchRestrictionPolicyAppOwner owner,
        @Nullable String name,
        @Nullable String clientId,
        @Nullable String description,
        @Nullable String externalUrl,
        @Nullable String htmlUrl,

        @Nullable Instant createdAt,

        @Nullable Instant updatedAt,

        @Nullable GitHubBranchRestrictionPolicyAppPermissions permissions,
        @Nullable List<String> events) {}
