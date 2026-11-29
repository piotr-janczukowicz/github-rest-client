package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(string = GitHubSetLabelsLabel.Text.class, object = GitHubSetLabelsLabelDetails.class)
public sealed interface GitHubSetLabelsLabel permits GitHubSetLabelsLabel.Text, GitHubSetLabelsLabelDetails {

    static GitHubSetLabelsLabel of(final String value) {
        return new Text(value);
    }

    record Text(@JsonValue String value) implements GitHubSetLabelsLabel {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}
