package io.github.piotr_janczukowicz.github.api.codequality;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubCodeQualityFindingRuleCategory {
    NONE("none"),
    MAINTAINABILITY("maintainability"),
    RELIABILITY("reliability"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCodeQualityFindingRuleCategory> VALUE_INDEX =
            EnumUtils.index(GitHubCodeQualityFindingRuleCategory.class, GitHubCodeQualityFindingRuleCategory::value);

    private final String value;

    GitHubCodeQualityFindingRuleCategory(final String value) {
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
    public static GitHubCodeQualityFindingRuleCategory of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
