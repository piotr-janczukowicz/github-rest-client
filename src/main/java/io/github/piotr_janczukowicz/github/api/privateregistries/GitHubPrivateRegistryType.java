package io.github.piotr_janczukowicz.github.api.privateregistries;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubPrivateRegistryType {
    MAVEN_REPOSITORY("maven_repository"),
    NUGET_FEED("nuget_feed"),
    GOPROXY_SERVER("goproxy_server"),
    NPM_REGISTRY("npm_registry"),
    RUBYGEMS_SERVER("rubygems_server"),
    CARGO_REGISTRY("cargo_registry"),
    COMPOSER_REPOSITORY("composer_repository"),
    DOCKER_REGISTRY("docker_registry"),
    GIT_SOURCE("git_source"),
    HELM_REGISTRY("helm_registry"),
    HEX_ORGANIZATION("hex_organization"),
    HEX_REPOSITORY("hex_repository"),
    PUB_REPOSITORY("pub_repository"),
    PYTHON_INDEX("python_index"),
    TERRAFORM_REGISTRY("terraform_registry"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubPrivateRegistryType> VALUE_INDEX =
            EnumUtils.index(GitHubPrivateRegistryType.class, GitHubPrivateRegistryType::value);

    private final String value;

    GitHubPrivateRegistryType(final String value) {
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
    public static GitHubPrivateRegistryType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
