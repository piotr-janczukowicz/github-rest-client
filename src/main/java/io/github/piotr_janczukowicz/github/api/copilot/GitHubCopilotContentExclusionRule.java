package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.ValueUnion;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@ValueUnion(
        string = GitHubCopilotContentExclusionRule.Text.class,
        object = GitHubCopilotContentExclusionRuleDetails.class)
public sealed interface GitHubCopilotContentExclusionRule
        permits GitHubCopilotContentExclusionRule.Text, GitHubCopilotContentExclusionRuleDetails {

    static GitHubCopilotContentExclusionRule of(final String value) {
        return new Text(value);
    }

    record Text(@JsonValue String value) implements GitHubCopilotContentExclusionRule {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}
