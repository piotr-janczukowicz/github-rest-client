package io.github.piotr_janczukowicz.github.api.billing;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubUpdateCostCenterPayload(
        @Nullable String name, @Nullable Boolean aiCreditPoolEnabled) {
    public GitHubUpdateCostCenterPayload {
        if (name == null && aiCreditPoolEnabled == null) {
            throw new IllegalArgumentException("at least one of name or aiCreditPoolEnabled is required");
        }
    }
}
