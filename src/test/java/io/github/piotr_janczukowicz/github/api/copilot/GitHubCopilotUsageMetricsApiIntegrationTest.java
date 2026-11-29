package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubCopilotUsageMetricsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCopilotUsageMetricsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCopilotUsageMetricsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void copilotEnterpriseOneDayUsageMetrics_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/copilot/metrics/reports/enterprise-1-day",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        final GitHubCopilotUsageMetrics1DayReport result = call(api -> api.copilotEnterpriseOneDayUsageMetrics(
                "enterprise", GitHubCopilotEnterpriseOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.copilotUsageMetrics1DayReport());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/metrics/reports/enterprise-1-day");
        HTTP.verifyQueryParam(
                GET, "/enterprises/enterprise/copilot/metrics/reports/enterprise-1-day", "day", "2026-01-01");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/copilot/metrics/reports/enterprise-1-day");
    }

    @Test
    void copilotEnterpriseOneDayUsageMetrics_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/copilot/metrics/reports/enterprise-1-day",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotUsageMetricsApi, Object> request = api -> api.copilotEnterpriseOneDayUsageMetrics(
                "enterprise", GitHubCopilotEnterpriseOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01")));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/metrics/reports/enterprise-1-day");
    }

    @Test
    void copilotEnterpriseUsageMetrics_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/copilot/metrics/reports/enterprise-28-day/latest",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotUsageMetrics28DayReport.class, "copilot-usage-metrics28-day-report.json")));

        final GitHubCopilotUsageMetrics28DayReport result =
                call(api -> api.copilotEnterpriseUsageMetrics("enterprise"));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.copilotUsageMetrics28DayReport());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/metrics/reports/enterprise-28-day/latest");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/copilot/metrics/reports/enterprise-28-day/latest");
    }

    @Test
    void copilotEnterpriseUsageMetrics_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/copilot/metrics/reports/enterprise-28-day/latest",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotUsageMetricsApi, Object> request =
                api -> api.copilotEnterpriseUsageMetrics("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/metrics/reports/enterprise-28-day/latest");
    }

    @Test
    void copilotEnterpriseReposOneDayReport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/copilot/metrics/reports/repos-1-day",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        final Optional<GitHubCopilotUsageMetrics1DayReport> result = call(api -> api.copilotEnterpriseReposOneDayReport(
                "enterprise", GitHubCopilotEnterpriseReposOneDayReportFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(result).contains(CopilotCatalogFixtures.copilotUsageMetrics1DayReport());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/metrics/reports/repos-1-day");
        HTTP.verifyQueryParam(GET, "/enterprises/enterprise/copilot/metrics/reports/repos-1-day", "day", "2026-01-01");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/copilot/metrics/reports/repos-1-day");
    }

    @Test
    void copilotEnterpriseReposOneDayReport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/copilot/metrics/reports/repos-1-day", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotUsageMetricsApi, Object> request = api -> api.copilotEnterpriseReposOneDayReport(
                "enterprise", GitHubCopilotEnterpriseReposOneDayReportFilter.of(LocalDate.parse("2026-01-01")));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/metrics/reports/repos-1-day");
    }

    @Test
    void copilotEnterpriseReposOneDayReport_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/enterprises/enterprise/copilot/metrics/reports/repos-1-day", GitHubApiStubSupport.noContent());

        final Optional<GitHubCopilotUsageMetrics1DayReport> result = call(api -> api.copilotEnterpriseReposOneDayReport(
                "enterprise", GitHubCopilotEnterpriseReposOneDayReportFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/metrics/reports/repos-1-day");
        HTTP.verifyQueryParam(GET, "/enterprises/enterprise/copilot/metrics/reports/repos-1-day", "day", "2026-01-01");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/copilot/metrics/reports/repos-1-day");
    }

    @Test
    void copilotEnterpriseUserTeamsOneDayReport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/copilot/metrics/reports/user-teams-1-day",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        final GitHubCopilotUsageMetrics1DayReport result = call(api -> api.copilotEnterpriseUserTeamsOneDayReport(
                "enterprise", GitHubCopilotEnterpriseUserTeamsOneDayReportFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.copilotUsageMetrics1DayReport());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/metrics/reports/user-teams-1-day");
        HTTP.verifyQueryParam(
                GET, "/enterprises/enterprise/copilot/metrics/reports/user-teams-1-day", "day", "2026-01-01");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/copilot/metrics/reports/user-teams-1-day");
    }

    @Test
    void copilotEnterpriseUserTeamsOneDayReport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/copilot/metrics/reports/user-teams-1-day",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotUsageMetricsApi, Object> request =
                api -> api.copilotEnterpriseUserTeamsOneDayReport(
                        "enterprise",
                        GitHubCopilotEnterpriseUserTeamsOneDayReportFilter.of(LocalDate.parse("2026-01-01")));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/metrics/reports/user-teams-1-day");
    }

    @Test
    void copilotUsersOneDayUsageMetrics_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/copilot/metrics/reports/users-1-day",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        final GitHubCopilotUsageMetrics1DayReport result = call(api -> api.copilotUsersOneDayUsageMetrics(
                "enterprise", GitHubCopilotUsersOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.copilotUsageMetrics1DayReport());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/metrics/reports/users-1-day");
        HTTP.verifyQueryParam(GET, "/enterprises/enterprise/copilot/metrics/reports/users-1-day", "day", "2026-01-01");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/copilot/metrics/reports/users-1-day");
    }

    @Test
    void copilotUsersOneDayUsageMetrics_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/copilot/metrics/reports/users-1-day", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotUsageMetricsApi, Object> request = api -> api.copilotUsersOneDayUsageMetrics(
                "enterprise", GitHubCopilotUsersOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01")));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/metrics/reports/users-1-day");
    }

    @Test
    void copilotUsersUsageMetrics_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/copilot/metrics/reports/users-28-day/latest",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotUsageMetrics28DayReport.class, "copilot-usage-metrics28-day-report.json")));

        final GitHubCopilotUsageMetrics28DayReport result = call(api -> api.copilotUsersUsageMetrics("enterprise"));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.copilotUsageMetrics28DayReport());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/metrics/reports/users-28-day/latest");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/copilot/metrics/reports/users-28-day/latest");
    }

    @Test
    void copilotUsersUsageMetrics_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/copilot/metrics/reports/users-28-day/latest",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotUsageMetricsApi, Object> request =
                api -> api.copilotUsersUsageMetrics("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/metrics/reports/users-28-day/latest");
    }

    @Test
    void copilotOrganizationOneDayUsageMetrics_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/copilot/metrics/reports/organization-1-day",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        final Optional<GitHubCopilotUsageMetrics1DayReport> result =
                call(api -> api.copilotOrganizationOneDayUsageMetrics(
                        "org", GitHubCopilotOrganizationOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(result).contains(CopilotCatalogFixtures.copilotUsageMetrics1DayReport());
        HTTP.verifyRequested(GET, "/orgs/org/copilot/metrics/reports/organization-1-day");
        HTTP.verifyQueryParam(GET, "/orgs/org/copilot/metrics/reports/organization-1-day", "day", "2026-01-01");
        HTTP.verifyAbsentBody(GET, "/orgs/org/copilot/metrics/reports/organization-1-day");
    }

    @Test
    void copilotOrganizationOneDayUsageMetrics_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/copilot/metrics/reports/organization-1-day", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotUsageMetricsApi, Object> request =
                api -> api.copilotOrganizationOneDayUsageMetrics(
                        "org", GitHubCopilotOrganizationOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01")));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/copilot/metrics/reports/organization-1-day");
    }

    @Test
    void copilotOrganizationOneDayUsageMetrics_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/orgs/org/copilot/metrics/reports/organization-1-day", GitHubApiStubSupport.noContent());

        final Optional<GitHubCopilotUsageMetrics1DayReport> result =
                call(api -> api.copilotOrganizationOneDayUsageMetrics(
                        "org", GitHubCopilotOrganizationOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/copilot/metrics/reports/organization-1-day");
        HTTP.verifyQueryParam(GET, "/orgs/org/copilot/metrics/reports/organization-1-day", "day", "2026-01-01");
        HTTP.verifyAbsentBody(GET, "/orgs/org/copilot/metrics/reports/organization-1-day");
    }

    @Test
    void copilotOrganizationUsageMetrics_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/copilot/metrics/reports/organization-28-day/latest",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotUsageMetrics28DayReport.class, "copilot-usage-metrics28-day-report.json")));

        final GitHubCopilotUsageMetrics28DayReport result = call(api -> api.copilotOrganizationUsageMetrics("org"));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.copilotUsageMetrics28DayReport());
        HTTP.verifyRequested(GET, "/orgs/org/copilot/metrics/reports/organization-28-day/latest");
        HTTP.verifyAbsentBody(GET, "/orgs/org/copilot/metrics/reports/organization-28-day/latest");
    }

    @Test
    void copilotOrganizationUsageMetrics_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/copilot/metrics/reports/organization-28-day/latest", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotUsageMetricsApi, Object> request =
                api -> api.copilotOrganizationUsageMetrics("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/copilot/metrics/reports/organization-28-day/latest");
    }

    @Test
    void copilotOrganizationReposOneDayReport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/copilot/metrics/reports/repos-1-day",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        final Optional<GitHubCopilotUsageMetrics1DayReport> result =
                call(api -> api.copilotOrganizationReposOneDayReport(
                        "org", GitHubCopilotOrganizationReposOneDayReportFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(result).contains(CopilotCatalogFixtures.copilotUsageMetrics1DayReport());
        HTTP.verifyRequested(GET, "/orgs/org/copilot/metrics/reports/repos-1-day");
        HTTP.verifyQueryParam(GET, "/orgs/org/copilot/metrics/reports/repos-1-day", "day", "2026-01-01");
        HTTP.verifyAbsentBody(GET, "/orgs/org/copilot/metrics/reports/repos-1-day");
    }

    @Test
    void copilotOrganizationReposOneDayReport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/copilot/metrics/reports/repos-1-day", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotUsageMetricsApi, Object> request =
                api -> api.copilotOrganizationReposOneDayReport(
                        "org", GitHubCopilotOrganizationReposOneDayReportFilter.of(LocalDate.parse("2026-01-01")));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/copilot/metrics/reports/repos-1-day");
    }

    @Test
    void copilotOrganizationReposOneDayReport_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/orgs/org/copilot/metrics/reports/repos-1-day", GitHubApiStubSupport.noContent());

        final Optional<GitHubCopilotUsageMetrics1DayReport> result =
                call(api -> api.copilotOrganizationReposOneDayReport(
                        "org", GitHubCopilotOrganizationReposOneDayReportFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/copilot/metrics/reports/repos-1-day");
        HTTP.verifyQueryParam(GET, "/orgs/org/copilot/metrics/reports/repos-1-day", "day", "2026-01-01");
        HTTP.verifyAbsentBody(GET, "/orgs/org/copilot/metrics/reports/repos-1-day");
    }

    @Test
    void copilotOrganizationUserTeamsOneDayReport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/copilot/metrics/reports/user-teams-1-day",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        final Optional<GitHubCopilotUsageMetrics1DayReport> result =
                call(api -> api.copilotOrganizationUserTeamsOneDayReport(
                        "org", GitHubCopilotOrganizationUserTeamsOneDayReportFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(result).contains(CopilotCatalogFixtures.copilotUsageMetrics1DayReport());
        HTTP.verifyRequested(GET, "/orgs/org/copilot/metrics/reports/user-teams-1-day");
        HTTP.verifyQueryParam(GET, "/orgs/org/copilot/metrics/reports/user-teams-1-day", "day", "2026-01-01");
        HTTP.verifyAbsentBody(GET, "/orgs/org/copilot/metrics/reports/user-teams-1-day");
    }

    @Test
    void copilotOrganizationUserTeamsOneDayReport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/copilot/metrics/reports/user-teams-1-day", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotUsageMetricsApi, Object> request =
                api -> api.copilotOrganizationUserTeamsOneDayReport(
                        "org", GitHubCopilotOrganizationUserTeamsOneDayReportFilter.of(LocalDate.parse("2026-01-01")));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/copilot/metrics/reports/user-teams-1-day");
    }

    @Test
    void copilotOrganizationUserTeamsOneDayReport_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/orgs/org/copilot/metrics/reports/user-teams-1-day", GitHubApiStubSupport.noContent());

        final Optional<GitHubCopilotUsageMetrics1DayReport> result =
                call(api -> api.copilotOrganizationUserTeamsOneDayReport(
                        "org", GitHubCopilotOrganizationUserTeamsOneDayReportFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/copilot/metrics/reports/user-teams-1-day");
        HTTP.verifyQueryParam(GET, "/orgs/org/copilot/metrics/reports/user-teams-1-day", "day", "2026-01-01");
        HTTP.verifyAbsentBody(GET, "/orgs/org/copilot/metrics/reports/user-teams-1-day");
    }

    @Test
    void copilotOrganizationUsersOneDayUsageMetrics_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/copilot/metrics/reports/users-1-day",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotUsageMetrics1DayReport.class, "copilot-usage-metrics1-day-report.json")));

        final Optional<GitHubCopilotUsageMetrics1DayReport> result =
                call(api -> api.copilotOrganizationUsersOneDayUsageMetrics(
                        "org",
                        GitHubCopilotOrganizationUsersOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(result).contains(CopilotCatalogFixtures.copilotUsageMetrics1DayReport());
        HTTP.verifyRequested(GET, "/orgs/org/copilot/metrics/reports/users-1-day");
        HTTP.verifyQueryParam(GET, "/orgs/org/copilot/metrics/reports/users-1-day", "day", "2026-01-01");
        HTTP.verifyAbsentBody(GET, "/orgs/org/copilot/metrics/reports/users-1-day");
    }

    @Test
    void copilotOrganizationUsersOneDayUsageMetrics_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/copilot/metrics/reports/users-1-day", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotUsageMetricsApi, Object> request =
                api -> api.copilotOrganizationUsersOneDayUsageMetrics(
                        "org",
                        GitHubCopilotOrganizationUsersOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01")));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/copilot/metrics/reports/users-1-day");
    }

    @Test
    void copilotOrganizationUsersOneDayUsageMetrics_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/orgs/org/copilot/metrics/reports/users-1-day", GitHubApiStubSupport.noContent());

        final Optional<GitHubCopilotUsageMetrics1DayReport> result =
                call(api -> api.copilotOrganizationUsersOneDayUsageMetrics(
                        "org",
                        GitHubCopilotOrganizationUsersOneDayUsageMetricsFilter.of(LocalDate.parse("2026-01-01"))));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/copilot/metrics/reports/users-1-day");
        HTTP.verifyQueryParam(GET, "/orgs/org/copilot/metrics/reports/users-1-day", "day", "2026-01-01");
        HTTP.verifyAbsentBody(GET, "/orgs/org/copilot/metrics/reports/users-1-day");
    }

    @Test
    void copilotOrganizationUsersUsageMetrics_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/copilot/metrics/reports/users-28-day/latest",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotUsageMetrics28DayReport.class, "copilot-usage-metrics28-day-report.json")));

        final GitHubCopilotUsageMetrics28DayReport result =
                call(api -> api.copilotOrganizationUsersUsageMetrics("org"));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.copilotUsageMetrics28DayReport());
        HTTP.verifyRequested(GET, "/orgs/org/copilot/metrics/reports/users-28-day/latest");
        HTTP.verifyAbsentBody(GET, "/orgs/org/copilot/metrics/reports/users-28-day/latest");
    }

    @Test
    void copilotOrganizationUsersUsageMetrics_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/copilot/metrics/reports/users-28-day/latest", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotUsageMetricsApi, Object> request =
                api -> api.copilotOrganizationUsersUsageMetrics("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/copilot/metrics/reports/users-28-day/latest");
    }

    @Test
    void getUsageRecords_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/copilot/usage-records",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubGetUsageRecordsItem.class, "get-usage-records-item.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base + "/enterprises/enterprise/copilot/usage-records?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubGetUsageRecordsItem.class, "get-usage-records-item.json") + "]"));

        final List<GitHubGetUsageRecordsItem> items =
                call(api -> api.getUsageRecords("enterprise").all());

        assertThat(items)
                .containsExactly(
                        CopilotCatalogFixtures.getUsageRecordsItem(), CopilotCatalogFixtures.getUsageRecordsItem());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/usage-records", 2);
    }
}
