package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.math.BigDecimal;
import java.util.List;

@ValueUnion(
        string = GitHubIssueUpdateFieldSuggestionValue.Text.class,
        number = GitHubIssueUpdateFieldSuggestionValue.DecimalValue.class,
        array = GitHubIssueUpdateFieldSuggestionValue.Texts.class,
        unknown = GitHubIssueUpdateFieldSuggestionValueUnknown.class)
public sealed interface GitHubIssueUpdateFieldSuggestionValue
        permits GitHubIssueUpdateFieldSuggestionValue.Text,
                GitHubIssueUpdateFieldSuggestionValue.DecimalValue,
                GitHubIssueUpdateFieldSuggestionValue.Texts,
                GitHubIssueUpdateFieldSuggestionValueUnknown {

    static GitHubIssueUpdateFieldSuggestionValue of(final String value) {
        return new Text(value);
    }

    static GitHubIssueUpdateFieldSuggestionValue of(final BigDecimal value) {
        return new DecimalValue(value);
    }

    static GitHubIssueUpdateFieldSuggestionValue of(final List<String> values) {
        return new Texts(values);
    }

    record Text(@JsonValue String value) implements GitHubIssueUpdateFieldSuggestionValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record DecimalValue(@JsonValue BigDecimal value) implements GitHubIssueUpdateFieldSuggestionValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public DecimalValue {
            requireNonNull(value, "value");
        }
    }

    record Texts(@JsonValue List<String> values) implements GitHubIssueUpdateFieldSuggestionValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Texts {
            values = ListUtils.copyOf(values, "values");
        }
    }
}
