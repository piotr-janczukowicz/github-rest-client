package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubApiInsightsRouteStatsSort {
    LAST_RATE_LIMITED_TIMESTAMP("last_rate_limited_timestamp"),
    LAST_REQUEST_TIMESTAMP("last_request_timestamp"),
    RATE_LIMITED_REQUEST_COUNT("rate_limited_request_count"),
    HTTP_METHOD("http_method"),
    API_ROUTE("api_route"),
    TOTAL_REQUEST_COUNT("total_request_count");

    private static final EnumUtils.ValueIndex<GitHubApiInsightsRouteStatsSort> VALUE_INDEX =
            EnumUtils.index(GitHubApiInsightsRouteStatsSort.class, GitHubApiInsightsRouteStatsSort::value);

    private final String value;

    GitHubApiInsightsRouteStatsSort(final String value) {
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
    public static GitHubApiInsightsRouteStatsSort of(final String value) {
        return VALUE_INDEX.require(value, "api insights route stats sort");
    }
}
