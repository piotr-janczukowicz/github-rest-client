package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubDeleteCostCenter(
        String message,
        String id,
        String name,
        @JsonProperty("costCenterState") GitHubDeleteCostCenterCostCenterState costCenterState) {
    public GitHubDeleteCostCenter {
        requireNonNull(message, "message");
        requireNonNull(id, "id");
        requireNonNull(name, "name");
        requireNonNull(costCenterState, "costCenterState");
    }
}
