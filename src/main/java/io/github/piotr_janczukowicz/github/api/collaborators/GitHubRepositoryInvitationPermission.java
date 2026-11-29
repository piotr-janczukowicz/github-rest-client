package io.github.piotr_janczukowicz.github.api.collaborators;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRepositoryInvitationPermission {
    READ("read"),
    WRITE("write"),
    ADMIN("admin"),
    TRIAGE("triage"),
    MODERATE("moderate"),
    MAINTAIN("maintain"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubRepositoryInvitationPermission> VALUE_INDEX =
            EnumUtils.index(GitHubRepositoryInvitationPermission.class, GitHubRepositoryInvitationPermission::value);

    private final String value;

    GitHubRepositoryInvitationPermission(final String value) {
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
    public static GitHubRepositoryInvitationPermission of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
