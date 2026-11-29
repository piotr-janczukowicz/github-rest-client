package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
@GhesVersions(since = "3.23")
public enum GitHubSecretScanningCustomPatternValidationErrorCode {
    INVALID("invalid"),
    UNPROCESSABLE("unprocessable"),
    START_DELIMITER("start_delimiter"),
    END_DELIMITER("end_delimiter"),
    NAME("name"),
    MUST_MATCH("must_match"),
    MUST_NOT_MATCH("must_not_match"),
    CUSTOM_PATTERN_VERSION_MISMATCH("custom_pattern_version_mismatch"),
    INVALID_STATE("invalid_state"),
    DRY_RUN_IN_PROGRESS("dry_run_in_progress"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubSecretScanningCustomPatternValidationErrorCode> VALUE_INDEX =
            EnumUtils.index(
                    GitHubSecretScanningCustomPatternValidationErrorCode.class,
                    GitHubSecretScanningCustomPatternValidationErrorCode::value);

    private final String value;

    GitHubSecretScanningCustomPatternValidationErrorCode(final String value) {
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
    public static GitHubSecretScanningCustomPatternValidationErrorCode of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
