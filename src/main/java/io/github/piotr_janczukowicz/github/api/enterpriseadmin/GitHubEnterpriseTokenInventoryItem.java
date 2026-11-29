package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
@Deprecated
public record GitHubEnterpriseTokenInventoryItem(
        String inventoryId,
        @Nullable Long credentialId,
        @Nullable String hashedToken,
        @Nullable String fingerprint,
        GitHubEnterpriseTokenInventoryItemType itemType,
        GitHubEnterpriseTokenInventoryItemCredentialType credentialType,
        @Nullable String displayName,
        @Nullable GitHubEnterpriseTokenInventoryItemOwner owner,
        @Nullable GitHubEnterpriseTokenInventoryItemOwnerType ownerType,
        @Nullable GitHubEnterpriseTokenInventoryItemApplication application,
        GitHubEnterpriseTokenInventoryItemCredentialState credentialState,
        GitHubEnterpriseTokenInventoryItemAuthorizationState authorizationState,
        GitHubEnterpriseTokenInventoryItemEffectiveAccessState effectiveAccessState,
        @Nullable String stateReason,
        @Nullable Instant createdAt,
        @Nullable Instant firstCreatedAt,
        @Nullable Instant lastUsedAt,
        @Nullable Instant expiresAt,
        @Nullable Instant nextExpiresAt,
        @Nullable Integer credentialInstanceCount,
        boolean enterpriseAuthorized,
        int authorizationCount,
        List<GitHubEnterpriseTokenInventoryItemAuthorizedOrganization> authorizedOrganizations,
        @Nullable Integer ageDays,
        @Nullable Boolean neverExpires,
        @Nullable Boolean pastExpirationPolicy,
        @Nullable GitHubEnterpriseTokenInventoryItemPastExpirationPolicyBasis pastExpirationPolicyBasis,
        @Nullable Boolean expiryUnknown,
        @Nullable List<String> scopes,
        @Nullable Map<String, String> permissions,
        @Nullable GitHubEnterpriseTokenInventoryItemRepositorySelection repositorySelection) {
    public GitHubEnterpriseTokenInventoryItem {
        requireNonNull(inventoryId, "inventoryId");
        requireNonNull(itemType, "itemType");
        requireNonNull(credentialType, "credentialType");
        requireNonNull(credentialState, "credentialState");
        requireNonNull(authorizationState, "authorizationState");
        requireNonNull(effectiveAccessState, "effectiveAccessState");
        requireNonNull(authorizedOrganizations, "authorizedOrganizations");
    }
}
