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
public record GitHubBillingPremiumRequestUsageReportGhe(
        @JsonProperty("timePeriod") GitHubBillingPremiumRequestUsageReportGheTimePeriod timePeriod,
        String enterprise,
        @Nullable String user,
        @Nullable String organization,
        @Nullable String product,
        @Nullable String model,
        @JsonProperty("costCenter") @Nullable GitHubBillingPremiumRequestUsageReportGheCostCenter costCenter,
        @JsonProperty("usageItems") List<GitHubBillingPremiumRequestUsageReportGheUsageItem> usageItems) {
    public GitHubBillingPremiumRequestUsageReportGhe {
        requireNonNull(timePeriod, "timePeriod");
        requireNonNull(enterprise, "enterprise");
        requireNonNull(usageItems, "usageItems");
    }
}
