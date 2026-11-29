package io.github.piotr_janczukowicz.github.api.migrations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@Deprecated
public enum GitHubImportStatus {
    AUTH("auth"),
    ERROR("error"),
    NONE("none"),
    DETECTING("detecting"),
    CHOOSE("choose"),
    AUTH_FAILED("auth_failed"),
    IMPORTING("importing"),
    MAPPING("mapping"),
    WAITING_TO_PUSH("waiting_to_push"),
    PUSHING("pushing"),
    COMPLETE("complete"),
    SETUP("setup"),
    UNKNOWN("unknown"),
    DETECTION_FOUND_MULTIPLE("detection_found_multiple"),
    DETECTION_FOUND_NOTHING("detection_found_nothing"),
    DETECTION_NEEDS_AUTH("detection_needs_auth"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubImportStatus> VALUE_INDEX =
            EnumUtils.index(GitHubImportStatus.class, GitHubImportStatus::value);

    private final String value;

    GitHubImportStatus(final String value) {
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
    public static GitHubImportStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
