package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubBillingUsageReportsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubBillingUsageReportsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubBillingUsageReportsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listUsageReportExports_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/settings/billing/reports",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubUsageReportExportList.class, "usage-report-export-list.json")));

        final GitHubUsageReportExportList result = call(api -> api.listUsageReportExports("enterprise"));

        assertThat(result).isEqualTo(BillingCatalogFixtures.usageReportExportList());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/reports");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/settings/billing/reports");
    }

    @Test
    void listUsageReportExports_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/settings/billing/reports", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingUsageReportsApi, Object> request =
                api -> api.listUsageReportExports("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/reports");
    }

    @Test
    void createUsageReportExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/settings/billing/reports",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubUsageReportExport.class, "usage-report-export.json")));

        final GitHubUsageReportExport result = call(api ->
                api.createUsageReportExport("enterprise", BillingCatalogFixtures.createUsageReportExportPayload()));

        assertThat(result).isEqualTo(BillingCatalogFixtures.usageReportExport());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/settings/billing/reports");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/settings/billing/reports",
                GitHubApiStubSupport.json(BillingCatalogFixtures.createUsageReportExportPayload()));
        HTTP.verifyHeader(POST, "/enterprises/enterprise/settings/billing/reports", "Content-Type", "application/json");
    }

    @Test
    void createUsageReportExport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/settings/billing/reports", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingUsageReportsApi, Object> request = api ->
                api.createUsageReportExport("enterprise", BillingCatalogFixtures.createUsageReportExportPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/settings/billing/reports");
    }

    @Test
    void getUsageReportExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/settings/billing/reports/report_id",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubUsageReportExport.class, "usage-report-export.json")));

        final Optional<GitHubUsageReportExport> result =
                call(api -> api.getUsageReportExport("enterprise", "report_id"));

        assertThat(result).contains(BillingCatalogFixtures.usageReportExport());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/reports/report_id");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/settings/billing/reports/report_id");
    }

    @Test
    void getUsageReportExport_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/enterprises/enterprise/settings/billing/reports/report_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubUsageReportExport> result =
                call(api -> api.getUsageReportExport("enterprise", "report_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/reports/report_id");
    }
}
