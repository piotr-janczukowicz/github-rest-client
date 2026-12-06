package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubActionsCacheUsageByRepository(
        String fullName, long activeCachesSizeInBytes, int activeCachesCount) {
    public GitHubActionsCacheUsageByRepository {
        requireNonNull(fullName, "fullName");
    }
}
