package io.github.piotr_janczukowicz.github.api.billing;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
public enum GitHubGetBudgetUserStatesSortOrder {
    DESCENDING("0"),
    ASCENDING("1");

    private static final EnumUtils.ValueIndex<GitHubGetBudgetUserStatesSortOrder> VALUE_INDEX =
            EnumUtils.index(GitHubGetBudgetUserStatesSortOrder.class, GitHubGetBudgetUserStatesSortOrder::value);

    private final String value;

    GitHubGetBudgetUserStatesSortOrder(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitHubGetBudgetUserStatesSortOrder of(final String value) {
        return VALUE_INDEX.require(value, "get budget user states sort order");
    }
}
