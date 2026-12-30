package io.github.piotr_janczukowicz.github.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubCreateOrUpdatePullRequestArtifactType {
    GENERIC("generic"),
    EMBEDDED_HTML("embedded_html");

    private static final EnumUtils.ValueIndex<GitHubCreateOrUpdatePullRequestArtifactType> VALUE_INDEX =
            EnumUtils.index(
                    GitHubCreateOrUpdatePullRequestArtifactType.class,
                    GitHubCreateOrUpdatePullRequestArtifactType::value);

    private final String value;

    GitHubCreateOrUpdatePullRequestArtifactType(final String value) {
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
    public static GitHubCreateOrUpdatePullRequestArtifactType of(final String value) {
        return VALUE_INDEX.require(value, "create or update pull request artifact type");
    }
}
