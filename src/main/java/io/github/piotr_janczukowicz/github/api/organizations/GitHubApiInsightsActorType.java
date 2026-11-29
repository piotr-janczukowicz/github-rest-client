package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubApiInsightsActorType {
    INSTALLATION("installation"),
    CLASSIC_PAT("classic_pat"),
    FINE_GRAINED_PAT("fine_grained_pat"),
    OAUTH_APP("oauth_app"),
    GITHUB_APP_USER_TO_SERVER("github_app_user_to_server");

    private static final EnumUtils.ValueIndex<GitHubApiInsightsActorType> VALUE_INDEX =
            EnumUtils.index(GitHubApiInsightsActorType.class, GitHubApiInsightsActorType::value);

    private final String value;

    GitHubApiInsightsActorType(final String value) {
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
    public static GitHubApiInsightsActorType of(final String value) {
        return VALUE_INDEX.require(value, "api insights actor type");
    }
}
