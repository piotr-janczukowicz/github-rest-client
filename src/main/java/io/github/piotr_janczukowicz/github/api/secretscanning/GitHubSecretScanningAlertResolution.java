package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubSecretScanningAlertResolution {
    FALSE_POSITIVE("false_positive"),
    WONT_FIX("wont_fix"),
    REVOKED("revoked"),
    USED_IN_TESTS("used_in_tests");

    private static final EnumUtils.ValueIndex<GitHubSecretScanningAlertResolution> VALUE_INDEX =
            EnumUtils.index(GitHubSecretScanningAlertResolution.class, GitHubSecretScanningAlertResolution::value);

    private final String value;

    GitHubSecretScanningAlertResolution(final String value) {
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
    public static GitHubSecretScanningAlertResolution of(final String value) {
        return VALUE_INDEX.require(value, "secret scanning alert resolution");
    }
}
