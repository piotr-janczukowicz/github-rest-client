package io.github.piotr_janczukowicz.github.api.billing;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubBillingUsageApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubBillingUsageApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubBillingUsageApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getGithubBillingAiCreditUsageReportOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/organizations/org/settings/billing/ai_credit/usage",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubBillingAiCreditUsageReportOrg.class, "billing-ai-credit-usage-report-org.json")));

        final GitHubBillingAiCreditUsageReportOrg result =
                call(api -> api.getGithubBillingAiCreditUsageReportOrg("org"));

        assertThat(result).isEqualTo(BillingCatalogFixtures.billingAiCreditUsageReportOrg());
        HTTP.verifyRequested(GET, "/organizations/org/settings/billing/ai_credit/usage");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/ai_credit/usage", "year");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/ai_credit/usage", "month");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/ai_credit/usage", "day");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/ai_credit/usage", "user");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/ai_credit/usage", "model");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/ai_credit/usage", "product");
        HTTP.verifyAbsentBody(GET, "/organizations/org/settings/billing/ai_credit/usage");
    }

    @Test
    void getGithubBillingAiCreditUsageReportOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/organizations/org/settings/billing/ai_credit/usage", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingUsageApi, Object> request =
                api -> api.getGithubBillingAiCreditUsageReportOrg("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/organizations/org/settings/billing/ai_credit/usage");
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/organizations/org/settings/billing/premium_request/usage",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubBillingPremiumRequestUsageReportOrg.class,
                        "billing-premium-request-usage-report-org.json")));

        final GitHubBillingPremiumRequestUsageReportOrg result =
                call(api -> api.getGithubBillingPremiumRequestUsageReportOrg("org"));

        assertThat(result).isEqualTo(BillingCatalogFixtures.billingPremiumRequestUsageReportOrg());
        HTTP.verifyRequested(GET, "/organizations/org/settings/billing/premium_request/usage");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/premium_request/usage", "year");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/premium_request/usage", "month");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/premium_request/usage", "day");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/premium_request/usage", "user");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/premium_request/usage", "model");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/premium_request/usage", "product");
        HTTP.verifyAbsentBody(GET, "/organizations/org/settings/billing/premium_request/usage");
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/organizations/org/settings/billing/premium_request/usage", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingUsageApi, Object> request =
                api -> api.getGithubBillingPremiumRequestUsageReportOrg("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/organizations/org/settings/billing/premium_request/usage");
    }

    @Test
    void getGithubBillingUsageReportOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/organizations/org/settings/billing/usage",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubBillingUsageReport.class, "billing-usage-report.json")));

        final GitHubBillingUsageReport result = call(api -> api.getGithubBillingUsageReportOrg("org"));

        assertThat(result).isEqualTo(BillingCatalogFixtures.billingUsageReport());
        HTTP.verifyRequested(GET, "/organizations/org/settings/billing/usage");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/usage", "year");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/usage", "month");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/usage", "day");
        HTTP.verifyAbsentBody(GET, "/organizations/org/settings/billing/usage");
    }

    @Test
    void getGithubBillingUsageReportOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/organizations/org/settings/billing/usage", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingUsageApi, Object> request = api -> api.getGithubBillingUsageReportOrg("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/organizations/org/settings/billing/usage");
    }

    @Test
    void getGithubBillingUsageSummaryReportOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/organizations/org/settings/billing/usage/summary",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubBillingUsageSummaryReportOrg.class, "billing-usage-summary-report-org.json")));

        final GitHubBillingUsageSummaryReportOrg result = call(api -> api.getGithubBillingUsageSummaryReportOrg("org"));

        assertThat(result).isEqualTo(BillingCatalogFixtures.billingUsageSummaryReportOrg());
        HTTP.verifyRequested(GET, "/organizations/org/settings/billing/usage/summary");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/usage/summary", "year");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/usage/summary", "month");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/usage/summary", "day");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/usage/summary", "repository");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/usage/summary", "product");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/usage/summary", "sku");
        HTTP.verifyAbsentBody(GET, "/organizations/org/settings/billing/usage/summary");
    }

    @Test
    void getGithubBillingUsageSummaryReportOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/organizations/org/settings/billing/usage/summary", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingUsageApi, Object> request =
                api -> api.getGithubBillingUsageSummaryReportOrg("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/organizations/org/settings/billing/usage/summary");
    }

    @Test
    void getGithubBillingAiCreditUsageReportUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/users/username/settings/billing/ai_credit/usage",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubBillingAiCreditUsageReportUser.class, "billing-ai-credit-usage-report-user.json")));

        final GitHubBillingAiCreditUsageReportUser result =
                call(api -> api.getGithubBillingAiCreditUsageReportUser("username"));

        assertThat(result).isEqualTo(BillingCatalogFixtures.billingAiCreditUsageReportUser());
        HTTP.verifyRequested(GET, "/users/username/settings/billing/ai_credit/usage");
        HTTP.verifyNoQueryParam(GET, "/users/username/settings/billing/ai_credit/usage", "year");
        HTTP.verifyNoQueryParam(GET, "/users/username/settings/billing/ai_credit/usage", "month");
        HTTP.verifyNoQueryParam(GET, "/users/username/settings/billing/ai_credit/usage", "day");
        HTTP.verifyNoQueryParam(GET, "/users/username/settings/billing/ai_credit/usage", "model");
        HTTP.verifyNoQueryParam(GET, "/users/username/settings/billing/ai_credit/usage", "product");
        HTTP.verifyAbsentBody(GET, "/users/username/settings/billing/ai_credit/usage");
    }

    @Test
    void getGithubBillingAiCreditUsageReportUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/users/username/settings/billing/ai_credit/usage", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingUsageApi, Object> request =
                api -> api.getGithubBillingAiCreditUsageReportUser("username");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/users/username/settings/billing/ai_credit/usage");
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/users/username/settings/billing/premium_request/usage",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubBillingPremiumRequestUsageReportUser.class,
                        "billing-premium-request-usage-report-user.json")));

        final GitHubBillingPremiumRequestUsageReportUser result =
                call(api -> api.getGithubBillingPremiumRequestUsageReportUser("username"));

        assertThat(result).isEqualTo(BillingCatalogFixtures.billingPremiumRequestUsageReportUser());
        HTTP.verifyRequested(GET, "/users/username/settings/billing/premium_request/usage");
        HTTP.verifyNoQueryParam(GET, "/users/username/settings/billing/premium_request/usage", "year");
        HTTP.verifyNoQueryParam(GET, "/users/username/settings/billing/premium_request/usage", "month");
        HTTP.verifyNoQueryParam(GET, "/users/username/settings/billing/premium_request/usage", "day");
        HTTP.verifyNoQueryParam(GET, "/users/username/settings/billing/premium_request/usage", "model");
        HTTP.verifyNoQueryParam(GET, "/users/username/settings/billing/premium_request/usage", "product");
        HTTP.verifyAbsentBody(GET, "/users/username/settings/billing/premium_request/usage");
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/users/username/settings/billing/premium_request/usage", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingUsageApi, Object> request =
                api -> api.getGithubBillingPremiumRequestUsageReportUser("username");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/users/username/settings/billing/premium_request/usage");
    }

    @Test
    void getGithubBillingUsageReportUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/users/username/settings/billing/usage",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubBillingUsageReportUser.class, "billing-usage-report-user.json")));

        final GitHubBillingUsageReportUser result = call(api -> api.getGithubBillingUsageReportUser("username"));

        assertThat(result).isEqualTo(BillingCatalogFixtures.billingUsageReportUser());
        HTTP.verifyRequested(GET, "/users/username/settings/billing/usage");
        HTTP.verifyNoQueryParam(GET, "/users/username/settings/billing/usage", "year");
        HTTP.verifyNoQueryParam(GET, "/users/username/settings/billing/usage", "month");
        HTTP.verifyNoQueryParam(GET, "/users/username/settings/billing/usage", "day");
        HTTP.verifyAbsentBody(GET, "/users/username/settings/billing/usage");
    }

    @Test
    void getGithubBillingUsageReportUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/users/username/settings/billing/usage", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingUsageApi, Object> request =
                api -> api.getGithubBillingUsageReportUser("username");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/users/username/settings/billing/usage");
    }

    @Test
    void getGithubBillingUsageSummaryReportUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/users/username/settings/billing/usage/summary",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubBillingUsageSummaryReportUser.class, "billing-usage-summary-report-user.json")));

        final GitHubBillingUsageSummaryReportUser result =
                call(api -> api.getGithubBillingUsageSummaryReportUser("username"));

        assertThat(result).isEqualTo(BillingCatalogFixtures.billingUsageSummaryReportUser());
        HTTP.verifyRequested(GET, "/users/username/settings/billing/usage/summary");
        HTTP.verifyNoQueryParam(GET, "/users/username/settings/billing/usage/summary", "year");
        HTTP.verifyNoQueryParam(GET, "/users/username/settings/billing/usage/summary", "month");
        HTTP.verifyNoQueryParam(GET, "/users/username/settings/billing/usage/summary", "day");
        HTTP.verifyNoQueryParam(GET, "/users/username/settings/billing/usage/summary", "repository");
        HTTP.verifyNoQueryParam(GET, "/users/username/settings/billing/usage/summary", "product");
        HTTP.verifyNoQueryParam(GET, "/users/username/settings/billing/usage/summary", "sku");
        HTTP.verifyAbsentBody(GET, "/users/username/settings/billing/usage/summary");
    }

    @Test
    void getGithubBillingUsageSummaryReportUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/users/username/settings/billing/usage/summary", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingUsageApi, Object> request =
                api -> api.getGithubBillingUsageSummaryReportUser("username");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/users/username/settings/billing/usage/summary");
    }

    @Test
    void getGithubBillingAiCreditUsageReportGhe_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/settings/billing/ai_credit/usage",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubBillingAiCreditUsageReportGhe.class, "billing-ai-credit-usage-report-ghe.json")));

        final GitHubBillingAiCreditUsageReportGhe result =
                call(api -> api.getGithubBillingAiCreditUsageReportGhe("enterprise"));

        assertThat(result).isEqualTo(BillingCatalogFixtures.billingAiCreditUsageReportGhe());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/ai_credit/usage");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/ai_credit/usage", "year");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/ai_credit/usage", "month");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/ai_credit/usage", "day");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/ai_credit/usage", "organization");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/ai_credit/usage", "user");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/ai_credit/usage", "model");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/ai_credit/usage", "product");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/ai_credit/usage", "cost_center_id");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/settings/billing/ai_credit/usage");
    }

    @Test
    void getGithubBillingAiCreditUsageReportGhe_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/settings/billing/ai_credit/usage", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingUsageApi, Object> request =
                api -> api.getGithubBillingAiCreditUsageReportGhe("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/ai_credit/usage");
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportGhe_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/settings/billing/premium_request/usage",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubBillingPremiumRequestUsageReportGhe.class,
                        "billing-premium-request-usage-report-ghe.json")));

        final GitHubBillingPremiumRequestUsageReportGhe result =
                call(api -> api.getGithubBillingPremiumRequestUsageReportGhe("enterprise"));

        assertThat(result).isEqualTo(BillingCatalogFixtures.billingPremiumRequestUsageReportGhe());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/premium_request/usage");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/premium_request/usage", "year");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/premium_request/usage", "month");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/premium_request/usage", "day");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/premium_request/usage", "organization");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/premium_request/usage", "user");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/premium_request/usage", "model");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/premium_request/usage", "product");
        HTTP.verifyNoQueryParam(
                GET, "/enterprises/enterprise/settings/billing/premium_request/usage", "cost_center_id");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/settings/billing/premium_request/usage");
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportGhe_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET, "/enterprises/enterprise/settings/billing/premium_request/usage", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingUsageApi, Object> request =
                api -> api.getGithubBillingPremiumRequestUsageReportGhe("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/premium_request/usage");
    }

    @Test
    void getGithubBillingUsageReportGhe_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/settings/billing/usage",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubBillingUsageReport.class, "billing-usage-report.json")));

        final GitHubBillingUsageReport result = call(api -> api.getGithubBillingUsageReportGhe("enterprise"));

        assertThat(result).isEqualTo(BillingCatalogFixtures.billingUsageReport());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/usage");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/usage", "year");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/usage", "month");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/usage", "day");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/usage", "cost_center_id");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/settings/billing/usage");
    }

    @Test
    void getGithubBillingUsageReportGhe_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/settings/billing/usage", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingUsageApi, Object> request =
                api -> api.getGithubBillingUsageReportGhe("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/usage");
    }

    @Test
    void getGithubBillingUsageSummaryReportGhe_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/settings/billing/usage/summary",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubBillingUsageSummaryReportGhe.class, "billing-usage-summary-report-ghe.json")));

        final GitHubBillingUsageSummaryReportGhe result =
                call(api -> api.getGithubBillingUsageSummaryReportGhe("enterprise"));

        assertThat(result).isEqualTo(BillingCatalogFixtures.billingUsageSummaryReportGhe());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/usage/summary");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/usage/summary", "year");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/usage/summary", "month");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/usage/summary", "day");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/usage/summary", "organization");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/usage/summary", "repository");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/usage/summary", "product");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/usage/summary", "sku");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/usage/summary", "cost_center_id");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/settings/billing/usage/summary");
    }

    @Test
    void getGithubBillingUsageSummaryReportGhe_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/settings/billing/usage/summary", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingUsageApi, Object> request =
                api -> api.getGithubBillingUsageSummaryReportGhe("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/usage/summary");
    }
}
