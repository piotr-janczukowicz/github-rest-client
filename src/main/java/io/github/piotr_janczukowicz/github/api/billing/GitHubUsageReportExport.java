package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubUsageReportExport(
        String id,
        GitHubUsageReportExportReportType reportType,
        LocalDate startDate,
        LocalDate endDate,
        GitHubUsageReportExportStatus status,
        @Nullable List<String> downloadUrls,
        @Nullable Instant createdAt,
        @Nullable String actor) {
    public GitHubUsageReportExport {
        requireNonNull(id, "id");
        requireNonNull(reportType, "reportType");
        requireNonNull(startDate, "startDate");
        requireNonNull(endDate, "endDate");
        requireNonNull(status, "status");
    }
}
