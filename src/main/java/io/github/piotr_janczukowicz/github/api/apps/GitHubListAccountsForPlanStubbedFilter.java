package io.github.piotr_janczukowicz.github.api.apps;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubListAccountsForPlanStubbedFilter(
        @Nullable GitHubSort sort, @Nullable GitHubListAccountsForPlanDirection direction) {
    public static GitHubListAccountsForPlanStubbedFilter empty() {
        return GitHubListAccountsForPlanStubbedFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("sort", sort, GitHubSort::value)
                .value("direction", direction, GitHubListAccountsForPlanDirection::value)
                .build();
    }
}
