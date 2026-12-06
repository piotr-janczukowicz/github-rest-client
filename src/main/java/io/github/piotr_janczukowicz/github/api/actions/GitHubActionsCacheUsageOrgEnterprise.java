package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubActionsCacheUsageOrgEnterprise(int totalActiveCachesCount, long totalActiveCachesSizeInBytes) {}
