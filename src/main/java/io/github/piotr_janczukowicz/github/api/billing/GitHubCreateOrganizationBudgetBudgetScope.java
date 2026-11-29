package io.github.piotr_janczukowicz.github.api.billing;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.CLOUD)
public enum GitHubCreateOrganizationBudgetBudgetScope {
    ORGANIZATION("organization"),
    REPOSITORY("repository"),
    MULTI_USER_CUSTOMER("multi_user_customer"),
    USER("user");

    private static final EnumUtils.ValueIndex<GitHubCreateOrganizationBudgetBudgetScope> VALUE_INDEX = EnumUtils.index(
            GitHubCreateOrganizationBudgetBudgetScope.class, GitHubCreateOrganizationBudgetBudgetScope::value);

    private final String value;

    GitHubCreateOrganizationBudgetBudgetScope(final String value) {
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
    public static GitHubCreateOrganizationBudgetBudgetScope of(final String value) {
        return VALUE_INDEX.require(value, "create organization budget budget scope");
    }
}
