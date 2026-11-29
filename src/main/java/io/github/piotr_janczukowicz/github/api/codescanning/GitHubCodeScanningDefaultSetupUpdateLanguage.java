package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubCodeScanningDefaultSetupUpdateLanguage {
    ACTIONS("actions"),
    C_CPP("c-cpp"),
    CSHARP("csharp"),
    GO("go"),
    JAVA_KOTLIN("java-kotlin"),
    JAVASCRIPT_TYPESCRIPT("javascript-typescript"),
    PYTHON("python"),
    RUBY("ruby"),
    SWIFT("swift");

    private static final EnumUtils.ValueIndex<GitHubCodeScanningDefaultSetupUpdateLanguage> VALUE_INDEX =
            EnumUtils.index(
                    GitHubCodeScanningDefaultSetupUpdateLanguage.class,
                    GitHubCodeScanningDefaultSetupUpdateLanguage::value);

    private final String value;

    GitHubCodeScanningDefaultSetupUpdateLanguage(final String value) {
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
    public static GitHubCodeScanningDefaultSetupUpdateLanguage of(final String value) {
        return VALUE_INDEX.require(value, "code scanning default setup update language");
    }
}
