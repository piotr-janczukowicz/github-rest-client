package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSecurityAdvisoryEpss(
        @Nullable Double percentage, @Nullable Double percentile) {
    public GitHubSecurityAdvisoryEpss {
        requireBetween(percentage, 0.0, 100.0, "percentage");
        requireBetween(percentile, 0.0, 100.0, "percentile");
    }
}
