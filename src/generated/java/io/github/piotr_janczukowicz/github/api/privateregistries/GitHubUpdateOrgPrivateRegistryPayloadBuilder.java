package io.github.piotr_janczukowicz.github.api.privateregistries;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubUpdateOrgPrivateRegistryPayloadBuilder {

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

    private GitHubUpdateOrgPrivateRegistryPayloadBuilder() {}

    public static GitHubUpdateOrgPrivateRegistryPayloadBuilder builder() {
        return new GitHubUpdateOrgPrivateRegistryPayloadBuilder();
    }

    public static GitHubUpdateOrgPrivateRegistryPayloadBuilder builder(final GitHubUpdateOrgPrivateRegistryPayload from) {
        return new GitHubUpdateOrgPrivateRegistryPayloadBuilder()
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

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder registryType(final GitHubPrivateRegistryType registryType) {
        this.registryType = registryType;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder username(final OptionalNull<String> username) {
        this.username = username;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder replacesBase(final Boolean replacesBase) {
        this.replacesBase = replacesBase;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder encryptedValue(final String encryptedValue) {
        this.encryptedValue = encryptedValue;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder visibility(final GitHubPrivateRegistryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder selectedRepositoryIds(final List<Long> selectedRepositoryIds) {
        this.selectedRepositoryIds = selectedRepositoryIds;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder authType(final GitHubPrivateRegistryAuthType authType) {
        this.authType = authType;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder tenantId(final String tenantId) {
        this.tenantId = tenantId;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder awsRegion(final String awsRegion) {
        this.awsRegion = awsRegion;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder accountId(final String accountId) {
        this.accountId = accountId;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder roleName(final String roleName) {
        this.roleName = roleName;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder domain(final String domain) {
        this.domain = domain;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder domainOwner(final String domainOwner) {
        this.domainOwner = domainOwner;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder jfrogOidcProviderName(final String jfrogOidcProviderName) {
        this.jfrogOidcProviderName = jfrogOidcProviderName;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder audience(final String audience) {
        this.audience = audience;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder identityMappingName(final String identityMappingName) {
        this.identityMappingName = identityMappingName;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder namespace(final String namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder serviceSlug(final String serviceSlug) {
        this.serviceSlug = serviceSlug;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder apiHost(final String apiHost) {
        this.apiHost = apiHost;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder workloadIdentityProvider(final String workloadIdentityProvider) {
        this.workloadIdentityProvider = workloadIdentityProvider;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayloadBuilder serviceAccount(final String serviceAccount) {
        this.serviceAccount = serviceAccount;
        return this;
    }

    public GitHubUpdateOrgPrivateRegistryPayload build() {
        return new GitHubUpdateOrgPrivateRegistryPayload(registryType, url, username, replacesBase, encryptedValue, keyId, visibility, selectedRepositoryIds, authType, tenantId, clientId, awsRegion, accountId, roleName, domain, domainOwner, jfrogOidcProviderName, audience, identityMappingName, namespace, serviceSlug, apiHost, workloadIdentityProvider, serviceAccount);
    }
}
