package io.github.piotr_janczukowicz.github.api.campaigns;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubListOrgCampaignsFilter(
        @Nullable GitHubDirection direction,
        @Nullable GitHubCampaignState state,
        @Nullable GitHubListOrgCampaignsSort sort) {
    public static GitHubListOrgCampaignsFilter empty() {
        return GitHubListOrgCampaignsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("direction", direction, GitHubDirection::value)
                .value("state", state, GitHubCampaignState::value)
                .value("sort", sort, GitHubListOrgCampaignsSort::value)
                .build();
    }
}
