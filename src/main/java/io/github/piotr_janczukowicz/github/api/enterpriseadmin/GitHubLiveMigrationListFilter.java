package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubLiveMigrationListFilter(
        @Nullable Integer pageSize, @Nullable GitHubLiveMigrationListStatus status) {
    public GitHubLiveMigrationListFilter {
        requireBetween(pageSize, 1, 100, "pageSize");
    }

    public static GitHubLiveMigrationListFilter empty() {
        return GitHubLiveMigrationListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("page_size", pageSize)
                .value("status", status, GitHubLiveMigrationListStatus::value)
                .build();
    }
}
