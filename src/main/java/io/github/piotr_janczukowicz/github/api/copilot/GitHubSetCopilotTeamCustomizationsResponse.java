package io.github.piotr_janczukowicz.github.api.copilot;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubSetCopilotTeamCustomizationsResponse(
        @JsonProperty("pluginAssignments") @Nullable Map<String, GitHubSetCopilotTeamCustomizationsResponsePluginAssignment> pluginAssignments,

        @JsonProperty("extraKnownMarketplaces") @Nullable Map<String, Map<String, Object>> extraKnownMarketplaces,

        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public GitHubSetCopilotTeamCustomizationsResponse {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
