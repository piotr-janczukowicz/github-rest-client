package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCopilotOrganizationDetails(
        GitHubCopilotOrganizationSeatBreakdown seatBreakdown,
        GitHubCopilotOrganizationPublicCodeSuggestions publicCodeSuggestions,
        @Nullable GitHubCopilotOrganizationFeatureSetting ideChat,
        @Nullable GitHubCopilotOrganizationFeatureSetting platformChat,
        @Nullable GitHubCopilotOrganizationFeatureSetting cli,
        GitHubCopilotOrganizationSeatManagementSetting seatManagementSetting,
        @Nullable GitHubCopilotOrganizationPlanType planType,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public GitHubCopilotOrganizationDetails {
        requireNonNull(seatBreakdown, "seatBreakdown");
        requireNonNull(publicCodeSuggestions, "publicCodeSuggestions");
        requireNonNull(seatManagementSetting, "seatManagementSetting");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
