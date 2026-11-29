package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
public enum GitHubCreateHostedRunnerEnterpriseImageSource {
    GITHUB("github"),
    PARTNER("partner"),
    CUSTOM("custom");

    private static final EnumUtils.ValueIndex<GitHubCreateHostedRunnerEnterpriseImageSource> VALUE_INDEX =
            EnumUtils.index(
                    GitHubCreateHostedRunnerEnterpriseImageSource.class,
                    GitHubCreateHostedRunnerEnterpriseImageSource::value);

    private final String value;

    GitHubCreateHostedRunnerEnterpriseImageSource(final String value) {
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
    public static GitHubCreateHostedRunnerEnterpriseImageSource of(final String value) {
        return VALUE_INDEX.require(value, "create hosted runner enterprise image source");
    }
}
