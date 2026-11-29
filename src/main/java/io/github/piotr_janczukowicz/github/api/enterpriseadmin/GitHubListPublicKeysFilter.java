package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubListPublicKeysFilter(
        @Nullable GitHubDirection direction,
        @Nullable GitHubListPublicKeysSort sort,
        @Nullable Instant since) {
    public static GitHubListPublicKeysFilter empty() {
        return GitHubListPublicKeysFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("direction", direction, GitHubDirection::value)
                .value("sort", sort, GitHubListPublicKeysSort::value)
                .value("since", since)
                .build();
    }
}
