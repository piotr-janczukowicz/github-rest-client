package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public enum GitHubListOrgDismissalRequestStatus {
    COMPLETED("completed"),
    CANCELLED("cancelled"),
    APPROVED("approved"),
    EXPIRED("expired"),
    DENIED("denied"),
    OPEN("open"),
    ALL("all");

    private static final EnumUtils.ValueIndex<GitHubListOrgDismissalRequestStatus> VALUE_INDEX =
            EnumUtils.index(GitHubListOrgDismissalRequestStatus.class, GitHubListOrgDismissalRequestStatus::value);

    private final String value;

    GitHubListOrgDismissalRequestStatus(final String value) {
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
    public static GitHubListOrgDismissalRequestStatus of(final String value) {
        return VALUE_INDEX.require(value, "list org dismissal request status");
    }
}
