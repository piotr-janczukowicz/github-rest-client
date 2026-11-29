package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubCreateUsageReportExportPayload(
        GitHubCreateUsageReportExportPayloadReportType reportType,
        LocalDate startDate,
        @Nullable LocalDate endDate,
        @Nullable Boolean sendEmail) {
    public GitHubCreateUsageReportExportPayload {
        requireNonNull(reportType, "reportType");
        requireNonNull(startDate, "startDate");
    }
}
