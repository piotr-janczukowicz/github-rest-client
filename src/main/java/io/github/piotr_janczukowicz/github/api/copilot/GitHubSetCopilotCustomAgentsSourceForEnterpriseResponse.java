package io.github.piotr_janczukowicz.github.api.copilot;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubSetCopilotCustomAgentsSourceForEnterpriseResponse(
        @Nullable GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseOrganization organization,
        @Nullable GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRepository repository,
        @Nullable GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRuleset ruleset) {}
