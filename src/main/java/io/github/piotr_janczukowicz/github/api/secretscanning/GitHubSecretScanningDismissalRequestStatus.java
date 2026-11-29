package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public enum GitHubSecretScanningDismissalRequestStatus {
    PENDING("pending"),
    DENIED("denied"),
    APPROVED("approved"),
    CANCELLED("cancelled"),
    EXPIRED("expired"),
    DELETED("deleted"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubSecretScanningDismissalRequestStatus> VALUE_INDEX = EnumUtils.index(
            GitHubSecretScanningDismissalRequestStatus.class, GitHubSecretScanningDismissalRequestStatus::value);

    private final String value;

    GitHubSecretScanningDismissalRequestStatus(final String value) {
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
    public static GitHubSecretScanningDismissalRequestStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
