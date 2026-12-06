package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
public record GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdown(
        String state, String kind, String type, long count) {
    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdown {
        requireNonNull(state, "state");
        requireNonNull(kind, "kind");
        requireNonNull(type, "type");
    }
}
