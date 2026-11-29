package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubActionsHostedRunnerCustomImageVersion(
        String version, String state, int sizeGb, Instant createdOn, String stateDetails) {

    public GitHubActionsHostedRunnerCustomImageVersion {
        requireNonNull(version, "version");
        requireNonNull(state, "state");
        requireNonNull(createdOn, "createdOn");
        requireNonNull(stateDetails, "stateDetails");
    }
}
