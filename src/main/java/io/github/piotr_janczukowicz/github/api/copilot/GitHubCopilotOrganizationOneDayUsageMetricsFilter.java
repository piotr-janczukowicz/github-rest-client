package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.LocalDate;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCopilotOrganizationOneDayUsageMetricsFilter(LocalDate day) {
    public GitHubCopilotOrganizationOneDayUsageMetricsFilter {
        requireNonNull(day, "day");
    }

    public static GitHubCopilotOrganizationOneDayUsageMetricsFilter of(final LocalDate day) {
        return GitHubCopilotOrganizationOneDayUsageMetricsFilterBuilder.builder()
                .day(day)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().value("day", day).build();
    }
}
