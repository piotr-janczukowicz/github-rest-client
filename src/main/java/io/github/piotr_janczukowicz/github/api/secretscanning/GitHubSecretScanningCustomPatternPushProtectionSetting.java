package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubSecretScanningCustomPatternPushProtectionSetting {
    NOT_SET("not-set"),
    DISABLED("disabled"),
    ENABLED("enabled"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubSecretScanningCustomPatternPushProtectionSetting> VALUE_INDEX =
            EnumUtils.index(
                    GitHubSecretScanningCustomPatternPushProtectionSetting.class,
                    GitHubSecretScanningCustomPatternPushProtectionSetting::value);

    private final String value;

    GitHubSecretScanningCustomPatternPushProtectionSetting(final String value) {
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
    public static GitHubSecretScanningCustomPatternPushProtectionSetting of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
