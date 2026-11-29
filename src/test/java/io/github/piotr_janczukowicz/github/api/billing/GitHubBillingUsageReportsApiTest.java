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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubBillingUsageReportsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubBillingUsageReportsApi api() {
        return new GitHubBillingUsageReportsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubBillingUsageReportsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listUsageReportExports_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingUsageReportsApi otherFlavor =
                new GitHubBillingUsageReportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listUsageReportExports("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listUsageReportExports_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingUsageReportsApi otherFlavor =
                new GitHubBillingUsageReportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listUsageReportExports("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listUsageReportExports_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubUsageReportExportList.class, "usage-report-export-list.json")));

        final GitHubUsageReportExportList result = api().listUsageReportExports("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.usageReportExportList());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/settings/billing/reports");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listUsageReportExports_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().listUsageReportExports("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listUsageReportExports_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingUsageReportsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listUsageReportExports(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createUsageReportExport_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingUsageReportsApi otherFlavor =
                new GitHubBillingUsageReportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createUsageReportExport(
                "enterprise", BillingCatalogFixtures.createUsageReportExportPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createUsageReportExport_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingUsageReportsApi otherFlavor =
                new GitHubBillingUsageReportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createUsageReportExport(
                "enterprise", BillingCatalogFixtures.createUsageReportExportPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createUsageReportExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubUsageReportExport.class, "usage-report-export.json")));

        final GitHubUsageReportExport result =
                api().createUsageReportExport("enterprise", BillingCatalogFixtures.createUsageReportExportPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.usageReportExport());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/settings/billing/reports");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"report_type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createUsageReportExport_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().createUsageReportExport("enterprise", BillingCatalogFixtures.createUsageReportExportPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createUsageReportExport_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBillingUsageReportsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createUsageReportExport("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createUsageReportExport_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingUsageReportsApi api = api();
        final GitHubCreateUsageReportExportPayload payload = BillingCatalogFixtures.createUsageReportExportPayload();

        final Throwable thrown = catchThrowable(() -> api.createUsageReportExport(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getUsageReportExport_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingUsageReportsApi otherFlavor =
                new GitHubBillingUsageReportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getUsageReportExport("enterprise", "report_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getUsageReportExport_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingUsageReportsApi otherFlavor =
                new GitHubBillingUsageReportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getUsageReportExport("enterprise", "report_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getUsageReportExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubUsageReportExport.class, "usage-report-export.json")));

        final Optional<GitHubUsageReportExport> result = api().getUsageReportExport("enterprise", "report_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(BillingCatalogFixtures.usageReportExport());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/settings/billing/reports/report_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getUsageReportExport_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubUsageReportExport> result = api().getUsageReportExport("enterprise", "report_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getUsageReportExport_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingUsageReportsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getUsageReportExport(value, "report_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
