package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(string = GitHubUpdateIssueType.Text.class, object = GitHubUpdateIssueTypeDetails.class)
public sealed interface GitHubUpdateIssueType permits GitHubUpdateIssueType.Text, GitHubUpdateIssueTypeDetails {

    static GitHubUpdateIssueType of(final String value) {
        return new Text(value);
    }

    record Text(@JsonValue String value) implements GitHubUpdateIssueType {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}
