package io.github.piotr_janczukowicz.github.api.metrics;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubTrafficPer {
    DAY("day"),
    WEEK("week");

    private static final EnumUtils.ValueIndex<GitHubTrafficPer> VALUE_INDEX =
            EnumUtils.index(GitHubTrafficPer.class, GitHubTrafficPer::value);

    private final String value;

    GitHubTrafficPer(final String value) {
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
    public static GitHubTrafficPer of(final String value) {
        return VALUE_INDEX.require(value, "traffic per");
    }
}
