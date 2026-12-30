package io.github.piotr_janczukowicz.github.api.dependabot;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubDependabotUpdateJobTrigger {
    API("api"),
    SCHEDULE("schedule"),
    BUTTON("button"),
    CONFIG_CHANGE("config_change"),
    UNKNOWN("unknown"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubDependabotUpdateJobTrigger> VALUE_INDEX =
            EnumUtils.index(GitHubDependabotUpdateJobTrigger.class, GitHubDependabotUpdateJobTrigger::value);

    private final String value;

    GitHubDependabotUpdateJobTrigger(final String value) {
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
    public static GitHubDependabotUpdateJobTrigger of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
