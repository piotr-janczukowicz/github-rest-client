package io.github.piotr_janczukowicz.github.api.dependabot;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public enum GitHubDependabotDismissalRequestStatus {
    PENDING("pending"),
    DENIED("denied"),
    APPROVED("approved"),
    EXPIRED("expired"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubDependabotDismissalRequestStatus> VALUE_INDEX = EnumUtils.index(
            GitHubDependabotDismissalRequestStatus.class, GitHubDependabotDismissalRequestStatus::value);

    private final String value;

    GitHubDependabotDismissalRequestStatus(final String value) {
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
    public static GitHubDependabotDismissalRequestStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
