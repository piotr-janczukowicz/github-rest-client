package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubSecretScanningAlertResolutionResponse {
    FALSE_POSITIVE("false_positive"),
    WONT_FIX("wont_fix"),
    REVOKED("revoked"),
    USED_IN_TESTS("used_in_tests"),
    PATTERN_EDITED("pattern_edited"),
    PATTERN_DELETED("pattern_deleted"),
    HIDDEN_BY_CONFIG("hidden_by_config"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubSecretScanningAlertResolutionResponse> VALUE_INDEX =
            EnumUtils.index(
                    GitHubSecretScanningAlertResolutionResponse.class,
                    GitHubSecretScanningAlertResolutionResponse::value);

    private final String value;

    GitHubSecretScanningAlertResolutionResponse(final String value) {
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
    public static GitHubSecretScanningAlertResolutionResponse of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
