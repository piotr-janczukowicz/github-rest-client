package io.github.piotr_janczukowicz.github.api.ratelimit;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubRateLimit(int limit, int remaining, long reset, int used) {}
