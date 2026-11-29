package io.github.piotr_janczukowicz.github.api.billing;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.CLOUD)
@RecordBuilder
public record GitHubGetGithubBillingPremiumRequestUsageReportOrgFilter(
        @Nullable Integer year,
        @Nullable Integer month,
        @Nullable Integer day,
        @Nullable String user,
        @Nullable String model,
        @Nullable String product) {
    public static GitHubGetGithubBillingPremiumRequestUsageReportOrgFilter empty() {
        return GitHubGetGithubBillingPremiumRequestUsageReportOrgFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("year", year)
                .value("month", month)
                .value("day", day)
                .text("user", user)
                .text("model", model)
                .text("product", product)
                .build();
    }
}
