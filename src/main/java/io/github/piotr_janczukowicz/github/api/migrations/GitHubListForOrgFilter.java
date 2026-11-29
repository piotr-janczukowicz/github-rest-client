package io.github.piotr_janczukowicz.github.api.migrations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListForOrgFilter(@Nullable List<GitHubMigrationExclude> exclude) {
    public GitHubListForOrgFilter {
        exclude = ListUtils.copy(exclude);
    }

    public static GitHubListForOrgFilter empty() {
        return GitHubListForOrgFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .list("exclude", exclude, GitHubMigrationExclude::value)
                .build();
    }
}
