package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.util.EnumUtils;

@GhesVersions(since = "3.23")
public enum GitHubSecretScanningCustomPatternWithDryRunDryRunStatus {
    PENDING("pending"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    FAILED("failed"),
    CANCELLED("cancelled"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubSecretScanningCustomPatternWithDryRunDryRunStatus> VALUE_INDEX =
            EnumUtils.index(
                    GitHubSecretScanningCustomPatternWithDryRunDryRunStatus.class,
                    GitHubSecretScanningCustomPatternWithDryRunDryRunStatus::value);

    private final String value;

    GitHubSecretScanningCustomPatternWithDryRunDryRunStatus(final String value) {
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
    public static GitHubSecretScanningCustomPatternWithDryRunDryRunStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
