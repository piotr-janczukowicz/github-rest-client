package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubCodeScanningAlertStateQuery {
    OPEN("open"),
    CLOSED("closed"),
    DISMISSED("dismissed"),
    FIXED("fixed");

    private static final EnumUtils.ValueIndex<GitHubCodeScanningAlertStateQuery> VALUE_INDEX =
            EnumUtils.index(GitHubCodeScanningAlertStateQuery.class, GitHubCodeScanningAlertStateQuery::value);

    private final String value;

    GitHubCodeScanningAlertStateQuery(final String value) {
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
    public static GitHubCodeScanningAlertStateQuery of(final String value) {
        return VALUE_INDEX.require(value, "code scanning alert state query");
    }
}
