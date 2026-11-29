package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.ValueUnion;

@Flavors(GitHubFlavor.GHEC)
@ValueUnion(
        string = GitHubCopilotEnterpriseContentExclusionRule.Text.class,
        object = GitHubCopilotEnterpriseContentExclusionRuleDetails.class)
public sealed interface GitHubCopilotEnterpriseContentExclusionRule
        permits GitHubCopilotEnterpriseContentExclusionRule.Text, GitHubCopilotEnterpriseContentExclusionRuleDetails {

    static GitHubCopilotEnterpriseContentExclusionRule of(final String value) {
        return new Text(value);
    }

    record Text(@JsonValue String value) implements GitHubCopilotEnterpriseContentExclusionRule {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}
