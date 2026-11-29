package io.github.piotr_janczukowicz.github.api.pages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(
        string = GitHubPagesDeploymentId.Text.class,
        integer = GitHubPagesDeploymentId.IntegerValue.class,
        unknown = GitHubPagesDeploymentIdUnknown.class)
public sealed interface GitHubPagesDeploymentId
        permits GitHubPagesDeploymentId.IntegerValue, GitHubPagesDeploymentId.Text, GitHubPagesDeploymentIdUnknown {

    static GitHubPagesDeploymentId of(final long value) {
        return new IntegerValue(value);
    }

    static GitHubPagesDeploymentId of(final String value) {
        return new Text(value);
    }

    record IntegerValue(@JsonValue long value) implements GitHubPagesDeploymentId {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }

    record Text(@JsonValue String value) implements GitHubPagesDeploymentId {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}
