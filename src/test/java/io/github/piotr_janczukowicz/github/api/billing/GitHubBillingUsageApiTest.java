package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubBillingUsageApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubBillingUsageApi api() {
        return new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubBillingUsageApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getGithubBillingAiCreditUsageReportOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubBillingAiCreditUsageReportOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getGithubBillingAiCreditUsageReportOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubBillingAiCreditUsageReportOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getGithubBillingAiCreditUsageReportOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBillingAiCreditUsageReportOrg.class, "billing-ai-credit-usage-report-org.json")));

        final GitHubBillingAiCreditUsageReportOrg result = api().getGithubBillingAiCreditUsageReportOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.billingAiCreditUsageReportOrg());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /organizations/org/settings/billing/ai_credit/usage");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGithubBillingAiCreditUsageReportOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getGithubBillingAiCreditUsageReportOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getGithubBillingAiCreditUsageReportOrg_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBillingAiCreditUsageReportOrg.class, "billing-ai-credit-usage-report-org.json")));

        api().getGithubBillingAiCreditUsageReportOrg(
                        "org", BillingCatalogFixtures.getGithubBillingAiCreditUsageReportOrgFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("year", "1");
    }

    @Test
    void getGithubBillingAiCreditUsageReportOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubBillingAiCreditUsageReportOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGithubBillingAiCreditUsageReportOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubBillingAiCreditUsageReportOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubBillingPremiumRequestUsageReportOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubBillingPremiumRequestUsageReportOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBillingPremiumRequestUsageReportOrg.class,
                                "billing-premium-request-usage-report-org.json")));

        final GitHubBillingPremiumRequestUsageReportOrg result =
                api().getGithubBillingPremiumRequestUsageReportOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.billingPremiumRequestUsageReportOrg());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /organizations/org/settings/billing/premium_request/usage");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getGithubBillingPremiumRequestUsageReportOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportOrg_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBillingPremiumRequestUsageReportOrg.class,
                                "billing-premium-request-usage-report-org.json")));

        api().getGithubBillingPremiumRequestUsageReportOrg(
                        "org", BillingCatalogFixtures.getGithubBillingPremiumRequestUsageReportOrgFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("year", "1");
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubBillingPremiumRequestUsageReportOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGithubBillingPremiumRequestUsageReportOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubBillingPremiumRequestUsageReportOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGithubBillingUsageReportOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubBillingUsageReportOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getGithubBillingUsageReportOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubBillingUsageReportOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getGithubBillingUsageReportOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubBillingUsageReport.class, "billing-usage-report.json")));

        final GitHubBillingUsageReport result = api().getGithubBillingUsageReportOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.billingUsageReport());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /organizations/org/settings/billing/usage");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGithubBillingUsageReportOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getGithubBillingUsageReportOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getGithubBillingUsageReportOrg_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubBillingUsageReport.class, "billing-usage-report.json")));

        api().getGithubBillingUsageReportOrg("org", BillingCatalogFixtures.getGithubBillingUsageReportOrgFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("year", "1");
    }

    @Test
    void getGithubBillingUsageReportOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubBillingUsageReportOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGithubBillingUsageReportOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubBillingUsageReportOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGithubBillingUsageSummaryReportOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubBillingUsageSummaryReportOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getGithubBillingUsageSummaryReportOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubBillingUsageSummaryReportOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getGithubBillingUsageSummaryReportOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBillingUsageSummaryReportOrg.class, "billing-usage-summary-report-org.json")));

        final GitHubBillingUsageSummaryReportOrg result = api().getGithubBillingUsageSummaryReportOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.billingUsageSummaryReportOrg());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /organizations/org/settings/billing/usage/summary");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGithubBillingUsageSummaryReportOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getGithubBillingUsageSummaryReportOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getGithubBillingUsageSummaryReportOrg_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBillingUsageSummaryReportOrg.class, "billing-usage-summary-report-org.json")));

        api().getGithubBillingUsageSummaryReportOrg(
                        "org", BillingCatalogFixtures.getGithubBillingUsageSummaryReportOrgFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("year", "1");
    }

    @Test
    void getGithubBillingUsageSummaryReportOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubBillingUsageSummaryReportOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGithubBillingUsageSummaryReportOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubBillingUsageSummaryReportOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGithubBillingAiCreditUsageReportUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubBillingAiCreditUsageReportUser("username"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getGithubBillingAiCreditUsageReportUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubBillingAiCreditUsageReportUser("username"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getGithubBillingAiCreditUsageReportUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBillingAiCreditUsageReportUser.class,
                                "billing-ai-credit-usage-report-user.json")));

        final GitHubBillingAiCreditUsageReportUser result = api().getGithubBillingAiCreditUsageReportUser("username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.billingAiCreditUsageReportUser());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/settings/billing/ai_credit/usage");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGithubBillingAiCreditUsageReportUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getGithubBillingAiCreditUsageReportUser("username"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getGithubBillingAiCreditUsageReportUser_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBillingAiCreditUsageReportUser.class,
                                "billing-ai-credit-usage-report-user.json")));

        api().getGithubBillingAiCreditUsageReportUser(
                        "username", BillingCatalogFixtures.getGithubBillingAiCreditUsageReportUserFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("year", "1");
    }

    @Test
    void getGithubBillingAiCreditUsageReportUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubBillingAiCreditUsageReportUser("username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGithubBillingAiCreditUsageReportUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubBillingAiCreditUsageReportUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getGithubBillingPremiumRequestUsageReportUser("username"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getGithubBillingPremiumRequestUsageReportUser("username"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBillingPremiumRequestUsageReportUser.class,
                                "billing-premium-request-usage-report-user.json")));

        final GitHubBillingPremiumRequestUsageReportUser result =
                api().getGithubBillingPremiumRequestUsageReportUser("username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.billingPremiumRequestUsageReportUser());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/settings/billing/premium_request/usage");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getGithubBillingPremiumRequestUsageReportUser("username"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportUser_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBillingPremiumRequestUsageReportUser.class,
                                "billing-premium-request-usage-report-user.json")));

        api().getGithubBillingPremiumRequestUsageReportUser(
                        "username", BillingCatalogFixtures.getGithubBillingPremiumRequestUsageReportUserFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("year", "1");
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getGithubBillingPremiumRequestUsageReportUser("username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGithubBillingPremiumRequestUsageReportUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubBillingPremiumRequestUsageReportUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGithubBillingUsageReportUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubBillingUsageReportUser("username"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getGithubBillingUsageReportUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubBillingUsageReportUser("username"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getGithubBillingUsageReportUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubBillingUsageReportUser.class, "billing-usage-report-user.json")));

        final GitHubBillingUsageReportUser result = api().getGithubBillingUsageReportUser("username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.billingUsageReportUser());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/settings/billing/usage");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGithubBillingUsageReportUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getGithubBillingUsageReportUser("username"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getGithubBillingUsageReportUser_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubBillingUsageReportUser.class, "billing-usage-report-user.json")));

        api().getGithubBillingUsageReportUser(
                        "username", BillingCatalogFixtures.getGithubBillingUsageReportUserFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("year", "1");
    }

    @Test
    void getGithubBillingUsageReportUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubBillingUsageReportUser("username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGithubBillingUsageReportUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubBillingUsageReportUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGithubBillingUsageSummaryReportUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubBillingUsageSummaryReportUser("username"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getGithubBillingUsageSummaryReportUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubBillingUsageSummaryReportUser("username"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getGithubBillingUsageSummaryReportUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBillingUsageSummaryReportUser.class, "billing-usage-summary-report-user.json")));

        final GitHubBillingUsageSummaryReportUser result = api().getGithubBillingUsageSummaryReportUser("username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.billingUsageSummaryReportUser());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/settings/billing/usage/summary");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGithubBillingUsageSummaryReportUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getGithubBillingUsageSummaryReportUser("username"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getGithubBillingUsageSummaryReportUser_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBillingUsageSummaryReportUser.class, "billing-usage-summary-report-user.json")));

        api().getGithubBillingUsageSummaryReportUser(
                        "username", BillingCatalogFixtures.getGithubBillingUsageSummaryReportUserFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("year", "1");
    }

    @Test
    void getGithubBillingUsageSummaryReportUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubBillingUsageSummaryReportUser("username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGithubBillingUsageSummaryReportUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubBillingUsageSummaryReportUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGithubBillingAiCreditUsageReportGhe_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubBillingAiCreditUsageReportGhe("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getGithubBillingAiCreditUsageReportGhe_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubBillingAiCreditUsageReportGhe("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getGithubBillingAiCreditUsageReportGhe_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBillingAiCreditUsageReportGhe.class, "billing-ai-credit-usage-report-ghe.json")));

        final GitHubBillingAiCreditUsageReportGhe result = api().getGithubBillingAiCreditUsageReportGhe("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.billingAiCreditUsageReportGhe());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/settings/billing/ai_credit/usage");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGithubBillingAiCreditUsageReportGhe_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getGithubBillingAiCreditUsageReportGhe("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getGithubBillingAiCreditUsageReportGhe_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBillingAiCreditUsageReportGhe.class, "billing-ai-credit-usage-report-ghe.json")));

        api().getGithubBillingAiCreditUsageReportGhe(
                        "enterprise", BillingCatalogFixtures.getGithubBillingAiCreditUsageReportGheFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("year", "1");
    }

    @Test
    void getGithubBillingAiCreditUsageReportGhe_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubBillingAiCreditUsageReportGhe("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGithubBillingAiCreditUsageReportGhe_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubBillingAiCreditUsageReportGhe(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportGhe_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getGithubBillingPremiumRequestUsageReportGhe("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportGhe_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getGithubBillingPremiumRequestUsageReportGhe("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportGhe_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBillingPremiumRequestUsageReportGhe.class,
                                "billing-premium-request-usage-report-ghe.json")));

        final GitHubBillingPremiumRequestUsageReportGhe result =
                api().getGithubBillingPremiumRequestUsageReportGhe("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.billingPremiumRequestUsageReportGhe());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/settings/billing/premium_request/usage");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportGhe_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getGithubBillingPremiumRequestUsageReportGhe("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportGhe_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBillingPremiumRequestUsageReportGhe.class,
                                "billing-premium-request-usage-report-ghe.json")));

        api().getGithubBillingPremiumRequestUsageReportGhe(
                        "enterprise", BillingCatalogFixtures.getGithubBillingPremiumRequestUsageReportGheFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("year", "1");
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportGhe_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getGithubBillingPremiumRequestUsageReportGhe("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGithubBillingPremiumRequestUsageReportGhe_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubBillingPremiumRequestUsageReportGhe(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGithubBillingUsageReportGhe_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubBillingUsageReportGhe("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getGithubBillingUsageReportGhe_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubBillingUsageReportGhe("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getGithubBillingUsageReportGhe_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubBillingUsageReport.class, "billing-usage-report.json")));

        final GitHubBillingUsageReport result = api().getGithubBillingUsageReportGhe("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.billingUsageReport());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/settings/billing/usage");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGithubBillingUsageReportGhe_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getGithubBillingUsageReportGhe("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getGithubBillingUsageReportGhe_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubBillingUsageReport.class, "billing-usage-report.json")));

        api().getGithubBillingUsageReportGhe(
                        "enterprise", BillingCatalogFixtures.getGithubBillingUsageReportGheFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("year", "1");
    }

    @Test
    void getGithubBillingUsageReportGhe_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubBillingUsageReportGhe("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGithubBillingUsageReportGhe_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubBillingUsageReportGhe(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGithubBillingUsageSummaryReportGhe_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubBillingUsageSummaryReportGhe("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getGithubBillingUsageSummaryReportGhe_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingUsageApi otherFlavor =
                new GitHubBillingUsageApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubBillingUsageSummaryReportGhe("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getGithubBillingUsageSummaryReportGhe_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBillingUsageSummaryReportGhe.class, "billing-usage-summary-report-ghe.json")));

        final GitHubBillingUsageSummaryReportGhe result = api().getGithubBillingUsageSummaryReportGhe("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.billingUsageSummaryReportGhe());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/settings/billing/usage/summary");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGithubBillingUsageSummaryReportGhe_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getGithubBillingUsageSummaryReportGhe("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getGithubBillingUsageSummaryReportGhe_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBillingUsageSummaryReportGhe.class, "billing-usage-summary-report-ghe.json")));

        api().getGithubBillingUsageSummaryReportGhe(
                        "enterprise", BillingCatalogFixtures.getGithubBillingUsageSummaryReportGheFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("year", "1");
    }

    @Test
    void getGithubBillingUsageSummaryReportGhe_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubBillingUsageSummaryReportGhe("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGithubBillingUsageSummaryReportGhe_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubBillingUsageApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubBillingUsageSummaryReportGhe(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
