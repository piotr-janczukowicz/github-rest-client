package io.github.piotr_janczukowicz.github.api.billing;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.CLOUD)
public enum GitHubGetAllBudgetsOrgScope {
    ENTERPRISE("enterprise"),
    ORGANIZATION("organization"),
    REPOSITORY("repository"),
    COST_CENTER("cost_center"),
    MULTI_USER_CUSTOMER("multi_user_customer"),
    USER("user");

    private static final EnumUtils.ValueIndex<GitHubGetAllBudgetsOrgScope> VALUE_INDEX =
            EnumUtils.index(GitHubGetAllBudgetsOrgScope.class, GitHubGetAllBudgetsOrgScope::value);

    private final String value;

    GitHubGetAllBudgetsOrgScope(final String value) {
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
    public static GitHubGetAllBudgetsOrgScope of(final String value) {
        return VALUE_INDEX.require(value, "get all budgets org scope");
    }
}
