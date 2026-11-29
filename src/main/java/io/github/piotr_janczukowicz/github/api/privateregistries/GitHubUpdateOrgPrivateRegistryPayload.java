package io.github.piotr_janczukowicz.github.api.privateregistries;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.GitHubSchemaPatterns;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateOrgPrivateRegistryPayload(
        @Nullable GitHubPrivateRegistryType registryType,
        @Nullable String url,
        @Nullable OptionalNull<String> username,
        @Nullable Boolean replacesBase,
        @Nullable String encryptedValue,
        @Nullable String keyId,
        @Nullable GitHubPrivateRegistryVisibility visibility,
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
    public GitHubUpdateOrgPrivateRegistryPayload {
        requireMatches(encryptedValue, GitHubSchemaPatterns.ENCRYPTED_VALUE, "encryptedValue");
        selectedRepositoryIds = ListUtils.copy(selectedRepositoryIds);
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code encryptedValue} redacted
     */
    @Override
    public String toString() {
        return "GitHubUpdateOrgPrivateRegistryPayload[registryType=" + registryType + ", url=" + url + ", username="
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
