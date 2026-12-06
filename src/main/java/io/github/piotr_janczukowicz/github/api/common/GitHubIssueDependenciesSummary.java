package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubIssueDependenciesSummary(int blockedBy, int blocking, int totalBlockedBy, int totalBlocking) {}
