package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubBillingUsageSummaryReportGhe(
        @JsonProperty("timePeriod") GitHubBillingUsageSummaryReportGheTimePeriod timePeriod,
        String enterprise,
        @Nullable String organization,
        @Nullable String repository,
        @Nullable String product,
        @Nullable String sku,
        @JsonProperty("costCenter") @Nullable GitHubBillingUsageSummaryReportGheCostCenter costCenter,
        @JsonProperty("usageItems") List<GitHubBillingUsageSummaryReportGheUsageItem> usageItems) {
    public GitHubBillingUsageSummaryReportGhe {
        requireNonNull(timePeriod, "timePeriod");
        requireNonNull(enterprise, "enterprise");
        requireNonNull(usageItems, "usageItems");
    }
}
