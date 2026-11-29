package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
@GhesVersions(since = "3.23")
public enum GitHubActionsPolicySourceType {
    REPOSITORY("Repository"),
    ORGANIZATION("Organization"),
    ENTERPRISE("Enterprise"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubActionsPolicySourceType> VALUE_INDEX =
            EnumUtils.index(GitHubActionsPolicySourceType.class, GitHubActionsPolicySourceType::value);

    private final String value;

    GitHubActionsPolicySourceType(final String value) {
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
    public static GitHubActionsPolicySourceType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
