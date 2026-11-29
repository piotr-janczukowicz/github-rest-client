package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubReactionRollup(
        String url,
        int totalCount,
        @JsonProperty("+1") int plusOne,
        @JsonProperty("-1") int minusOne,
        int laugh,
        int confused,
        int heart,
        int hooray,
        int eyes,
        int rocket) {
    public GitHubReactionRollup {
        requireNonNull(url, "url");
    }
}
