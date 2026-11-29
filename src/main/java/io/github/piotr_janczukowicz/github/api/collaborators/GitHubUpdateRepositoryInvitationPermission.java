package io.github.piotr_janczukowicz.github.api.collaborators;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubUpdateRepositoryInvitationPermission {
    READ("read"),
    WRITE("write"),
    MAINTAIN("maintain"),
    TRIAGE("triage"),
    MODERATE("moderate"),
    ADMIN("admin");

    private static final EnumUtils.ValueIndex<GitHubUpdateRepositoryInvitationPermission> VALUE_INDEX = EnumUtils.index(
            GitHubUpdateRepositoryInvitationPermission.class, GitHubUpdateRepositoryInvitationPermission::value);

    private final String value;

    GitHubUpdateRepositoryInvitationPermission(final String value) {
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
    public static GitHubUpdateRepositoryInvitationPermission of(final String value) {
        return VALUE_INDEX.require(value, "update repository invitation permission");
    }
}
