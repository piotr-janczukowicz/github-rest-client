package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
public enum GitHubCreateEnterpriseTokenInventoryExportAuthorizationState {
    CURRENTLY_AUTHORIZED("currently_authorized"),
    MEMBER_OWNED_ONLY("member_owned_only");

    private static final EnumUtils.ValueIndex<GitHubCreateEnterpriseTokenInventoryExportAuthorizationState>
            VALUE_INDEX = EnumUtils.index(
                    GitHubCreateEnterpriseTokenInventoryExportAuthorizationState.class,
                    GitHubCreateEnterpriseTokenInventoryExportAuthorizationState::value);

    private final String value;

    GitHubCreateEnterpriseTokenInventoryExportAuthorizationState(final String value) {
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
    public static GitHubCreateEnterpriseTokenInventoryExportAuthorizationState of(final String value) {
        return VALUE_INDEX.require(value, "create enterprise token inventory export authorization state");
    }
}
