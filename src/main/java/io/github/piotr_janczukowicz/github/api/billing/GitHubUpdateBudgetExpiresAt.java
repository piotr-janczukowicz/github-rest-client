package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.ValueUnion;
import java.time.LocalDate;

@Flavors(GitHubFlavor.GHEC)
@ValueUnion(
        string = GitHubUpdateBudgetExpiresAt.DateValue.class,
        integer = GitHubUpdateBudgetExpiresAt.IntegerValue.class)
public sealed interface GitHubUpdateBudgetExpiresAt {

    static GitHubUpdateBudgetExpiresAt of(final LocalDate value) {
        return new DateValue(value);
    }

    static GitHubUpdateBudgetExpiresAt of(final GitHubUpdateBudgetExpiresAtIntegerValue value) {
        return new IntegerValue(value);
    }

    record DateValue(@JsonValue LocalDate value) implements GitHubUpdateBudgetExpiresAt {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public DateValue {
            requireNonNull(value, "value");
        }
    }

    record IntegerValue(@JsonValue GitHubUpdateBudgetExpiresAtIntegerValue value)
            implements GitHubUpdateBudgetExpiresAt {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            requireNonNull(value, "value");
        }
    }
}
