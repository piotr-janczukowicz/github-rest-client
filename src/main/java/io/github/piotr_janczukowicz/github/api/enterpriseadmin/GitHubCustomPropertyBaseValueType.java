package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public enum GitHubCustomPropertyBaseValueType {
    STRING("string"),
    SINGLE_SELECT("single_select"),
    MULTI_SELECT("multi_select"),
    TRUE_FALSE("true_false"),
    URL("url"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCustomPropertyBaseValueType> VALUE_INDEX =
            EnumUtils.index(GitHubCustomPropertyBaseValueType.class, GitHubCustomPropertyBaseValueType::value);

    private final String value;

    GitHubCustomPropertyBaseValueType(final String value) {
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
    public static GitHubCustomPropertyBaseValueType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
