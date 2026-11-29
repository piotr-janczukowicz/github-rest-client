package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.ValueUnion;
import java.time.LocalDate;

@Flavors(GitHubFlavor.CLOUD)
@ValueUnion(
        string = GitHubUpdateBudgetOrgExpiresAt.DateValue.class,
        integer = GitHubUpdateBudgetOrgExpiresAt.IntegerValue.class)
public sealed interface GitHubUpdateBudgetOrgExpiresAt {

    static GitHubUpdateBudgetOrgExpiresAt of(final LocalDate value) {
        return new DateValue(value);
    }

    static GitHubUpdateBudgetOrgExpiresAt of(final GitHubUpdateBudgetOrgExpiresAtIntegerValue value) {
        return new IntegerValue(value);
    }

    record DateValue(@JsonValue LocalDate value) implements GitHubUpdateBudgetOrgExpiresAt {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public DateValue {
            requireNonNull(value, "value");
        }
    }

    record IntegerValue(@JsonValue GitHubUpdateBudgetOrgExpiresAtIntegerValue value)
            implements GitHubUpdateBudgetOrgExpiresAt {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            requireNonNull(value, "value");
        }
    }
}
