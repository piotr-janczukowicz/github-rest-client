package io.github.piotr_janczukowicz.github.api.billing;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubGetBudgetBudgetScope {
    ENTERPRISE("enterprise"),
    ORGANIZATION("organization"),
    REPOSITORY("repository"),
    COST_CENTER("cost_center"),
    MULTI_USER_CUSTOMER("multi_user_customer"),
    MULTI_USER_COST_CENTER("multi_user_cost_center"),
    USER("user"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubGetBudgetBudgetScope> VALUE_INDEX =
            EnumUtils.index(GitHubGetBudgetBudgetScope.class, GitHubGetBudgetBudgetScope::value);

    private final String value;

    GitHubGetBudgetBudgetScope(final String value) {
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
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitHubGetBudgetBudgetScope of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
