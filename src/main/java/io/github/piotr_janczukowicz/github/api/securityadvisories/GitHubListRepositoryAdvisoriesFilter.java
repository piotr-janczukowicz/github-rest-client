package io.github.piotr_janczukowicz.github.api.securityadvisories;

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
public record GitHubListRepositoryAdvisoriesFilter(
        @Nullable GitHubDirection direction,
        @Nullable GitHubRepositoryAdvisoriesSort sort,
        @Nullable GitHubRepositoryAdvisoriesFilterState state) {
    public static GitHubListRepositoryAdvisoriesFilter empty() {
        return GitHubListRepositoryAdvisoriesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("direction", direction, GitHubDirection::value)
                .value("sort", sort, GitHubRepositoryAdvisoriesSort::value)
                .value("state", state, GitHubRepositoryAdvisoriesFilterState::value)
                .build();
    }
}
