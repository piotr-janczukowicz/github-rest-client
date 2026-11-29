package io.github.piotr_janczukowicz.github.api.billing;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubGetBudgetUserStatesFilter(
        @Nullable GitHubGetBudgetUserStatesSortOrder sortOrder,
        @Nullable String user,
        @Nullable Integer thresholdLowerBound,
        @Nullable Integer thresholdUpperBound) {
    public static GitHubGetBudgetUserStatesFilter empty() {
        return GitHubGetBudgetUserStatesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("sort_order", sortOrder, GitHubGetBudgetUserStatesSortOrder::value)
                .text("user", user)
                .value("threshold_lower_bound", thresholdLowerBound)
                .value("threshold_upper_bound", thresholdUpperBound)
                .build();
    }
}
