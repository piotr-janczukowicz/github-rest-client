package io.github.piotr_janczukowicz.github.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubProjectViewSortDirection {
    ASC("asc"),
    DESC("desc"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubProjectViewSortDirection> VALUE_INDEX =
            EnumUtils.index(GitHubProjectViewSortDirection.class, GitHubProjectViewSortDirection::value);

    private final String value;

    GitHubProjectViewSortDirection(final String value) {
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
    public static GitHubProjectViewSortDirection of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
