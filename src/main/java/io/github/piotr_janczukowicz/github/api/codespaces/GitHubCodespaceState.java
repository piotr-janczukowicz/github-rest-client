package io.github.piotr_janczukowicz.github.api.codespaces;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubCodespaceState {
    UNKNOWN("Unknown"),
    CREATED("Created"),
    QUEUED("Queued"),
    PROVISIONING("Provisioning"),
    AVAILABLE("Available"),
    AWAITING("Awaiting"),
    UNAVAILABLE("Unavailable"),
    DELETED("Deleted"),
    MOVED("Moved"),
    SHUTDOWN("Shutdown"),
    ARCHIVED("Archived"),
    STARTING("Starting"),
    SHUTTING_DOWN("ShuttingDown"),
    FAILED("Failed"),
    EXPORTING("Exporting"),
    UPDATING("Updating"),
    REBUILDING("Rebuilding"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCodespaceState> VALUE_INDEX =
            EnumUtils.index(GitHubCodespaceState.class, GitHubCodespaceState::value);

    private final String value;

    GitHubCodespaceState(final String value) {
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
    public static GitHubCodespaceState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
