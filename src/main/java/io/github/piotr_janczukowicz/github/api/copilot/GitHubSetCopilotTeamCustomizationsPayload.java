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
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubSetCopilotTeamCustomizationsPayload(
        @JsonProperty("pluginAssignments") @Nullable Map<String, GitHubSetCopilotTeamCustomizationsPluginAssignment> pluginAssignments,

        @JsonProperty("extraKnownMarketplaces") @Nullable Map<String, Map<String, Object>> extraKnownMarketplaces,

        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS = Set.of("pluginAssignments", "extraKnownMarketplaces");

    public GitHubSetCopilotTeamCustomizationsPayload {
        pluginAssignments = MapUtils.copy(pluginAssignments);
        extraKnownMarketplaces = MapUtils.copy(extraKnownMarketplaces);
        additionalProperties = MapUtils.copyWithNullValues(MapUtils.orEmpty(additionalProperties));
        for (final String key : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key);
            }
        }
    }
}
