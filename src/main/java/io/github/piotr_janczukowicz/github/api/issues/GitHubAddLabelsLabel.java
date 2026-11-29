package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(string = GitHubAddLabelsLabel.Text.class, object = GitHubAddLabelsLabelDetails.class)
public sealed interface GitHubAddLabelsLabel permits GitHubAddLabelsLabel.Text, GitHubAddLabelsLabelDetails {

    static GitHubAddLabelsLabel of(final String value) {
        return new Text(value);
    }

    record Text(@JsonValue String value) implements GitHubAddLabelsLabel {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}
