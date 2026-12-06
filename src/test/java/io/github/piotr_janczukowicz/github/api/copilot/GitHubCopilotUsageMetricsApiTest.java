package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubCursorRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.time.LocalDate;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubCopilotUsageMetricsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCopilotUsageMetricsApi api() {
        return new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCopilotUsageMetricsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void copilotEnterpriseOneDayUsageMetrics_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotEnterpriseOneDayUsageMetrics(
                "enterprise", GitHubCopilotEnterpriseOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void copilotEnterpriseOneDayUsageMetrics_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotEnterpriseOneDayUsageMetrics(
                "enterprise", GitHubCopilotEnterpriseOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01"))));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void copilotEnterpriseOneDayUsageMetrics_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        final GitHubCopilotUsageMetrics1DayReport result = api().copilotEnterpriseOneDayUsageMetrics(
                        "enterprise",
                        GitHubCopilotEnterpriseOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01")));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.copilotUsageMetrics1DayReport());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/copilot/metrics/reports/enterprise-1-day");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("day", "2026-01-01");
        });
    }

    @Test
    void copilotEnterpriseOneDayUsageMetrics_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().copilotEnterpriseOneDayUsageMetrics(
                        "enterprise",
                        GitHubCopilotEnterpriseOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void copilotEnterpriseOneDayUsageMetrics_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        api().copilotEnterpriseOneDayUsageMetrics(
                        "enterprise", CopilotCatalogFixtures.copilotEnterpriseOneDayUsageMetricsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("day", "2026-01-01");
    }

    @Test
    void copilotEnterpriseOneDayUsageMetrics_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.copilotEnterpriseOneDayUsageMetrics("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void copilotEnterpriseOneDayUsageMetrics_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();
        final GitHubCopilotEnterpriseOneDayUsageMetricsFilter filter =
                GitHubCopilotEnterpriseOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01"));

        final Throwable thrown = catchThrowable(() -> api.copilotEnterpriseOneDayUsageMetrics(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void copilotEnterpriseUsageMetrics_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotEnterpriseUsageMetrics("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void copilotEnterpriseUsageMetrics_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotEnterpriseUsageMetrics("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void copilotEnterpriseUsageMetrics_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotUsageMetrics28DayReport.class,
                                "copilot-usage-metrics28-day-report.json")));

        final GitHubCopilotUsageMetrics28DayReport result = api().copilotEnterpriseUsageMetrics("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.copilotUsageMetrics28DayReport());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/copilot/metrics/reports/enterprise-28-day/latest");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void copilotEnterpriseUsageMetrics_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().copilotEnterpriseUsageMetrics("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void copilotEnterpriseUsageMetrics_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.copilotEnterpriseUsageMetrics(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void copilotEnterpriseReposOneDayReport_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotEnterpriseReposOneDayReport(
                "enterprise", GitHubCopilotEnterpriseReposOneDayReportFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void copilotEnterpriseReposOneDayReport_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotEnterpriseReposOneDayReport(
                "enterprise", GitHubCopilotEnterpriseReposOneDayReportFilter.of(LocalDate.parse("2026-01-01"))));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void copilotEnterpriseReposOneDayReport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        final Optional<GitHubCopilotUsageMetrics1DayReport> result = api().copilotEnterpriseReposOneDayReport(
                        "enterprise", GitHubCopilotEnterpriseReposOneDayReportFilter.of(LocalDate.parse("2026-01-01")));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CopilotCatalogFixtures.copilotUsageMetrics1DayReport());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/copilot/metrics/reports/repos-1-day");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("day", "2026-01-01");
        });
    }

    @Test
    void copilotEnterpriseReposOneDayReport_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().copilotEnterpriseReposOneDayReport(
                        "enterprise",
                        GitHubCopilotEnterpriseReposOneDayReportFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void copilotEnterpriseReposOneDayReport_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitHubCopilotUsageMetrics1DayReport> result = api().copilotEnterpriseReposOneDayReport(
                        "enterprise", GitHubCopilotEnterpriseReposOneDayReportFilter.of(LocalDate.parse("2026-01-01")));

        assertThat(result).isEmpty();
    }

    @Test
    void copilotEnterpriseReposOneDayReport_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        api().copilotEnterpriseReposOneDayReport(
                        "enterprise", CopilotCatalogFixtures.copilotEnterpriseReposOneDayReportFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("day", "2026-01-01");
    }

    @Test
    void copilotEnterpriseReposOneDayReport_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.copilotEnterpriseReposOneDayReport("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void copilotEnterpriseReposOneDayReport_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();
        final GitHubCopilotEnterpriseReposOneDayReportFilter filter =
                GitHubCopilotEnterpriseReposOneDayReportFilter.of(LocalDate.parse("2026-01-01"));

        final Throwable thrown = catchThrowable(() -> api.copilotEnterpriseReposOneDayReport(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void copilotEnterpriseUserTeamsOneDayReport_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotEnterpriseUserTeamsOneDayReport(
                "enterprise", GitHubCopilotEnterpriseUserTeamsOneDayReportFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void copilotEnterpriseUserTeamsOneDayReport_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotEnterpriseUserTeamsOneDayReport(
                "enterprise", GitHubCopilotEnterpriseUserTeamsOneDayReportFilter.of(LocalDate.parse("2026-01-01"))));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void copilotEnterpriseUserTeamsOneDayReport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        final GitHubCopilotUsageMetrics1DayReport result = api().copilotEnterpriseUserTeamsOneDayReport(
                        "enterprise",
                        GitHubCopilotEnterpriseUserTeamsOneDayReportFilter.of(LocalDate.parse("2026-01-01")));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.copilotUsageMetrics1DayReport());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/copilot/metrics/reports/user-teams-1-day");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("day", "2026-01-01");
        });
    }

    @Test
    void copilotEnterpriseUserTeamsOneDayReport_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().copilotEnterpriseUserTeamsOneDayReport(
                        "enterprise",
                        GitHubCopilotEnterpriseUserTeamsOneDayReportFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void copilotEnterpriseUserTeamsOneDayReport_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        api().copilotEnterpriseUserTeamsOneDayReport(
                        "enterprise", CopilotCatalogFixtures.copilotEnterpriseUserTeamsOneDayReportFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("day", "2026-01-01");
    }

    @Test
    void copilotEnterpriseUserTeamsOneDayReport_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.copilotEnterpriseUserTeamsOneDayReport("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void copilotEnterpriseUserTeamsOneDayReport_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();
        final GitHubCopilotEnterpriseUserTeamsOneDayReportFilter filter =
                GitHubCopilotEnterpriseUserTeamsOneDayReportFilter.of(LocalDate.parse("2026-01-01"));

        final Throwable thrown = catchThrowable(() -> api.copilotEnterpriseUserTeamsOneDayReport(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void copilotUsersOneDayUsageMetrics_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotUsersOneDayUsageMetrics(
                "enterprise", GitHubCopilotUsersOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void copilotUsersOneDayUsageMetrics_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotUsersOneDayUsageMetrics(
                "enterprise", GitHubCopilotUsersOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01"))));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void copilotUsersOneDayUsageMetrics_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        final GitHubCopilotUsageMetrics1DayReport result = api().copilotUsersOneDayUsageMetrics(
                        "enterprise", GitHubCopilotUsersOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01")));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.copilotUsageMetrics1DayReport());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/copilot/metrics/reports/users-1-day");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("day", "2026-01-01");
        });
    }

    @Test
    void copilotUsersOneDayUsageMetrics_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().copilotUsersOneDayUsageMetrics(
                        "enterprise", GitHubCopilotUsersOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void copilotUsersOneDayUsageMetrics_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        api().copilotUsersOneDayUsageMetrics(
                        "enterprise", CopilotCatalogFixtures.copilotUsersOneDayUsageMetricsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("day", "2026-01-01");
    }

    @Test
    void copilotUsersOneDayUsageMetrics_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.copilotUsersOneDayUsageMetrics("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void copilotUsersOneDayUsageMetrics_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();
        final GitHubCopilotUsersOneDayUsageMetricsFilter filter =
                GitHubCopilotUsersOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01"));

        final Throwable thrown = catchThrowable(() -> api.copilotUsersOneDayUsageMetrics(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void copilotUsersUsageMetrics_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotUsersUsageMetrics("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void copilotUsersUsageMetrics_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotUsersUsageMetrics("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void copilotUsersUsageMetrics_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotUsageMetrics28DayReport.class,
                                "copilot-usage-metrics28-day-report.json")));

        final GitHubCopilotUsageMetrics28DayReport result = api().copilotUsersUsageMetrics("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.copilotUsageMetrics28DayReport());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/copilot/metrics/reports/users-28-day/latest");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void copilotUsersUsageMetrics_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().copilotUsersUsageMetrics("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void copilotUsersUsageMetrics_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.copilotUsersUsageMetrics(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void copilotOrganizationOneDayUsageMetrics_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotOrganizationOneDayUsageMetrics(
                "org", GitHubCopilotOrganizationOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void copilotOrganizationOneDayUsageMetrics_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotOrganizationOneDayUsageMetrics(
                "org", GitHubCopilotOrganizationOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01"))));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void copilotOrganizationOneDayUsageMetrics_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        final Optional<GitHubCopilotUsageMetrics1DayReport> result = api().copilotOrganizationOneDayUsageMetrics(
                        "org", GitHubCopilotOrganizationOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01")));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CopilotCatalogFixtures.copilotUsageMetrics1DayReport());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/copilot/metrics/reports/organization-1-day");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("day", "2026-01-01");
        });
    }

    @Test
    void copilotOrganizationOneDayUsageMetrics_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().copilotOrganizationOneDayUsageMetrics(
                        "org", GitHubCopilotOrganizationOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void copilotOrganizationOneDayUsageMetrics_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitHubCopilotUsageMetrics1DayReport> result = api().copilotOrganizationOneDayUsageMetrics(
                        "org", GitHubCopilotOrganizationOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01")));

        assertThat(result).isEmpty();
    }

    @Test
    void copilotOrganizationOneDayUsageMetrics_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        api().copilotOrganizationOneDayUsageMetrics(
                        "org", CopilotCatalogFixtures.copilotOrganizationOneDayUsageMetricsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("day", "2026-01-01");
    }

    @Test
    void copilotOrganizationOneDayUsageMetrics_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.copilotOrganizationOneDayUsageMetrics("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void copilotOrganizationOneDayUsageMetrics_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();
        final GitHubCopilotOrganizationOneDayUsageMetricsFilter filter =
                GitHubCopilotOrganizationOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01"));

        final Throwable thrown = catchThrowable(() -> api.copilotOrganizationOneDayUsageMetrics(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void copilotOrganizationUsageMetrics_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotOrganizationUsageMetrics("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void copilotOrganizationUsageMetrics_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotOrganizationUsageMetrics("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void copilotOrganizationUsageMetrics_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotUsageMetrics28DayReport.class,
                                "copilot-usage-metrics28-day-report.json")));

        final GitHubCopilotUsageMetrics28DayReport result = api().copilotOrganizationUsageMetrics("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.copilotUsageMetrics28DayReport());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/copilot/metrics/reports/organization-28-day/latest");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void copilotOrganizationUsageMetrics_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().copilotOrganizationUsageMetrics("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void copilotOrganizationUsageMetrics_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.copilotOrganizationUsageMetrics(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void copilotOrganizationReposOneDayReport_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotOrganizationReposOneDayReport(
                "org", GitHubCopilotOrganizationReposOneDayReportFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void copilotOrganizationReposOneDayReport_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotOrganizationReposOneDayReport(
                "org", GitHubCopilotOrganizationReposOneDayReportFilter.of(LocalDate.parse("2026-01-01"))));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void copilotOrganizationReposOneDayReport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        final Optional<GitHubCopilotUsageMetrics1DayReport> result = api().copilotOrganizationReposOneDayReport(
                        "org", GitHubCopilotOrganizationReposOneDayReportFilter.of(LocalDate.parse("2026-01-01")));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CopilotCatalogFixtures.copilotUsageMetrics1DayReport());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/copilot/metrics/reports/repos-1-day");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("day", "2026-01-01");
        });
    }

    @Test
    void copilotOrganizationReposOneDayReport_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().copilotOrganizationReposOneDayReport(
                        "org", GitHubCopilotOrganizationReposOneDayReportFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void copilotOrganizationReposOneDayReport_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitHubCopilotUsageMetrics1DayReport> result = api().copilotOrganizationReposOneDayReport(
                        "org", GitHubCopilotOrganizationReposOneDayReportFilter.of(LocalDate.parse("2026-01-01")));

        assertThat(result).isEmpty();
    }

    @Test
    void copilotOrganizationReposOneDayReport_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        api().copilotOrganizationReposOneDayReport(
                        "org", CopilotCatalogFixtures.copilotOrganizationReposOneDayReportFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("day", "2026-01-01");
    }

    @Test
    void copilotOrganizationReposOneDayReport_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.copilotOrganizationReposOneDayReport("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void copilotOrganizationReposOneDayReport_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();
        final GitHubCopilotOrganizationReposOneDayReportFilter filter =
                GitHubCopilotOrganizationReposOneDayReportFilter.of(LocalDate.parse("2026-01-01"));

        final Throwable thrown = catchThrowable(() -> api.copilotOrganizationReposOneDayReport(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void copilotOrganizationUserTeamsOneDayReport_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotOrganizationUserTeamsOneDayReport(
                "org", GitHubCopilotOrganizationUserTeamsOneDayReportFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void copilotOrganizationUserTeamsOneDayReport_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotOrganizationUserTeamsOneDayReport(
                "org", GitHubCopilotOrganizationUserTeamsOneDayReportFilter.of(LocalDate.parse("2026-01-01"))));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void copilotOrganizationUserTeamsOneDayReport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        final Optional<GitHubCopilotUsageMetrics1DayReport> result = api().copilotOrganizationUserTeamsOneDayReport(
                        "org", GitHubCopilotOrganizationUserTeamsOneDayReportFilter.of(LocalDate.parse("2026-01-01")));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CopilotCatalogFixtures.copilotUsageMetrics1DayReport());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/copilot/metrics/reports/user-teams-1-day");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("day", "2026-01-01");
        });
    }

    @Test
    void copilotOrganizationUserTeamsOneDayReport_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().copilotOrganizationUserTeamsOneDayReport(
                        "org", GitHubCopilotOrganizationUserTeamsOneDayReportFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void copilotOrganizationUserTeamsOneDayReport_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitHubCopilotUsageMetrics1DayReport> result = api().copilotOrganizationUserTeamsOneDayReport(
                        "org", GitHubCopilotOrganizationUserTeamsOneDayReportFilter.of(LocalDate.parse("2026-01-01")));

        assertThat(result).isEmpty();
    }

    @Test
    void copilotOrganizationUserTeamsOneDayReport_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        api().copilotOrganizationUserTeamsOneDayReport(
                        "org", CopilotCatalogFixtures.copilotOrganizationUserTeamsOneDayReportFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("day", "2026-01-01");
    }

    @Test
    void copilotOrganizationUserTeamsOneDayReport_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.copilotOrganizationUserTeamsOneDayReport("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void copilotOrganizationUserTeamsOneDayReport_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();
        final GitHubCopilotOrganizationUserTeamsOneDayReportFilter filter =
                GitHubCopilotOrganizationUserTeamsOneDayReportFilter.of(LocalDate.parse("2026-01-01"));

        final Throwable thrown = catchThrowable(() -> api.copilotOrganizationUserTeamsOneDayReport(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void copilotOrganizationUsersOneDayUsageMetrics_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotOrganizationUsersOneDayUsageMetrics(
                "org", GitHubCopilotOrganizationUsersOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void copilotOrganizationUsersOneDayUsageMetrics_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotOrganizationUsersOneDayUsageMetrics(
                "org", GitHubCopilotOrganizationUsersOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01"))));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void copilotOrganizationUsersOneDayUsageMetrics_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        final Optional<GitHubCopilotUsageMetrics1DayReport> result = api().copilotOrganizationUsersOneDayUsageMetrics(
                        "org",
                        GitHubCopilotOrganizationUsersOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01")));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CopilotCatalogFixtures.copilotUsageMetrics1DayReport());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/copilot/metrics/reports/users-1-day");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("day", "2026-01-01");
        });
    }

    @Test
    void copilotOrganizationUsersOneDayUsageMetrics_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().copilotOrganizationUsersOneDayUsageMetrics(
                        "org",
                        GitHubCopilotOrganizationUsersOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void copilotOrganizationUsersOneDayUsageMetrics_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitHubCopilotUsageMetrics1DayReport> result = api().copilotOrganizationUsersOneDayUsageMetrics(
                        "org",
                        GitHubCopilotOrganizationUsersOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01")));

        assertThat(result).isEmpty();
    }

    @Test
    void copilotOrganizationUsersOneDayUsageMetrics_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        api().copilotOrganizationUsersOneDayUsageMetrics(
                        "org", CopilotCatalogFixtures.copilotOrganizationUsersOneDayUsageMetricsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("day", "2026-01-01");
    }

    @Test
    void copilotOrganizationUsersOneDayUsageMetrics_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.copilotOrganizationUsersOneDayUsageMetrics("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void copilotOrganizationUsersOneDayUsageMetrics_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();
        final GitHubCopilotOrganizationUsersOneDayUsageMetricsFilter filter =
                GitHubCopilotOrganizationUsersOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01"));

        final Throwable thrown = catchThrowable(() -> api.copilotOrganizationUsersOneDayUsageMetrics(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void copilotOrganizationUsersUsageMetrics_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotOrganizationUsersUsageMetrics("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void copilotOrganizationUsersUsageMetrics_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotOrganizationUsersUsageMetrics("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void copilotOrganizationUsersUsageMetrics_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotUsageMetrics28DayReport.class,
                                "copilot-usage-metrics28-day-report.json")));

        final GitHubCopilotUsageMetrics28DayReport result = api().copilotOrganizationUsersUsageMetrics("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.copilotUsageMetrics28DayReport());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/copilot/metrics/reports/users-28-day/latest");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void copilotOrganizationUsersUsageMetrics_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().copilotOrganizationUsersUsageMetrics("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void copilotOrganizationUsersUsageMetrics_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.copilotOrganizationUsersUsageMetrics(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getUsageRecords_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getUsageRecords("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getUsageRecords_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUsageMetricsApi otherFlavor =
                new GitHubCopilotUsageMetricsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getUsageRecords("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getUsageRecords_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubGetUsageRecordsItem.class, "get-usage-records-item.json")
                                + "]"));

        final GitHubPage<GitHubGetUsageRecordsItem> page = api().getUsageRecords("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CopilotCatalogFixtures.getUsageRecordsItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/copilot/usage-records");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getUsageRecords_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubGetUsageRecordsItem.class, "get-usage-records-item.json")
                                + "]"));

        final GitHubPage<GitHubGetUsageRecordsItem> page =
                api().getUsageRecords("enterprise", CopilotCatalogFixtures.getUsageRecordsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CopilotCatalogFixtures.getUsageRecordsItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/copilot/usage-records");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("phrase", "phrase");
        });
    }

    @Test
    void getUsageRecords_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubGetUsageRecordsItem.class, "get-usage-records-item.json")
                                + "]"));

        final GitHubPage<GitHubGetUsageRecordsItem> page =
                api().getUsageRecords("enterprise", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CopilotCatalogFixtures.getUsageRecordsItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/copilot/usage-records");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void getUsageRecords_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubGetUsageRecordsItem.class, "get-usage-records-item.json")
                                + "]"));

        final GitHubPage<GitHubGetUsageRecordsItem> page = api().getUsageRecords(
                        "enterprise", CopilotCatalogFixtures.getUsageRecordsFilter(), GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CopilotCatalogFixtures.getUsageRecordsItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/copilot/usage-records");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("phrase", "phrase");
        });
    }

    @Test
    void getUsageRecords_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getUsageRecords("enterprise", (GitHubGetUsageRecordsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getUsageRecords_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getUsageRecords("enterprise", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getUsageRecords_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.getUsageRecords("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getUsageRecords_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotUsageMetricsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getUsageRecords(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
