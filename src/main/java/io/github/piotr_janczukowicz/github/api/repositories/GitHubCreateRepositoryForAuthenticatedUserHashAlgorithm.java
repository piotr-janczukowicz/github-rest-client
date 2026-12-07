package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubCreateRepositoryForAuthenticatedUserHashAlgorithm {
    SHA1("sha1"),
    SHA256("sha256");

    private static final EnumUtils.ValueIndex<GitHubCreateRepositoryForAuthenticatedUserHashAlgorithm> VALUE_INDEX =
            EnumUtils.index(
                    GitHubCreateRepositoryForAuthenticatedUserHashAlgorithm.class,
                    GitHubCreateRepositoryForAuthenticatedUserHashAlgorithm::value);

    private final String value;

    GitHubCreateRepositoryForAuthenticatedUserHashAlgorithm(final String value) {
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
    public static GitHubCreateRepositoryForAuthenticatedUserHashAlgorithm of(final String value) {
        return VALUE_INDEX.require(value, "create repository for authenticated user hash algorithm");
    }
}
