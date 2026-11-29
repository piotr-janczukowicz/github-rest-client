package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubGetConcurrencyGroupForRepositoryFilter(
        @Nullable Integer aheadOfRun, @Nullable Integer aheadOfJob) {
    public GitHubGetConcurrencyGroupForRepositoryFilter {
        requireAtLeast(aheadOfRun, 1, "aheadOfRun");
        requireAtLeast(aheadOfJob, 1, "aheadOfJob");
    }

    public static GitHubGetConcurrencyGroupForRepositoryFilter empty() {
        return GitHubGetConcurrencyGroupForRepositoryFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("ahead_of_run", aheadOfRun)
                .value("ahead_of_job", aheadOfJob)
                .build();
    }
}
