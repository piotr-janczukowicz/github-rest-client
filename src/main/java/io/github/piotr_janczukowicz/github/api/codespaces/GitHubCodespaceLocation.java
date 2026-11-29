package io.github.piotr_janczukowicz.github.api.codespaces;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubCodespaceLocation {
    EAST_US("EastUs"),
    SOUTH_EAST_ASIA("SouthEastAsia"),
    WEST_EUROPE("WestEurope"),
    WEST_US2("WestUs2"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCodespaceLocation> VALUE_INDEX =
            EnumUtils.index(GitHubCodespaceLocation.class, GitHubCodespaceLocation::value);

    private final String value;

    GitHubCodespaceLocation(final String value) {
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
    public static GitHubCodespaceLocation of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
