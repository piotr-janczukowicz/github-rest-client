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
@Flavors(GitHubFlavor.CLOUD)
@RecordBuilder
public record GitHubBillingPremiumRequestUsageReportOrg(
        @JsonProperty("timePeriod") GitHubBillingPremiumRequestUsageReportOrgTimePeriod timePeriod,
        String organization,
        @Nullable String user,
        @Nullable String product,
        @Nullable String model,
        @JsonProperty("usageItems") List<GitHubBillingPremiumRequestUsageReportOrgUsageItem> usageItems) {
    public GitHubBillingPremiumRequestUsageReportOrg {
        requireNonNull(timePeriod, "timePeriod");
        requireNonNull(organization, "organization");
        requireNonNull(usageItems, "usageItems");
    }
}
