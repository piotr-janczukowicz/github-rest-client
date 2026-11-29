package io.github.piotr_janczukowicz.github.api.copilotspaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCreateForUserPayload(
        String name,
        @Nullable String description,
        @Nullable String generalInstructions,
        @Nullable GitHubCopilotSpaceUserBaseRole baseRole,
        @Nullable List<GitHubCopilotSpaceResourceAttributeInput> resourcesAttributes) {
    public GitHubCreateForUserPayload {
        requireNonNull(name, "name");
        requireMaxLength(generalInstructions, 4000, "generalInstructions");
        resourcesAttributes = ListUtils.copy(resourcesAttributes);
    }
}
