package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubAlertDismissalRequestStatus;
import io.github.piotr_janczukowicz.github.api.common.GitHubAlertDismissalTimePeriod;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubListOrgDismissalRequestsFilter(
        @Nullable String reviewer,
        @Nullable String requester,
        @Nullable GitHubAlertDismissalTimePeriod timePeriod,
        @Nullable GitHubAlertDismissalRequestStatus requestStatus,
        @Nullable String repositoryName) {
    public static GitHubListOrgDismissalRequestsFilter empty() {
        return GitHubListOrgDismissalRequestsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("reviewer", reviewer)
                .text("requester", requester)
                .value("time_period", timePeriod, GitHubAlertDismissalTimePeriod::value)
                .value("request_status", requestStatus, GitHubAlertDismissalRequestStatus::value)
                .text("repository_name", repositoryName)
                .build();
    }
}
