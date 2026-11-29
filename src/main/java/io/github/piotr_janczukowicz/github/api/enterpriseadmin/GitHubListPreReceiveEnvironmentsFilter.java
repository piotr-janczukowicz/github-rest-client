package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubListPreReceiveEnvironmentsFilter(
        @Nullable GitHubDirection direction, @Nullable GitHubListPreReceiveEnvironmentsSort sort) {
    public static GitHubListPreReceiveEnvironmentsFilter empty() {
        return GitHubListPreReceiveEnvironmentsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("direction", direction, GitHubDirection::value)
                .value("sort", sort, GitHubListPreReceiveEnvironmentsSort::value)
                .build();
    }
}
