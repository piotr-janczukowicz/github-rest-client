package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubCodeScanningDefaultSetupLanguage {
    ACTIONS("actions"),
    C_CPP("c-cpp"),
    CSHARP("csharp"),
    GO("go"),
    JAVA_KOTLIN("java-kotlin"),
    JAVASCRIPT_TYPESCRIPT("javascript-typescript"),
    PYTHON("python"),
    RUBY("ruby"),
    SWIFT("swift"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCodeScanningDefaultSetupLanguage> VALUE_INDEX = EnumUtils.index(
            GitHubCodeScanningDefaultSetupLanguage.class, GitHubCodeScanningDefaultSetupLanguage::value);

    private final String value;

    GitHubCodeScanningDefaultSetupLanguage(final String value) {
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
    public static GitHubCodeScanningDefaultSetupLanguage of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
