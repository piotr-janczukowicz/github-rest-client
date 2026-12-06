package io.github.piotr_janczukowicz.github.api.privateregistries;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubCreateOrgPrivateRegistryPayloadBuilder {

    private GitHubPrivateRegistryType registryType;
    private String url;
    private OptionalNull<String> username;
    private Boolean replacesBase;
    private String encryptedValue;
    private String keyId;
    private GitHubPrivateRegistryVisibility visibility;
    private List<Long> selectedRepositoryIds;
    private GitHubPrivateRegistryAuthType authType;
    private String tenantId;
    private String clientId;
    private String awsRegion;
    private String accountId;
    private String roleName;
    private String domain;
    private String domainOwner;
    private String jfrogOidcProviderName;
    private String audience;
    private String identityMappingName;
    private String namespace;
    private String serviceSlug;
    private String apiHost;
    private String workloadIdentityProvider;
    private String serviceAccount;

    private GitHubCreateOrgPrivateRegistryPayloadBuilder() {}

    public static GitHubCreateOrgPrivateRegistryPayloadBuilder builder() {
        return new GitHubCreateOrgPrivateRegistryPayloadBuilder();
    }

    public static GitHubCreateOrgPrivateRegistryPayloadBuilder builder(final GitHubCreateOrgPrivateRegistryPayload from) {
        return new GitHubCreateOrgPrivateRegistryPayloadBuilder()
                .registryType(from.registryType())
                .url(from.url())
                .username(from.username())
                .replacesBase(from.replacesBase())
                .encryptedValue(from.encryptedValue())
                .keyId(from.keyId())
                .visibility(from.visibility())
                .selectedRepositoryIds(from.selectedRepositoryIds())
                .authType(from.authType())
                .tenantId(from.tenantId())
                .clientId(from.clientId())
                .awsRegion(from.awsRegion())
                .accountId(from.accountId())
                .roleName(from.roleName())
                .domain(from.domain())
                .domainOwner(from.domainOwner())
                .jfrogOidcProviderName(from.jfrogOidcProviderName())
                .audience(from.audience())
                .identityMappingName(from.identityMappingName())
                .namespace(from.namespace())
                .serviceSlug(from.serviceSlug())
                .apiHost(from.apiHost())
                .workloadIdentityProvider(from.workloadIdentityProvider())
                .serviceAccount(from.serviceAccount());
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder registryType(final GitHubPrivateRegistryType registryType) {
        this.registryType = registryType;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder username(final OptionalNull<String> username) {
        this.username = username;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder replacesBase(final Boolean replacesBase) {
        this.replacesBase = replacesBase;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder encryptedValue(final String encryptedValue) {
        this.encryptedValue = encryptedValue;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder visibility(final GitHubPrivateRegistryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder selectedRepositoryIds(final List<Long> selectedRepositoryIds) {
        this.selectedRepositoryIds = selectedRepositoryIds;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder authType(final GitHubPrivateRegistryAuthType authType) {
        this.authType = authType;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder tenantId(final String tenantId) {
        this.tenantId = tenantId;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder awsRegion(final String awsRegion) {
        this.awsRegion = awsRegion;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder accountId(final String accountId) {
        this.accountId = accountId;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder roleName(final String roleName) {
        this.roleName = roleName;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder domain(final String domain) {
        this.domain = domain;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder domainOwner(final String domainOwner) {
        this.domainOwner = domainOwner;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder jfrogOidcProviderName(final String jfrogOidcProviderName) {
        this.jfrogOidcProviderName = jfrogOidcProviderName;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder audience(final String audience) {
        this.audience = audience;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder identityMappingName(final String identityMappingName) {
        this.identityMappingName = identityMappingName;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder namespace(final String namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder serviceSlug(final String serviceSlug) {
        this.serviceSlug = serviceSlug;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder apiHost(final String apiHost) {
        this.apiHost = apiHost;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder workloadIdentityProvider(final String workloadIdentityProvider) {
        this.workloadIdentityProvider = workloadIdentityProvider;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayloadBuilder serviceAccount(final String serviceAccount) {
        this.serviceAccount = serviceAccount;
        return this;
    }

    public GitHubCreateOrgPrivateRegistryPayload build() {
        return new GitHubCreateOrgPrivateRegistryPayload(registryType, url, username, replacesBase, encryptedValue, keyId, visibility, selectedRepositoryIds, authType, tenantId, clientId, awsRegion, accountId, roleName, domain, domainOwner, jfrogOidcProviderName, audience, identityMappingName, namespace, serviceSlug, apiHost, workloadIdentityProvider, serviceAccount);
    }
}
