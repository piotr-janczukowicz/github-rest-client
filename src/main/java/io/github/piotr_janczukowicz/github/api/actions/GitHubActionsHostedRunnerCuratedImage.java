package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubActionsHostedRunnerCuratedImage(
        String id, String platform, int sizeGb, String displayName, GitHubHostedRunnerImageSource source) {
    public GitHubActionsHostedRunnerCuratedImage {
        requireNonNull(id, "id");
        requireNonNull(platform, "platform");
        requireNonNull(displayName, "displayName");
        requireNonNull(source, "source");
    }
}
