package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubSecretScanningCustomPatternBulkDryRunStatusStatus {
    PENDING("pending"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    FAILED("failed"),
    CANCELLED("cancelled"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubSecretScanningCustomPatternBulkDryRunStatusStatus> VALUE_INDEX =
            EnumUtils.index(
                    GitHubSecretScanningCustomPatternBulkDryRunStatusStatus.class,
                    GitHubSecretScanningCustomPatternBulkDryRunStatusStatus::value);

    private final String value;

    GitHubSecretScanningCustomPatternBulkDryRunStatusStatus(final String value) {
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
    public static GitHubSecretScanningCustomPatternBulkDryRunStatusStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
