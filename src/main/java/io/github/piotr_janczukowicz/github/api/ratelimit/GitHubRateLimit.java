package io.github.piotr_janczukowicz.github.api.ratelimit;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubRateLimit(int limit, int remaining, long reset, int used) {}
