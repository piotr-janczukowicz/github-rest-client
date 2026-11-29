package io.github.piotr_janczukowicz.github.api.dependabot;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public enum GitHubCreateDismissalRequestDismissedReason {
    FIX_STARTED("fix_started"),
    NO_BANDWIDTH("no_bandwidth"),
    TOLERABLE_RISK("tolerable_risk"),
    INACCURATE("inaccurate"),
    NOT_USED("not_used");

    private static final EnumUtils.ValueIndex<GitHubCreateDismissalRequestDismissedReason> VALUE_INDEX =
            EnumUtils.index(
                    GitHubCreateDismissalRequestDismissedReason.class,
                    GitHubCreateDismissalRequestDismissedReason::value);

    private final String value;

    GitHubCreateDismissalRequestDismissedReason(final String value) {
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
    public static GitHubCreateDismissalRequestDismissedReason of(final String value) {
        return VALUE_INDEX.require(value, "create dismissal request dismissed reason");
    }
}
