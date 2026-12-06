package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubEnterpriseTokenInventoryItemBuilder {

    private String inventoryId;
    private Long credentialId;
    private String hashedToken;
    private String fingerprint;
    private GitHubEnterpriseTokenInventoryItemType itemType;
    private GitHubEnterpriseTokenInventoryItemCredentialType credentialType;
    private String displayName;
    private GitHubEnterpriseTokenInventoryItemOwner owner;
    private GitHubEnterpriseTokenInventoryItemOwnerType ownerType;
    private GitHubEnterpriseTokenInventoryItemApplication application;
    private GitHubEnterpriseTokenInventoryItemCredentialState credentialState;
    private GitHubEnterpriseTokenInventoryItemAuthorizationState authorizationState;
    private GitHubEnterpriseTokenInventoryItemEffectiveAccessState effectiveAccessState;
    private String stateReason;
    private Instant createdAt;
    private Instant firstCreatedAt;
    private Instant lastUsedAt;
    private Instant expiresAt;
    private Instant nextExpiresAt;
    private Integer credentialInstanceCount;
    private boolean enterpriseAuthorized;
    private int authorizationCount;
    private List<GitHubEnterpriseTokenInventoryItemAuthorizedOrganization> authorizedOrganizations;
    private Integer ageDays;
    private Boolean neverExpires;
    private Boolean pastExpirationPolicy;
    private GitHubEnterpriseTokenInventoryItemPastExpirationPolicyBasis pastExpirationPolicyBasis;
    private Boolean expiryUnknown;
    private List<String> scopes;
    private Map<String, String> permissions;
    private GitHubEnterpriseTokenInventoryItemRepositorySelection repositorySelection;

    private GitHubEnterpriseTokenInventoryItemBuilder() {}

    public static GitHubEnterpriseTokenInventoryItemBuilder builder() {
        return new GitHubEnterpriseTokenInventoryItemBuilder();
    }

    public static GitHubEnterpriseTokenInventoryItemBuilder builder(final GitHubEnterpriseTokenInventoryItem from) {
        return new GitHubEnterpriseTokenInventoryItemBuilder()
                .inventoryId(from.inventoryId())
                .credentialId(from.credentialId())
                .hashedToken(from.hashedToken())
                .fingerprint(from.fingerprint())
                .itemType(from.itemType())
                .credentialType(from.credentialType())
                .displayName(from.displayName())
                .owner(from.owner())
                .ownerType(from.ownerType())
                .application(from.application())
                .credentialState(from.credentialState())
                .authorizationState(from.authorizationState())
                .effectiveAccessState(from.effectiveAccessState())
                .stateReason(from.stateReason())
                .createdAt(from.createdAt())
                .firstCreatedAt(from.firstCreatedAt())
                .lastUsedAt(from.lastUsedAt())
                .expiresAt(from.expiresAt())
                .nextExpiresAt(from.nextExpiresAt())
                .credentialInstanceCount(from.credentialInstanceCount())
                .enterpriseAuthorized(from.enterpriseAuthorized())
                .authorizationCount(from.authorizationCount())
                .authorizedOrganizations(from.authorizedOrganizations())
                .ageDays(from.ageDays())
                .neverExpires(from.neverExpires())
                .pastExpirationPolicy(from.pastExpirationPolicy())
                .pastExpirationPolicyBasis(from.pastExpirationPolicyBasis())
                .expiryUnknown(from.expiryUnknown())
                .scopes(from.scopes())
                .permissions(from.permissions())
                .repositorySelection(from.repositorySelection());
    }

    public GitHubEnterpriseTokenInventoryItemBuilder inventoryId(final String inventoryId) {
        this.inventoryId = inventoryId;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder credentialId(final Long credentialId) {
        this.credentialId = credentialId;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder hashedToken(final String hashedToken) {
        this.hashedToken = hashedToken;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder fingerprint(final String fingerprint) {
        this.fingerprint = fingerprint;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder itemType(final GitHubEnterpriseTokenInventoryItemType itemType) {
        this.itemType = itemType;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder credentialType(final GitHubEnterpriseTokenInventoryItemCredentialType credentialType) {
        this.credentialType = credentialType;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder owner(final GitHubEnterpriseTokenInventoryItemOwner owner) {
        this.owner = owner;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder ownerType(final GitHubEnterpriseTokenInventoryItemOwnerType ownerType) {
        this.ownerType = ownerType;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder application(final GitHubEnterpriseTokenInventoryItemApplication application) {
        this.application = application;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder credentialState(final GitHubEnterpriseTokenInventoryItemCredentialState credentialState) {
        this.credentialState = credentialState;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder authorizationState(final GitHubEnterpriseTokenInventoryItemAuthorizationState authorizationState) {
        this.authorizationState = authorizationState;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder effectiveAccessState(final GitHubEnterpriseTokenInventoryItemEffectiveAccessState effectiveAccessState) {
        this.effectiveAccessState = effectiveAccessState;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder stateReason(final String stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder firstCreatedAt(final Instant firstCreatedAt) {
        this.firstCreatedAt = firstCreatedAt;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder lastUsedAt(final Instant lastUsedAt) {
        this.lastUsedAt = lastUsedAt;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder nextExpiresAt(final Instant nextExpiresAt) {
        this.nextExpiresAt = nextExpiresAt;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder credentialInstanceCount(final Integer credentialInstanceCount) {
        this.credentialInstanceCount = credentialInstanceCount;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder enterpriseAuthorized(final boolean enterpriseAuthorized) {
        this.enterpriseAuthorized = enterpriseAuthorized;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder authorizationCount(final int authorizationCount) {
        this.authorizationCount = authorizationCount;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder authorizedOrganizations(final List<GitHubEnterpriseTokenInventoryItemAuthorizedOrganization> authorizedOrganizations) {
        this.authorizedOrganizations = authorizedOrganizations;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder ageDays(final Integer ageDays) {
        this.ageDays = ageDays;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder neverExpires(final Boolean neverExpires) {
        this.neverExpires = neverExpires;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder pastExpirationPolicy(final Boolean pastExpirationPolicy) {
        this.pastExpirationPolicy = pastExpirationPolicy;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder pastExpirationPolicyBasis(final GitHubEnterpriseTokenInventoryItemPastExpirationPolicyBasis pastExpirationPolicyBasis) {
        this.pastExpirationPolicyBasis = pastExpirationPolicyBasis;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder expiryUnknown(final Boolean expiryUnknown) {
        this.expiryUnknown = expiryUnknown;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder scopes(final List<String> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder permissions(final Map<String, String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemBuilder repositorySelection(final GitHubEnterpriseTokenInventoryItemRepositorySelection repositorySelection) {
        this.repositorySelection = repositorySelection;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItem build() {
        return new GitHubEnterpriseTokenInventoryItem(inventoryId, credentialId, hashedToken, fingerprint, itemType, credentialType, displayName, owner, ownerType, application, credentialState, authorizationState, effectiveAccessState, stateReason, createdAt, firstCreatedAt, lastUsedAt, expiresAt, nextExpiresAt, credentialInstanceCount, enterpriseAuthorized, authorizationCount, authorizedOrganizations, ageDays, neverExpires, pastExpirationPolicy, pastExpirationPolicyBasis, expiryUnknown, scopes, permissions, repositorySelection);
    }
}
