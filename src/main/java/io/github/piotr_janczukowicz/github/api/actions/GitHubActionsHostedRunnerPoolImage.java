package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubActionsHostedRunnerPoolImage(
        String id,
        int sizeGb,
        String displayName,
        GitHubHostedRunnerImageSource source,
        @Nullable String version) {
    public GitHubActionsHostedRunnerPoolImage {
        requireNonNull(id, "id");
        requireNonNull(displayName, "displayName");
        requireNonNull(source, "source");
    }
}
