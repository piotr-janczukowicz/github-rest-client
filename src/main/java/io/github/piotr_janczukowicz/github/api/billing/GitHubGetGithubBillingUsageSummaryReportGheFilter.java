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
public record GitHubGetGithubBillingUsageSummaryReportGheFilter(
        @Nullable Integer year,
        @Nullable Integer month,
        @Nullable Integer day,
        @Nullable String organization,
        @Nullable String repository,
        @Nullable String product,
        @Nullable String sku,
        @Nullable String costCenterId) {
    public static GitHubGetGithubBillingUsageSummaryReportGheFilter empty() {
        return GitHubGetGithubBillingUsageSummaryReportGheFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("year", year)
                .value("month", month)
                .value("day", day)
                .text("organization", organization)
                .text("repository", repository)
                .text("product", product)
                .text("sku", sku)
                .text("cost_center_id", costCenterId)
                .build();
    }
}
