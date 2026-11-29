package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHES)
public enum GitHubManageLicenseCheckStatus {
    VALID("valid"),
    INVALID("invalid"),
    EXPIRED("expired"),
    CLUSTER_MODE_NOT_SUPPORTED("cluster mode not supported"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubManageLicenseCheckStatus> VALUE_INDEX =
            EnumUtils.index(GitHubManageLicenseCheckStatus.class, GitHubManageLicenseCheckStatus::value);

    private final String value;

    GitHubManageLicenseCheckStatus(final String value) {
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
    public static GitHubManageLicenseCheckStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
