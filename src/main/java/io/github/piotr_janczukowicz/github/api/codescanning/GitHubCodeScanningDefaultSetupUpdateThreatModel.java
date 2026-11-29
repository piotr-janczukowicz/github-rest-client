package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubCodeScanningDefaultSetupUpdateThreatModel {
    REMOTE("remote"),
    REMOTE_AND_LOCAL("remote_and_local");

    private static final EnumUtils.ValueIndex<GitHubCodeScanningDefaultSetupUpdateThreatModel> VALUE_INDEX =
            EnumUtils.index(
                    GitHubCodeScanningDefaultSetupUpdateThreatModel.class,
                    GitHubCodeScanningDefaultSetupUpdateThreatModel::value);

    private final String value;

    GitHubCodeScanningDefaultSetupUpdateThreatModel(final String value) {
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
    public static GitHubCodeScanningDefaultSetupUpdateThreatModel of(final String value) {
        return VALUE_INDEX.require(value, "code scanning default setup update threat model");
    }
}
