package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
public enum GitHubUpdateHostedRunnerEnterpriseImageSource {
    GITHUB("github"),
    PARTNER("partner"),
    CUSTOM("custom");

    private static final EnumUtils.ValueIndex<GitHubUpdateHostedRunnerEnterpriseImageSource> VALUE_INDEX =
            EnumUtils.index(
                    GitHubUpdateHostedRunnerEnterpriseImageSource.class,
                    GitHubUpdateHostedRunnerEnterpriseImageSource::value);

    private final String value;

    GitHubUpdateHostedRunnerEnterpriseImageSource(final String value) {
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
    public static GitHubUpdateHostedRunnerEnterpriseImageSource of(final String value) {
        return VALUE_INDEX.require(value, "update hosted runner enterprise image source");
    }
}
