package io.github.piotr_janczukowicz.github.api.privateregistries;

import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;

public final class PrivateRegistriesCatalogFixtures {

    private PrivateRegistriesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubCreateOrgPrivateRegistryPayload createOrgPrivateRegistryPayload() {
        return GitHubCreateOrgPrivateRegistryPayloadBuilder.builder()
                .registryType(GitHubPrivateRegistryType.MAVEN_REPOSITORY)
                .url("url")
                .username(OptionalNull.of("username"))
                .replacesBase(true)
                .encryptedValue("AA==")
                .keyId("key_id")
                .visibility(GitHubPrivateRegistryVisibility.ALL)
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .authType(GitHubPrivateRegistryAuthType.TOKEN)
                .tenantId("tenant_id")
                .clientId("client_id")
                .awsRegion("aws_region")
                .accountId("account_id")
                .roleName("role_name")
                .domain("domain")
                .domainOwner("domain_owner")
                .jfrogOidcProviderName("jfrog_oidc_provider_name")
                .audience("audience")
                .identityMappingName("identity_mapping_name")
                .namespace("namespace")
                .serviceSlug("service_slug")
                .apiHost("api_host")
                .workloadIdentityProvider("workload_identity_provider")
                .serviceAccount("service_account")
                .build();
    }

    public static GitHubOrgPrivateRegistryConfiguration orgPrivateRegistryConfiguration() {
        return GitHubOrgPrivateRegistryConfigurationBuilder.builder()
                .name("MAVEN_REPOSITORY_SECRET")
                .registryType(GitHubPrivateRegistryType.MAVEN_REPOSITORY)
                .authType(GitHubPrivateRegistryAuthType.TOKEN)
                .url("url")
                .username("monalisa")
                .replacesBase(true)
                .visibility(GitHubPrivateRegistryVisibility.ALL)
                .tenantId("tenant_id")
                .clientId("client_id")
                .awsRegion("aws_region")
                .accountId("account_id")
                .roleName("role_name")
                .domain("domain")
                .domainOwner("domain_owner")
                .jfrogOidcProviderName("jfrog_oidc_provider_name")
                .audience("audience")
                .identityMappingName("identity_mapping_name")
                .namespace("namespace")
                .serviceSlug("service_slug")
                .apiHost("api_host")
                .workloadIdentityProvider("workload_identity_provider")
                .serviceAccount("service_account")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubOrgPrivateRegistryConfigurationWithSelectedRepositories
            orgPrivateRegistryConfigurationWithSelectedRepositories() {
        return GitHubOrgPrivateRegistryConfigurationWithSelectedRepositoriesBuilder.builder()
                .name("MAVEN_REPOSITORY_SECRET")
                .registryType(GitHubPrivateRegistryType.MAVEN_REPOSITORY)
                .authType(GitHubPrivateRegistryAuthType.TOKEN)
                .url("url")
                .username("monalisa")
                .replacesBase(true)
                .visibility(GitHubPrivateRegistryVisibility.ALL)
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .tenantId("tenant_id")
                .clientId("client_id")
                .awsRegion("aws_region")
                .accountId("account_id")
                .roleName("role_name")
                .domain("domain")
                .domainOwner("domain_owner")
                .jfrogOidcProviderName("jfrog_oidc_provider_name")
                .audience("audience")
                .identityMappingName("identity_mapping_name")
                .namespace("namespace")
                .serviceSlug("service_slug")
                .apiHost("api_host")
                .workloadIdentityProvider("workload_identity_provider")
                .serviceAccount("service_account")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubOrgPrivateRegistryConfigurationsPage orgPrivateRegistryConfigurationsPage() {
        return GitHubOrgPrivateRegistryConfigurationsPageBuilder.builder()
                .totalCount(1)
                .configurations(List.of(orgPrivateRegistryConfiguration()))
                .build();
    }

    public static GitHubPrivateRegistriesPublicKey privateRegistriesPublicKey() {
        return GitHubPrivateRegistriesPublicKeyBuilder.builder()
                .keyId("012345678912345678")
                .key("2Sg8iYjAxxmI2LvUXpJjkYrMxURPc8r+dB7TJyvv1234")
                .build();
    }

    public static GitHubUpdateOrgPrivateRegistryPayload updateOrgPrivateRegistryPayload() {
        return GitHubUpdateOrgPrivateRegistryPayloadBuilder.builder()
                .registryType(GitHubPrivateRegistryType.MAVEN_REPOSITORY)
                .url("url")
                .username(OptionalNull.of("username"))
                .replacesBase(true)
                .encryptedValue("AA==")
                .keyId("key_id")
                .visibility(GitHubPrivateRegistryVisibility.ALL)
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .authType(GitHubPrivateRegistryAuthType.TOKEN)
                .tenantId("tenant_id")
                .clientId("client_id")
                .awsRegion("aws_region")
                .accountId("account_id")
                .roleName("role_name")
                .domain("domain")
                .domainOwner("domain_owner")
                .jfrogOidcProviderName("jfrog_oidc_provider_name")
                .audience("audience")
                .identityMappingName("identity_mapping_name")
                .namespace("namespace")
                .serviceSlug("service_slug")
                .apiHost("api_host")
                .workloadIdentityProvider("workload_identity_provider")
                .serviceAccount("service_account")
                .build();
    }
}
