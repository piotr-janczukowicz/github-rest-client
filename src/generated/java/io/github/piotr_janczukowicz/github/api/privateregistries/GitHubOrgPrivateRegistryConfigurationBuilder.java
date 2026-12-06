package io.github.piotr_janczukowicz.github.api.privateregistries;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubOrgPrivateRegistryConfigurationBuilder {

    private String name;
    private GitHubPrivateRegistryType registryType;
    private GitHubPrivateRegistryAuthType authType;
    private String url;
    private String username;
    private Boolean replacesBase;
    private GitHubPrivateRegistryVisibility visibility;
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
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubOrgPrivateRegistryConfigurationBuilder() {}

    public static GitHubOrgPrivateRegistryConfigurationBuilder builder() {
        return new GitHubOrgPrivateRegistryConfigurationBuilder();
    }

    public static GitHubOrgPrivateRegistryConfigurationBuilder builder(final GitHubOrgPrivateRegistryConfiguration from) {
        return new GitHubOrgPrivateRegistryConfigurationBuilder()
                .name(from.name())
                .registryType(from.registryType())
                .authType(from.authType())
                .url(from.url())
                .username(from.username())
                .replacesBase(from.replacesBase())
                .visibility(from.visibility())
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
                .serviceAccount(from.serviceAccount())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder registryType(final GitHubPrivateRegistryType registryType) {
        this.registryType = registryType;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder authType(final GitHubPrivateRegistryAuthType authType) {
        this.authType = authType;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder replacesBase(final Boolean replacesBase) {
        this.replacesBase = replacesBase;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder visibility(final GitHubPrivateRegistryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder tenantId(final String tenantId) {
        this.tenantId = tenantId;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder awsRegion(final String awsRegion) {
        this.awsRegion = awsRegion;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder accountId(final String accountId) {
        this.accountId = accountId;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder roleName(final String roleName) {
        this.roleName = roleName;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder domain(final String domain) {
        this.domain = domain;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder domainOwner(final String domainOwner) {
        this.domainOwner = domainOwner;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder jfrogOidcProviderName(final String jfrogOidcProviderName) {
        this.jfrogOidcProviderName = jfrogOidcProviderName;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder audience(final String audience) {
        this.audience = audience;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder identityMappingName(final String identityMappingName) {
        this.identityMappingName = identityMappingName;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder namespace(final String namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder serviceSlug(final String serviceSlug) {
        this.serviceSlug = serviceSlug;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder apiHost(final String apiHost) {
        this.apiHost = apiHost;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder workloadIdentityProvider(final String workloadIdentityProvider) {
        this.workloadIdentityProvider = workloadIdentityProvider;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder serviceAccount(final String serviceAccount) {
        this.serviceAccount = serviceAccount;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubOrgPrivateRegistryConfiguration build() {
        return new GitHubOrgPrivateRegistryConfiguration(name, registryType, authType, url, username, replacesBase, visibility, tenantId, clientId, awsRegion, accountId, roleName, domain, domainOwner, jfrogOidcProviderName, audience, identityMappingName, namespace, serviceSlug, apiHost, workloadIdentityProvider, serviceAccount, createdAt, updatedAt);
    }
}
