package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(string = GitHubUpdateIssueAssignee.Text.class, object = GitHubUpdateIssueAssigneeDetails.class)
public sealed interface GitHubUpdateIssueAssignee
        permits GitHubUpdateIssueAssignee.Text, GitHubUpdateIssueAssigneeDetails {

    static GitHubUpdateIssueAssignee of(final String value) {
        return new Text(value);
    }

    record Text(@JsonValue String value) implements GitHubUpdateIssueAssignee {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}
