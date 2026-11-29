package io.github.piotr_janczukowicz.github.api.copilotspaces;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubCreateResourceType {
    REPOSITORY("repository"),
    GITHUB_FILE("github_file"),
    FREE_TEXT("free_text"),
    GITHUB_ISSUE("github_issue"),
    GITHUB_PULL_REQUEST("github_pull_request");

    private static final EnumUtils.ValueIndex<GitHubCreateResourceType> VALUE_INDEX =
            EnumUtils.index(GitHubCreateResourceType.class, GitHubCreateResourceType::value);

    private final String value;

    GitHubCreateResourceType(final String value) {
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
    public static GitHubCreateResourceType of(final String value) {
        return VALUE_INDEX.require(value, "create resource type");
    }
}
