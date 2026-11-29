package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.math.BigDecimal;
import java.util.List;

@ValueUnion(
        string = GitHubIssueFieldValue.Text.class,
        number = GitHubIssueFieldValue.DecimalValue.class,
        array = GitHubIssueFieldValue.Texts.class)
public sealed interface GitHubIssueFieldValue {

    static GitHubIssueFieldValue of(final String value) {
        return new Text(value);
    }

    static GitHubIssueFieldValue of(final BigDecimal value) {
        return new DecimalValue(value);
    }

    static GitHubIssueFieldValue of(final List<String> values) {
        return new Texts(values);
    }

    record Text(@JsonValue String value) implements GitHubIssueFieldValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record DecimalValue(@JsonValue BigDecimal value) implements GitHubIssueFieldValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public DecimalValue {
            requireNonNull(value, "value");
        }
    }

    record Texts(@JsonValue List<String> values) implements GitHubIssueFieldValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Texts {
            values = ListUtils.copyOf(values, "values");
        }
    }
}
