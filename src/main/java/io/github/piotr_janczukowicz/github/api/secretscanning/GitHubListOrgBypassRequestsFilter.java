package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public record GitHubListOrgBypassRequestsFilter(
        @Nullable String repositoryName,
        @Nullable String reviewer,
        @Nullable String requester,
        @Nullable GitHubListOrgBypassRequestsTimePeriod timePeriod,
        @Nullable GitHubListOrgBypassRequestStatus requestStatus) {
    public static GitHubListOrgBypassRequestsFilter empty() {
        return GitHubListOrgBypassRequestsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("repository_name", repositoryName)
                .text("reviewer", reviewer)
                .text("requester", requester)
                .value("time_period", timePeriod, GitHubListOrgBypassRequestsTimePeriod::value)
                .value("request_status", requestStatus, GitHubListOrgBypassRequestStatus::value)
                .build();
    }
}
