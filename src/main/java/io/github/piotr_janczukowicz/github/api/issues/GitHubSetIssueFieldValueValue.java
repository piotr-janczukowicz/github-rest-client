package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.ValueUnion;
import java.math.BigDecimal;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@ValueUnion(
        string = GitHubSetIssueFieldValueValue.Text.class,
        number = GitHubSetIssueFieldValueValue.DecimalValue.class)
public sealed interface GitHubSetIssueFieldValueValue {

    static GitHubSetIssueFieldValueValue of(final String value) {
        return new Text(value);
    }

    static GitHubSetIssueFieldValueValue of(final BigDecimal value) {
        return new DecimalValue(value);
    }

    record Text(@JsonValue String value) implements GitHubSetIssueFieldValueValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record DecimalValue(@JsonValue BigDecimal value) implements GitHubSetIssueFieldValueValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public DecimalValue {
            requireNonNull(value, "value");
        }
    }
}
