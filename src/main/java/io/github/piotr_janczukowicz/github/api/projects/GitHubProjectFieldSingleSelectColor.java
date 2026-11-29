package io.github.piotr_janczukowicz.github.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubProjectFieldSingleSelectColor {
    BLUE("BLUE"),
    GRAY("GRAY"),
    GREEN("GREEN"),
    ORANGE("ORANGE"),
    PINK("PINK"),
    PURPLE("PURPLE"),
    RED("RED"),
    YELLOW("YELLOW");

    private static final EnumUtils.ValueIndex<GitHubProjectFieldSingleSelectColor> VALUE_INDEX =
            EnumUtils.index(GitHubProjectFieldSingleSelectColor.class, GitHubProjectFieldSingleSelectColor::value);

    private final String value;

    GitHubProjectFieldSingleSelectColor(final String value) {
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
    public static GitHubProjectFieldSingleSelectColor of(final String value) {
        return VALUE_INDEX.require(value, "project field single select color");
    }
}
