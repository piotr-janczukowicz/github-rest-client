package io.github.piotr_janczukowicz.github.api.copilot;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubGetUsageRecordsFilter(
        @Nullable String phrase, @Nullable GitHubGetUsageRecordsSortOrder order) {
    public static GitHubGetUsageRecordsFilter empty() {
        return GitHubGetUsageRecordsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("phrase", phrase)
                .value("order", order, GitHubGetUsageRecordsSortOrder::value)
                .build();
    }
}
