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
public record GitHubGetGithubBillingPremiumRequestUsageReportGheFilter(
        @Nullable Integer year,
        @Nullable Integer month,
        @Nullable Integer day,
        @Nullable String organization,
        @Nullable String user,
        @Nullable String model,
        @Nullable String product,
        @Nullable String costCenterId) {
    public static GitHubGetGithubBillingPremiumRequestUsageReportGheFilter empty() {
        return GitHubGetGithubBillingPremiumRequestUsageReportGheFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("year", year)
                .value("month", month)
                .value("day", day)
                .text("organization", organization)
                .text("user", user)
                .text("model", model)
                .text("product", product)
                .text("cost_center_id", costCenterId)
                .build();
    }
}
