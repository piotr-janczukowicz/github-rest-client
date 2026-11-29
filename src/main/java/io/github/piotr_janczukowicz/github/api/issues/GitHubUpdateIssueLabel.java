package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(string = GitHubUpdateIssueLabel.Text.class, object = GitHubUpdateIssueLabelDetails.class)
public sealed interface GitHubUpdateIssueLabel permits GitHubUpdateIssueLabel.Text, GitHubUpdateIssueLabelDetails {

    static GitHubUpdateIssueLabel of(final String value) {
        return new Text(value);
    }

    record Text(@JsonValue String value) implements GitHubUpdateIssueLabel {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}
