package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

public final class GitHubBillingUsageReportsApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final PathTemplate LIST_USAGE_REPORT_EXPORTS =
            PathTemplate.of("/enterprises/{enterprise}/settings/billing/reports");
    private static final PathTemplate GET_USAGE_REPORT_EXPORT =
            PathTemplate.of("/enterprises/{enterprise}/settings/billing/reports/{report_id}");

    public GitHubBillingUsageReportsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List usage report exports ({@code GET /enterprises/{enterprise}/settings/billing/reports}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubUsageReportExportList listUsageReportExports(final String enterprise) throws IOException {
        requireFlavor("billing/list-usage-report-exports", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(get(LIST_USAGE_REPORT_EXPORTS, enterprise), GitHubUsageReportExportList.class);
    }

    /**
     * Create usage report export ({@code POST /enterprises/{enterprise}/settings/billing/reports}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubUsageReportExport createUsageReportExport(
            final String enterprise, final GitHubCreateUsageReportExportPayload payload) throws IOException {
        requireFlavor("billing/create-usage-report-export", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(LIST_USAGE_REPORT_EXPORTS, enterprise), payload), GitHubUsageReportExport.class);
    }

    /**
     * Get usage report export ({@code GET /enterprises/{enterprise}/settings/billing/reports/{report_id}}).
     *
     * @param enterprise the enterprise
     * @param reportId the report id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} or {@code reportId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubUsageReportExport> getUsageReportExport(final String enterprise, final String reportId)
            throws IOException {
        requireFlavor("billing/get-usage-report-export", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(reportId, "reportId");
        return caller.find(get(GET_USAGE_REPORT_EXPORT, enterprise, reportId), GitHubUsageReportExport.class);
    }
}
