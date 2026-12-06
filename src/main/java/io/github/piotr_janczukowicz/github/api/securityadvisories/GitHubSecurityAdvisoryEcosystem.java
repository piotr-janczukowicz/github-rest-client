package io.github.piotr_janczukowicz.github.api.securityadvisories;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubSecurityAdvisoryEcosystem {
    EMPTY(""),
    RUBYGEMS("rubygems"),
    NPM("npm"),
    PIP("pip"),
    MAVEN("maven"),
    NUGET("nuget"),
    COMPOSER("composer"),
    GO("go"),
    RUST("rust"),
    ERLANG("erlang"),
    ACTIONS("actions"),
    PUB("pub"),
    OTHER("other"),
    SWIFT("swift"),
    VS_CODE("vs code"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubSecurityAdvisoryEcosystem> VALUE_INDEX =
            EnumUtils.index(GitHubSecurityAdvisoryEcosystem.class, GitHubSecurityAdvisoryEcosystem::value);

    private final String value;

    GitHubSecurityAdvisoryEcosystem(final String value) {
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
    public static GitHubSecurityAdvisoryEcosystem of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
