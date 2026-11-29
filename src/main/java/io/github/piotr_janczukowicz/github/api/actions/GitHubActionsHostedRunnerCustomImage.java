package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubActionsHostedRunnerCustomImage(
        long id,
        String platform,
        long totalVersionsSize,
        String name,
        String source,
        int versionsCount,
        String latestVersion,
        String state) {
    public GitHubActionsHostedRunnerCustomImage {
        requireNonNull(platform, "platform");
        requireNonNull(name, "name");
        requireNonNull(source, "source");
        requireNonNull(latestVersion, "latestVersion");
        requireNonNull(state, "state");
    }
}
