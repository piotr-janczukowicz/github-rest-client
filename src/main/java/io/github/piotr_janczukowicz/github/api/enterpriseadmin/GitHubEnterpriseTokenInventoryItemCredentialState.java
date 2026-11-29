package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
@Deprecated
public enum GitHubEnterpriseTokenInventoryItemCredentialState {
    ACTIVE("active"),
    EXPIRED("expired"),
    REVOKED("revoked"),
    DELETED("deleted"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubEnterpriseTokenInventoryItemCredentialState> VALUE_INDEX =
            EnumUtils.index(
                    GitHubEnterpriseTokenInventoryItemCredentialState.class,
                    GitHubEnterpriseTokenInventoryItemCredentialState::value);

    private final String value;

    GitHubEnterpriseTokenInventoryItemCredentialState(final String value) {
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
    public static GitHubEnterpriseTokenInventoryItemCredentialState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
