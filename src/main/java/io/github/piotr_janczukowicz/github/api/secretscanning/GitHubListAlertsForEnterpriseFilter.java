package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubListAlertsForEnterpriseFilter(
        @Nullable GitHubSecretScanningAlertState state,
        @Nullable String secretType,
        @Nullable String excludeSecretTypes,
        @Nullable String excludeProviders,
        @Nullable String providers,
        @Nullable String resolution,
        @Nullable String assignee,
        @Nullable GitHubSecretScanningAlertSort sort,
        @Nullable GitHubDirection direction,
        @Nullable String validity,
        @Nullable Boolean isPubliclyLeaked,
        @Nullable Boolean isMultiRepo,
        @Nullable Boolean hideSecret,
        @Nullable Boolean isBypassed,
        @Nullable String includedMetadata,
        @Nullable String ownerEmailHash) {
    public static GitHubListAlertsForEnterpriseFilter empty() {
        return GitHubListAlertsForEnterpriseFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("state", state, GitHubSecretScanningAlertState::value)
                .text("secret_type", secretType)
                .text("exclude_secret_types", excludeSecretTypes)
                .text("exclude_providers", excludeProviders)
                .text("providers", providers)
                .text("resolution", resolution)
                .text("assignee", assignee)
                .value("sort", sort, GitHubSecretScanningAlertSort::value)
                .value("direction", direction, GitHubDirection::value)
                .text("validity", validity)
                .value("is_publicly_leaked", isPubliclyLeaked)
                .value("is_multi_repo", isMultiRepo)
                .value("hide_secret", hideSecret)
                .value("is_bypassed", isBypassed)
                .text("included_metadata", includedMetadata)
                .text("owner_email_hash", ownerEmailHash)
                .build();
    }
}
