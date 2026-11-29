package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(string = GitHubAddAssigneesAssignee.Text.class, object = GitHubAddAssigneesAssigneeDetails.class)
public sealed interface GitHubAddAssigneesAssignee
        permits GitHubAddAssigneesAssignee.Text, GitHubAddAssigneesAssigneeDetails {

    static GitHubAddAssigneesAssignee of(final String value) {
        return new Text(value);
    }

    record Text(@JsonValue String value) implements GitHubAddAssigneesAssignee {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}
