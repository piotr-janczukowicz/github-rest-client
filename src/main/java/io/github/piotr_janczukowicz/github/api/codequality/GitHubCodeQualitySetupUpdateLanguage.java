package io.github.piotr_janczukowicz.github.api.codequality;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubCodeQualitySetupUpdateLanguage {
    CSHARP("csharp"),
    GO("go"),
    JAVA_KOTLIN("java-kotlin"),
    JAVASCRIPT_TYPESCRIPT("javascript-typescript"),
    PYTHON("python"),
    RUBY("ruby");

    private static final EnumUtils.ValueIndex<GitHubCodeQualitySetupUpdateLanguage> VALUE_INDEX =
            EnumUtils.index(GitHubCodeQualitySetupUpdateLanguage.class, GitHubCodeQualitySetupUpdateLanguage::value);

    private final String value;

    GitHubCodeQualitySetupUpdateLanguage(final String value) {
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
    public static GitHubCodeQualitySetupUpdateLanguage of(final String value) {
        return VALUE_INDEX.require(value, "code quality setup update language");
    }
}
