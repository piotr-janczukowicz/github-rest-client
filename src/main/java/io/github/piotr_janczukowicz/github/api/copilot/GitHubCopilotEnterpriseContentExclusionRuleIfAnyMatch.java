package io.github.piotr_janczukowicz.github.api.copilot;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatch(
        @JsonProperty("ifAnyMatch") List<String> ifAnyMatch)
        implements GitHubCopilotEnterpriseContentExclusionRuleDetails {
    public GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatch {
        ifAnyMatch = ListUtils.copyOf(ifAnyMatch, "ifAnyMatch");
    }
}
