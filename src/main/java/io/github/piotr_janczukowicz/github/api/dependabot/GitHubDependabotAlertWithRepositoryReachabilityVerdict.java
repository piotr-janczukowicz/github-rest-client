package io.github.piotr_janczukowicz.github.api.dependabot;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubDependabotAlertWithRepositoryReachabilityVerdict {
    REACHABLE("reachable"),
    UNREACHABLE("unreachable"),
    POTENTIALLY_REACHABLE("potentially_reachable"),
    UNAVAILABLE("unavailable"),
    DISABLED("disabled"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubDependabotAlertWithRepositoryReachabilityVerdict> VALUE_INDEX =
            EnumUtils.index(
                    GitHubDependabotAlertWithRepositoryReachabilityVerdict.class,
                    GitHubDependabotAlertWithRepositoryReachabilityVerdict::value);

    private final String value;

    GitHubDependabotAlertWithRepositoryReachabilityVerdict(final String value) {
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
    public static GitHubDependabotAlertWithRepositoryReachabilityVerdict of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
