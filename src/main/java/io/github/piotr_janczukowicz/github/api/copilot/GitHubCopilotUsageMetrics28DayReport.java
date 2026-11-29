package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.LocalDate;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCopilotUsageMetrics28DayReport(
        List<String> downloadLinks, LocalDate reportStartDay, LocalDate reportEndDay) {
    public GitHubCopilotUsageMetrics28DayReport {
        requireNonNull(downloadLinks, "downloadLinks");
        requireNonNull(reportStartDay, "reportStartDay");
        requireNonNull(reportEndDay, "reportEndDay");
    }
}
