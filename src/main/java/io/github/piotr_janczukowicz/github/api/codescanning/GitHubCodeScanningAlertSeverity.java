package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubCodeScanningAlertSeverity {
    CRITICAL("critical"),
    HIGH("high"),
    MEDIUM("medium"),
    LOW("low"),
    WARNING("warning"),
    NOTE("note"),
    ERROR("error");

    private static final EnumUtils.ValueIndex<GitHubCodeScanningAlertSeverity> VALUE_INDEX =
            EnumUtils.index(GitHubCodeScanningAlertSeverity.class, GitHubCodeScanningAlertSeverity::value);

    private final String value;

    GitHubCodeScanningAlertSeverity(final String value) {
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
    public static GitHubCodeScanningAlertSeverity of(final String value) {
        return VALUE_INDEX.require(value, "code scanning alert severity");
    }
}
