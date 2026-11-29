package io.github.piotr_janczukowicz.github.api.dependencygraph;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
public enum GitHubEnterpriseLicensePolicyItemPackageManager {
    UNKNOWN("unknown"),
    RUBYGEMS("rubygems"),
    NPM("npm"),
    PIP("pip"),
    MAVEN("maven"),
    NUGET("nuget"),
    COMPOSER("composer"),
    GOMOD("gomod"),
    RUST("rust"),
    ACTIONS("actions"),
    PUB("pub"),
    SWIFT("swift"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubEnterpriseLicensePolicyItemPackageManager> VALUE_INDEX =
            EnumUtils.index(
                    GitHubEnterpriseLicensePolicyItemPackageManager.class,
                    GitHubEnterpriseLicensePolicyItemPackageManager::value);

    private final String value;

    GitHubEnterpriseLicensePolicyItemPackageManager(final String value) {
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
    public static GitHubEnterpriseLicensePolicyItemPackageManager of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
