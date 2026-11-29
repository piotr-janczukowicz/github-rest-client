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
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubListPublicMonitoringAlertsForEnterpriseFilter(
        @Nullable GitHubDirection direction,
        @Nullable String repository,
        @Nullable String secretAuthor,
        @Nullable String secretType,
        @Nullable GitHubListPublicMonitoringAlertsForEnterpriseAttribution attribution,
        @Nullable String validity) {
    public static GitHubListPublicMonitoringAlertsForEnterpriseFilter empty() {
        return GitHubListPublicMonitoringAlertsForEnterpriseFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("direction", direction, GitHubDirection::value)
                .text("repository", repository)
                .text("secret_author", secretAuthor)
                .text("secret_type", secretType)
                .value("attribution", attribution, GitHubListPublicMonitoringAlertsForEnterpriseAttribution::value)
                .text("validity", validity)
                .build();
    }
}
