package io.github.piotr_janczukowicz.github.api.privateregistries;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubOrgPrivateRegistryConfigurationWithSelectedRepositories(
        String name,
        GitHubPrivateRegistryType registryType,
        @Nullable GitHubPrivateRegistryAuthType authType,
        @Nullable String url,
        @Nullable String username,
        @Nullable Boolean replacesBase,
        GitHubPrivateRegistryVisibility visibility,
        @Nullable List<Long> selectedRepositoryIds,
        @Nullable String tenantId,
        @Nullable String clientId,
        @Nullable String awsRegion,
        @Nullable String accountId,
        @Nullable String roleName,
        @Nullable String domain,
        @Nullable String domainOwner,
        @Nullable String jfrogOidcProviderName,
        @Nullable String audience,
        @Nullable String identityMappingName,
        @Nullable String namespace,
        @Nullable String serviceSlug,
        @Nullable String apiHost,
        @Nullable String workloadIdentityProvider,
        @Nullable String serviceAccount,
        Instant createdAt,
        Instant updatedAt) {
    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositories {
        requireNonNull(name, "name");
        requireNonNull(registryType, "registryType");
        requireNonNull(visibility, "visibility");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
