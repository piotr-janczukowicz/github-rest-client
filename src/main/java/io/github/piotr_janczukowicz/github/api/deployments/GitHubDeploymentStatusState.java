package io.github.piotr_janczukowicz.github.api.deployments;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubDeploymentStatusState {
    ERROR("error"),
    FAILURE("failure"),
    INACTIVE("inactive"),
    PENDING("pending"),
    SUCCESS("success"),
    QUEUED("queued"),
    IN_PROGRESS("in_progress"),
    WAITING("waiting"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubDeploymentStatusState> VALUE_INDEX =
            EnumUtils.index(GitHubDeploymentStatusState.class, GitHubDeploymentStatusState::value);

    private final String value;

    GitHubDeploymentStatusState(final String value) {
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
    public static GitHubDeploymentStatusState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
