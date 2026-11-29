package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import java.math.BigDecimal;

@ValueUnion(
        string = GitHubUpdateProjectItemFieldValue.Text.class,
        number = GitHubUpdateProjectItemFieldValue.DecimalValue.class)
public sealed interface GitHubUpdateProjectItemFieldValue {

    static GitHubUpdateProjectItemFieldValue of(final String value) {
        return new Text(value);
    }

    static GitHubUpdateProjectItemFieldValue of(final BigDecimal value) {
        return new DecimalValue(value);
    }

    record Text(@JsonValue String value) implements GitHubUpdateProjectItemFieldValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record DecimalValue(@JsonValue BigDecimal value) implements GitHubUpdateProjectItemFieldValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public DecimalValue {
            requireNonNull(value, "value");
        }
    }
}
