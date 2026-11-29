package io.github.piotr_janczukowicz.github.api.copilot;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubCopilotContentExclusionRuleIfAnyMatch.class),
    @JsonSubTypes.Type(GitHubCopilotContentExclusionRuleIfNoneMatch.class)
})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public sealed interface GitHubCopilotContentExclusionRuleDetails extends GitHubCopilotContentExclusionRule
        permits GitHubCopilotContentExclusionRuleIfAnyMatch, GitHubCopilotContentExclusionRuleIfNoneMatch {}
