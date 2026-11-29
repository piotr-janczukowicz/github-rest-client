package io.github.piotr_janczukowicz.github.api.checks;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubUpdateCheckRunConclusion {
    ACTION_REQUIRED("action_required"),
    CANCELLED("cancelled"),
    FAILURE("failure"),
    NEUTRAL("neutral"),
    SUCCESS("success"),
    SKIPPED("skipped"),
    STALE("stale"),
    TIMED_OUT("timed_out");

    private static final EnumUtils.ValueIndex<GitHubUpdateCheckRunConclusion> VALUE_INDEX =
            EnumUtils.index(GitHubUpdateCheckRunConclusion.class, GitHubUpdateCheckRunConclusion::value);

    private final String value;

    GitHubUpdateCheckRunConclusion(final String value) {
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
    public static GitHubUpdateCheckRunConclusion of(final String value) {
        return VALUE_INDEX.require(value, "update check run conclusion");
    }
}
