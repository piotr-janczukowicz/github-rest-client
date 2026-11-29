package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import java.math.BigDecimal;

@ValueUnion(
        string = GitHubIssueFieldValueValue.Text.class,
        integer = GitHubIssueFieldValueValue.IntegerValue.class,
        number = GitHubIssueFieldValueValue.DecimalValue.class,
        unknown = GitHubIssueFieldValueValueUnknown.class)
public sealed interface GitHubIssueFieldValueValue
        permits GitHubIssueFieldValueValue.Text,
                GitHubIssueFieldValueValue.DecimalValue,
                GitHubIssueFieldValueValue.IntegerValue,
                GitHubIssueFieldValueValueUnknown {

    static GitHubIssueFieldValueValue of(final String value) {
        return new Text(value);
    }

    static GitHubIssueFieldValueValue of(final BigDecimal value) {
        return new DecimalValue(value);
    }

    static GitHubIssueFieldValueValue of(final long value) {
        return new IntegerValue(value);
    }

    record Text(@JsonValue String value) implements GitHubIssueFieldValueValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record DecimalValue(@JsonValue BigDecimal value) implements GitHubIssueFieldValueValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public DecimalValue {
            requireNonNull(value, "value");
        }
    }

    record IntegerValue(@JsonValue long value) implements GitHubIssueFieldValueValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }
}
