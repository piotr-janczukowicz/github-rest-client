package io.github.piotr_janczukowicz.github.api.copilot;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatch.class),
    @JsonSubTypes.Type(GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatch.class)
})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION)
@Flavors(GitHubFlavor.GHEC)
public sealed interface GitHubCopilotEnterpriseContentExclusionRuleDetails
        extends GitHubCopilotEnterpriseContentExclusionRule
        permits GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatch,
                GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatch {}
