package io.github.piotr_janczukowicz.github.api.billing;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.CLOUD)
@RecordBuilder
public record GitHubGetAllBudgetsOrgFilter(
        @Nullable GitHubGetAllBudgetsOrgScope scope,
        @Nullable String user) {
    public static GitHubGetAllBudgetsOrgFilter empty() {
        return GitHubGetAllBudgetsOrgFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("scope", scope, GitHubGetAllBudgetsOrgScope::value)
                .text("user", user)
                .build();
    }
}
