package io.github.piotr_janczukowicz.github.api.privateregistries;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.GitHubSchemaPatterns;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateOrgPrivateRegistryPayload(
        GitHubPrivateRegistryType registryType,
        String url,
        @Nullable OptionalNull<String> username,
        @Nullable Boolean replacesBase,
        @Nullable String encryptedValue,
        @Nullable String keyId,
        GitHubPrivateRegistryVisibility visibility,
        @Nullable List<Long> selectedRepositoryIds,
        @Nullable GitHubPrivateRegistryAuthType authType,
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
        @Nullable String serviceAccount) {
    public GitHubCreateOrgPrivateRegistryPayload {
        requireNonNull(registryType, "registryType");
        requireNonNull(url, "url");
        requireMatches(encryptedValue, GitHubSchemaPatterns.ENCRYPTED_VALUE, "encryptedValue");
        requireNonNull(visibility, "visibility");
        selectedRepositoryIds = ListUtils.copy(selectedRepositoryIds);
        if (authType == GitHubPrivateRegistryAuthType.OIDC_AWS
                && (awsRegion == null
                        || accountId == null
                        || roleName == null
                        || domain == null
                        || domainOwner == null)) {
            throw new IllegalArgumentException(
                    "awsRegion, accountId, roleName, domain and domainOwner are required when authType is oidc_aws");
        }
        if (authType == GitHubPrivateRegistryAuthType.OIDC_AZURE && (tenantId == null || clientId == null)) {
            throw new IllegalArgumentException("tenantId and clientId are required when authType is oidc_azure");
        }
        if (authType == GitHubPrivateRegistryAuthType.OIDC_CLOUDSMITH && (namespace == null || serviceSlug == null)) {
            throw new IllegalArgumentException(
                    "namespace and serviceSlug are required when authType is oidc_cloudsmith");
        }
        if (authType == GitHubPrivateRegistryAuthType.OIDC_GCP && workloadIdentityProvider == null) {
            throw new IllegalArgumentException("workloadIdentityProvider is required when authType is oidc_gcp");
        }
        if (authType == GitHubPrivateRegistryAuthType.OIDC_JFROG && jfrogOidcProviderName == null) {
            throw new IllegalArgumentException("jfrogOidcProviderName is required when authType is oidc_jfrog");
        }
        if ((authType == GitHubPrivateRegistryAuthType.TOKEN
                        || authType == GitHubPrivateRegistryAuthType.USERNAME_PASSWORD)
                && (encryptedValue == null || keyId == null)) {
            throw new IllegalArgumentException(
                    "encryptedValue and keyId are required when authType is token or username_password");
        }
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code encryptedValue} redacted
     */
    @Override
    public String toString() {
        return "GitHubCreateOrgPrivateRegistryPayload[registryType=" + registryType + ", url=" + url + ", username="
                + username + ", replacesBase=" + replacesBase + ", encryptedValue=<redacted>, keyId=" + keyId
                + ", visibility=" + visibility + ", selectedRepositoryIds=" + selectedRepositoryIds + ", authType="
                + authType + ", tenantId=" + tenantId + ", clientId=" + clientId + ", awsRegion=" + awsRegion
                + ", accountId=" + accountId + ", roleName=" + roleName + ", domain=" + domain + ", domainOwner="
                + domainOwner + ", jfrogOidcProviderName=" + jfrogOidcProviderName + ", audience=" + audience
                + ", identityMappingName=" + identityMappingName + ", namespace=" + namespace + ", serviceSlug="
                + serviceSlug + ", apiHost=" + apiHost + ", workloadIdentityProvider=" + workloadIdentityProvider
                + ", serviceAccount=" + serviceAccount + "]";
    }
}
