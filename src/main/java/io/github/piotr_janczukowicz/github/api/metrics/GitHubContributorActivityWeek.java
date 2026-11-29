package io.github.piotr_janczukowicz.github.api.metrics;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubContributorActivityWeek(
        @Nullable Long w,
        @Nullable Integer a,
        @Nullable Integer d,
        @Nullable Integer c) {}
