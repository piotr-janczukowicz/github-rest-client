package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.math.BigDecimal;
import java.util.List;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@ValueUnion(
        string = GitHubIssueSuggestionTargetValue.Text.class,
        number = GitHubIssueSuggestionTargetValue.DecimalValue.class,
        flag = GitHubIssueSuggestionTargetValue.Flag.class,
        array = GitHubIssueSuggestionTargetValue.Texts.class,
        unknown = GitHubIssueSuggestionTargetValueUnknown.class)
public sealed interface GitHubIssueSuggestionTargetValue
        permits GitHubIssueSuggestionTargetValue.Text,
                GitHubIssueSuggestionTargetValue.DecimalValue,
                GitHubIssueSuggestionTargetValue.Flag,
                GitHubIssueSuggestionTargetValue.Texts,
                GitHubIssueSuggestionTargetValueUnknown {

    static GitHubIssueSuggestionTargetValue of(final String value) {
        return new Text(value);
    }

    static GitHubIssueSuggestionTargetValue of(final BigDecimal value) {
        return new DecimalValue(value);
    }

    static GitHubIssueSuggestionTargetValue of(final boolean value) {
        return new Flag(value);
    }

    static GitHubIssueSuggestionTargetValue of(final List<String> values) {
        return new Texts(values);
    }

    record Text(@JsonValue String value) implements GitHubIssueSuggestionTargetValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record DecimalValue(@JsonValue BigDecimal value) implements GitHubIssueSuggestionTargetValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public DecimalValue {
            requireNonNull(value, "value");
        }
    }

    record Flag(@JsonValue boolean value) implements GitHubIssueSuggestionTargetValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Flag {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }

    record Texts(@JsonValue List<String> values) implements GitHubIssueSuggestionTargetValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Texts {
            values = ListUtils.copyOf(values, "values");
        }
    }
}
