package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public enum GitHubUserRoleValue {
    USER("user"),
    ROLE_27D9891D("27d9891d-2c17-4f45-a262-781a0e55c80a"),
    GUEST_COLLABORATOR("guest_collaborator"),
    ROLE_1EBC4A02("1ebc4a02-e56c-43a6-92a5-02ee09b90824"),
    ENTERPRISE_OWNER("enterprise_owner"),
    ROLE_981DF190("981df190-8801-4618-a08a-d91f6206c954"),
    ROLE_BA4987AB("ba4987ab-a1c3-412a-b58c-360fc407cb10"),
    BILLING_MANAGER("billing_manager"),
    ROLE_0E338B8C("0e338b8c-cc7f-498a-928d-ea3470d7e7e3"),
    ROLE_E6BE2762("e6be2762-e4ad-4108-b72d-1bbe884a0f91"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubUserRoleValue> VALUE_INDEX =
            EnumUtils.index(GitHubUserRoleValue.class, GitHubUserRoleValue::value);

    private final String value;

    GitHubUserRoleValue(final String value) {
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
    public static GitHubUserRoleValue of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
