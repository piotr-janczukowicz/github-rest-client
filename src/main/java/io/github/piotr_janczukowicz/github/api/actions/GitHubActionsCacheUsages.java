package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubActionsCacheUsages(
        int totalCount, List<GitHubActionsCacheUsageByRepository> repositoryCacheUsages) {
    public GitHubActionsCacheUsages {
        requireNonNull(repositoryCacheUsages, "repositoryCacheUsages");
    }
}
