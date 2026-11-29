package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubOrganizationPatGrantRequest(
        long id,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String reason,
        GitHubSimpleUser owner,
        GitHubOrganizationPatRepositorySelection repositorySelection,
        String repositoriesUrl,
        GitHubOrganizationPatPermissions permissions,

        Instant createdAt,

        long tokenId,
        String tokenName,
        boolean tokenExpired,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant tokenExpiresAt,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant tokenLastUsedAt) {
    public GitHubOrganizationPatGrantRequest {
        requireNonNull(owner, "owner");
        requireNonNull(repositorySelection, "repositorySelection");
        requireNonNull(repositoriesUrl, "repositoriesUrl");
        requireNonNull(permissions, "permissions");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(tokenName, "tokenName");
    }
}
