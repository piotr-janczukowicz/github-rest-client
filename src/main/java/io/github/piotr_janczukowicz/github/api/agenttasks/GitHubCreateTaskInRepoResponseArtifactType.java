package io.github.piotr_janczukowicz.github.api.agenttasks;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubCreateTaskInRepoResponseArtifactType {
    PULL("pull"),
    BRANCH("branch"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCreateTaskInRepoResponseArtifactType> VALUE_INDEX = EnumUtils.index(
            GitHubCreateTaskInRepoResponseArtifactType.class, GitHubCreateTaskInRepoResponseArtifactType::value);

    private final String value;

    GitHubCreateTaskInRepoResponseArtifactType(final String value) {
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
    public static GitHubCreateTaskInRepoResponseArtifactType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
