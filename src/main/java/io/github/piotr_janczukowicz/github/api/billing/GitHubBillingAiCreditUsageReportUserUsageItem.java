package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.CLOUD)
public record GitHubBillingAiCreditUsageReportUserUsageItem(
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
        @JsonProperty("netAmount") double netAmount,
        @JsonProperty("tokenInput") @Nullable Long tokenInput,
        @JsonProperty("tokenOutput") @Nullable Long tokenOutput,
        @JsonProperty("tokenImageInput") @Nullable Long tokenImageInput,
        @JsonProperty("tokenImageOutput") @Nullable Long tokenImageOutput,
        @JsonProperty("tokenCacheRead") @Nullable Long tokenCacheRead,
        @JsonProperty("tokenCacheWrite") @Nullable Long tokenCacheWrite) {
    public GitHubBillingAiCreditUsageReportUserUsageItem {
        requireNonNull(product, "product");
        requireNonNull(sku, "sku");
        requireNonNull(model, "model");
        requireNonNull(unitType, "unitType");
        requireAtLeast(tokenInput, 0L, "tokenInput");
        requireAtLeast(tokenOutput, 0L, "tokenOutput");
        requireAtLeast(tokenImageInput, 0L, "tokenImageInput");
        requireAtLeast(tokenImageOutput, 0L, "tokenImageOutput");
        requireAtLeast(tokenCacheRead, 0L, "tokenCacheRead");
        requireAtLeast(tokenCacheWrite, 0L, "tokenCacheWrite");
    }
}
