package io.github.piotr_janczukowicz.github.api.billing;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.CLOUD)
public enum GitHubUpdateBudgetOrgExpiresAtIntegerValue {
    ZERO(0);

    private static final EnumUtils.ValueIndex<GitHubUpdateBudgetOrgExpiresAtIntegerValue> VALUE_INDEX = EnumUtils.index(
            GitHubUpdateBudgetOrgExpiresAtIntegerValue.class, constant -> String.valueOf(constant.value));

    private final int value;

    GitHubUpdateBudgetOrgExpiresAtIntegerValue(final int value) {
        this.value = value;
    }

    @JsonValue
    public int value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitHubUpdateBudgetOrgExpiresAtIntegerValue of(final int value) {
        return VALUE_INDEX.require(String.valueOf(value), "update budget org expires at integer value");
    }
}
