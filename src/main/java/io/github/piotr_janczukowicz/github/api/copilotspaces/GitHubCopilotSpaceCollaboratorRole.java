package io.github.piotr_janczukowicz.github.api.copilotspaces;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubCopilotSpaceCollaboratorRole {
    READER("reader"),
    WRITER("writer"),
    ADMIN("admin"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCopilotSpaceCollaboratorRole> VALUE_INDEX =
            EnumUtils.index(GitHubCopilotSpaceCollaboratorRole.class, GitHubCopilotSpaceCollaboratorRole::value);

    private final String value;

    GitHubCopilotSpaceCollaboratorRole(final String value) {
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
    public static GitHubCopilotSpaceCollaboratorRole of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
