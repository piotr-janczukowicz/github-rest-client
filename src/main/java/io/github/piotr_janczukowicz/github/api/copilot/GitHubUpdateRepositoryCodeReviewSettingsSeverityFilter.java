package io.github.piotr_janczukowicz.github.api.copilot;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubUpdateRepositoryCodeReviewSettingsSeverityFilter {
    NO_FILTER("no_filter"),
    LOW("low"),
    LOW_AND_MEDIUM("low_and_medium");

    private static final EnumUtils.ValueIndex<GitHubUpdateRepositoryCodeReviewSettingsSeverityFilter> VALUE_INDEX =
            EnumUtils.index(
                    GitHubUpdateRepositoryCodeReviewSettingsSeverityFilter.class,
                    GitHubUpdateRepositoryCodeReviewSettingsSeverityFilter::value);

    private final String value;

    GitHubUpdateRepositoryCodeReviewSettingsSeverityFilter(final String value) {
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
    public static GitHubUpdateRepositoryCodeReviewSettingsSeverityFilter of(final String value) {
        return VALUE_INDEX.require(value, "update repository code review settings severity filter");
    }
}
