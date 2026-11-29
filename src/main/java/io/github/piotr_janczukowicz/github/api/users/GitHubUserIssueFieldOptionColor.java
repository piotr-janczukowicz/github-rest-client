package io.github.piotr_janczukowicz.github.api.users;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubUserIssueFieldOptionColor {
    GRAY("gray"),
    BLUE("blue"),
    GREEN("green"),
    YELLOW("yellow"),
    ORANGE("orange"),
    RED("red"),
    PINK("pink"),
    PURPLE("purple"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubUserIssueFieldOptionColor> VALUE_INDEX =
            EnumUtils.index(GitHubUserIssueFieldOptionColor.class, GitHubUserIssueFieldOptionColor::value);

    private final String value;

    GitHubUserIssueFieldOptionColor(final String value) {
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
    public static GitHubUserIssueFieldOptionColor of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
