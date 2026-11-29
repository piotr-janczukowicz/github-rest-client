package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public enum GitHubAlertDismissalRequestStatus {
    OPEN("open"),
    APPROVED("approved"),
    EXPIRED("expired"),
    DENIED("denied"),
    ALL("all");

    private static final EnumUtils.ValueIndex<GitHubAlertDismissalRequestStatus> VALUE_INDEX =
            EnumUtils.index(GitHubAlertDismissalRequestStatus.class, GitHubAlertDismissalRequestStatus::value);

    private final String value;

    GitHubAlertDismissalRequestStatus(final String value) {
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
    public static GitHubAlertDismissalRequestStatus of(final String value) {
        return VALUE_INDEX.require(value, "alert dismissal request status");
    }
}
