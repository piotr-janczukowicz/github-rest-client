package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubCodeScanningDefaultSetupUpdateQuerySuite {
    DEFAULT("default"),
    EXTENDED("extended");

    private static final EnumUtils.ValueIndex<GitHubCodeScanningDefaultSetupUpdateQuerySuite> VALUE_INDEX =
            EnumUtils.index(
                    GitHubCodeScanningDefaultSetupUpdateQuerySuite.class,
                    GitHubCodeScanningDefaultSetupUpdateQuerySuite::value);

    private final String value;

    GitHubCodeScanningDefaultSetupUpdateQuerySuite(final String value) {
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
    public static GitHubCodeScanningDefaultSetupUpdateQuerySuite of(final String value) {
        return VALUE_INDEX.require(value, "code scanning default setup update query suite");
    }
}
