package io.github.piotr_janczukowicz.github.api.privateregistries;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder {

    private String name;
    private GitHubPrivateRegistryType registryType;
    private GitHubPrivateRegistryAuthType authType;
    private String url;
    private String username;
    private Boolean replacesBase;
    private GitHubPrivateRegistryVisibility visibility;
    private List<Long> selectedRepositoryIds;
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

    private GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder() {}

    public static GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder builder() {
        return new GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder();
    }

    public static GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder builder(final GitHubOrgPrivateRegistryConfigurationWithSelectedRepositories from) {
        return new GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder()
                .name(from.name())
                .registryType(from.registryType())
                .authType(from.authType())
                .url(from.url())
                .username(from.username())
                .replacesBase(from.replacesBase())
                .visibility(from.visibility())
                .selectedRepositoryIds(from.selectedRepositoryIds())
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

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder registryType(final GitHubPrivateRegistryType registryType) {
        this.registryType = registryType;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder authType(final GitHubPrivateRegistryAuthType authType) {
        this.authType = authType;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder replacesBase(final Boolean replacesBase) {
        this.replacesBase = replacesBase;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder visibility(final GitHubPrivateRegistryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder selectedRepositoryIds(final List<Long> selectedRepositoryIds) {
        this.selectedRepositoryIds = selectedRepositoryIds;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder tenantId(final String tenantId) {
        this.tenantId = tenantId;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder awsRegion(final String awsRegion) {
        this.awsRegion = awsRegion;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder accountId(final String accountId) {
        this.accountId = accountId;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder roleName(final String roleName) {
        this.roleName = roleName;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder domain(final String domain) {
        this.domain = domain;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder domainOwner(final String domainOwner) {
        this.domainOwner = domainOwner;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder jfrogOidcProviderName(final String jfrogOidcProviderName) {
        this.jfrogOidcProviderName = jfrogOidcProviderName;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder audience(final String audience) {
        this.audience = audience;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder identityMappingName(final String identityMappingName) {
        this.identityMappingName = identityMappingName;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder namespace(final String namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder serviceSlug(final String serviceSlug) {
        this.serviceSlug = serviceSlug;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder apiHost(final String apiHost) {
        this.apiHost = apiHost;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder workloadIdentityProvider(final String workloadIdentityProvider) {
        this.workloadIdentityProvider = workloadIdentityProvider;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder serviceAccount(final String serviceAccount) {
        this.serviceAccount = serviceAccount;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositories build() {
        return new GitHubOrgPrivateRegistryConfigurationWithSelectedRepositories(name, registryType, authType, url, username, replacesBase, visibility, selectedRepositoryIds, tenantId, clientId, awsRegion, accountId, roleName, domain, domainOwner, jfrogOidcProviderName, audience, identityMappingName, namespace, serviceSlug, apiHost, workloadIdentityProvider, serviceAccount, createdAt, updatedAt);
    }
}
