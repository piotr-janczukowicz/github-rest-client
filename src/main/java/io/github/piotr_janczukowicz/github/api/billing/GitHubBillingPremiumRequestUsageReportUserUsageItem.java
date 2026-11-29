package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.CLOUD)
@RecordBuilder
public record GitHubBillingPremiumRequestUsageReportUserUsageItem(
        String product,
        String sku,
        String model,
        @JsonProperty("unitType") String unitType,
        @JsonProperty("pricePerUnit") double pricePerUnit,
        @JsonProperty("grossQuantity") double grossQuantity,
        @JsonProperty("grossAmount") double grossAmount,
        @JsonProperty("discountQuantity") double discountQuantity,
        @JsonProperty("discountAmount") double discountAmount,
        @JsonProperty("netQuantity") double netQuantity,
        @JsonProperty("netAmount") double netAmount) {
    public GitHubBillingPremiumRequestUsageReportUserUsageItem {
        requireNonNull(product, "product");
        requireNonNull(sku, "sku");
        requireNonNull(model, "model");
        requireNonNull(unitType, "unitType");
    }
}
