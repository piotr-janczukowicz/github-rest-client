package io.github.piotr_janczukowicz.github.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubProjectStatus {
    INACTIVE("INACTIVE"),
    ON_TRACK("ON_TRACK"),
    AT_RISK("AT_RISK"),
    OFF_TRACK("OFF_TRACK"),
    COMPLETE("COMPLETE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubProjectStatus> VALUE_INDEX =
            EnumUtils.index(GitHubProjectStatus.class, GitHubProjectStatus::value);

    private final String value;

    GitHubProjectStatus(final String value) {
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
    public static GitHubProjectStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
