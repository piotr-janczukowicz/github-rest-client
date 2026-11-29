package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(
        string = GitHubIssueMilestoneReference.Text.class,
        integer = GitHubIssueMilestoneReference.IntegerValue.class)
public sealed interface GitHubIssueMilestoneReference {

    static GitHubIssueMilestoneReference of(final String value) {
        return new Text(value);
    }

    static GitHubIssueMilestoneReference of(final long value) {
        return new IntegerValue(value);
    }

    record Text(@JsonValue String value) implements GitHubIssueMilestoneReference {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record IntegerValue(@JsonValue long value) implements GitHubIssueMilestoneReference {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }
}
