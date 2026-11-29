package io.github.piotr_janczukowicz.github.api.copilotspaces;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubCopilotSpaceResourceType {
    REPOSITORY("repository"),
    GITHUB_FILE("github_file"),
    FREE_TEXT("free_text"),
    GITHUB_ISSUE("github_issue"),
    GITHUB_PULL_REQUEST("github_pull_request"),
    MEDIA_CONTENT("media_content"),
    UPLOADED_TEXT_FILE("uploaded_text_file"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCopilotSpaceResourceType> VALUE_INDEX =
            EnumUtils.index(GitHubCopilotSpaceResourceType.class, GitHubCopilotSpaceResourceType::value);

    private final String value;

    GitHubCopilotSpaceResourceType(final String value) {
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
    public static GitHubCopilotSpaceResourceType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
