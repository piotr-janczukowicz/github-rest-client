package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubBillingUsageReportUsageItem(
        LocalDate date,

        String product,
        String sku,
        int quantity,
        @JsonProperty("unitType") String unitType,
        @JsonProperty("pricePerUnit") double pricePerUnit,
        @JsonProperty("grossAmount") double grossAmount,
        @JsonProperty("discountAmount") double discountAmount,
        @JsonProperty("netAmount") double netAmount,
        @JsonProperty("organizationName") String organizationName,
        @JsonProperty("repositoryName") @Nullable String repositoryName) {
    public GitHubBillingUsageReportUsageItem {
        requireNonNull(date, "date");
        requireNonNull(product, "product");
        requireNonNull(sku, "sku");
        requireNonNull(unitType, "unitType");
        requireNonNull(organizationName, "organizationName");
    }
}
