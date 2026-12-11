package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.util.EnumUtils;

@GhesVersions(since = "3.23")
public enum GitHubListSecretScanningCustomPatternsDryRunStatus {
    PENDING("pending"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    FAILED("failed"),
    CANCELLED("cancelled");

    private static final EnumUtils.ValueIndex<GitHubListSecretScanningCustomPatternsDryRunStatus> VALUE_INDEX =
            EnumUtils.index(
                    GitHubListSecretScanningCustomPatternsDryRunStatus.class,
                    GitHubListSecretScanningCustomPatternsDryRunStatus::value);

    private final String value;

    GitHubListSecretScanningCustomPatternsDryRunStatus(final String value) {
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
    public static GitHubListSecretScanningCustomPatternsDryRunStatus of(final String value) {
        return VALUE_INDEX.require(value, "list secret scanning custom patterns dry run status");
    }
}
