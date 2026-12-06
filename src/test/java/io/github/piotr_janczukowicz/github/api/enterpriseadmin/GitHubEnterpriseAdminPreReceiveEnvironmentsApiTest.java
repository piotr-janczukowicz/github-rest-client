package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseAdminPreReceiveEnvironmentsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubEnterpriseAdminPreReceiveEnvironmentsApi api() {
        return new GitHubEnterpriseAdminPreReceiveEnvironmentsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseAdminPreReceiveEnvironmentsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listPreReceiveEnvironments_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminPreReceiveEnvironmentsApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveEnvironmentsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::listPreReceiveEnvironments);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listPreReceiveEnvironments_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminPreReceiveEnvironmentsApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveEnvironmentsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::listPreReceiveEnvironments);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listPreReceiveEnvironments_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPreReceiveEnvironment.class, "pre-receive-environment.json")
                                + "]"));

        final GitHubPage<GitHubPreReceiveEnvironment> page = api().listPreReceiveEnvironments();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.preReceiveEnvironment());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /admin/pre-receive-environments");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPreReceiveEnvironments_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPreReceiveEnvironment.class, "pre-receive-environment.json")
                                + "]"));

        final GitHubPage<GitHubPreReceiveEnvironment> page =
                api().listPreReceiveEnvironments(EnterpriseAdminCatalogFixtures.listPreReceiveEnvironmentsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.preReceiveEnvironment());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /admin/pre-receive-environments");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("direction", "asc");
        });
    }

    @Test
    void listPreReceiveEnvironments_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPreReceiveEnvironment.class, "pre-receive-environment.json")
                                + "]"));

        final GitHubPage<GitHubPreReceiveEnvironment> page =
                api().listPreReceiveEnvironments(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.preReceiveEnvironment());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /admin/pre-receive-environments");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPreReceiveEnvironments_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPreReceiveEnvironment.class, "pre-receive-environment.json")
                                + "]"));

        final GitHubPage<GitHubPreReceiveEnvironment> page = api().listPreReceiveEnvironments(
                        EnterpriseAdminCatalogFixtures.listPreReceiveEnvironmentsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.preReceiveEnvironment());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /admin/pre-receive-environments");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("direction", "asc");
        });
    }

    @Test
    void listPreReceiveEnvironments_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubEnterpriseAdminPreReceiveEnvironmentsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listPreReceiveEnvironments((GitHubListPreReceiveEnvironmentsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPreReceiveEnvironments_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubEnterpriseAdminPreReceiveEnvironmentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPreReceiveEnvironments((GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPreReceiveEnvironments_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubEnterpriseAdminPreReceiveEnvironmentsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listPreReceiveEnvironments(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createPreReceiveEnvironment_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminPreReceiveEnvironmentsApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveEnvironmentsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createPreReceiveEnvironment(
                EnterpriseAdminCatalogFixtures.createPreReceiveEnvironmentPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createPreReceiveEnvironment_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminPreReceiveEnvironmentsApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveEnvironmentsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createPreReceiveEnvironment(
                EnterpriseAdminCatalogFixtures.createPreReceiveEnvironmentPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createPreReceiveEnvironment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubPreReceiveEnvironment.class, "pre-receive-environment.json")));

        final GitHubPreReceiveEnvironment result =
                api().createPreReceiveEnvironment(EnterpriseAdminCatalogFixtures.createPreReceiveEnvironmentPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.preReceiveEnvironment());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /admin/pre-receive-environments");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createPreReceiveEnvironment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().createPreReceiveEnvironment(EnterpriseAdminCatalogFixtures.createPreReceiveEnvironmentPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createPreReceiveEnvironment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminPreReceiveEnvironmentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createPreReceiveEnvironment(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPreReceiveEnvironment_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminPreReceiveEnvironmentsApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveEnvironmentsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getPreReceiveEnvironment(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getPreReceiveEnvironment_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminPreReceiveEnvironmentsApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveEnvironmentsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getPreReceiveEnvironment(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getPreReceiveEnvironment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubPreReceiveEnvironment.class, "pre-receive-environment.json")));

        final Optional<GitHubPreReceiveEnvironment> result = api().getPreReceiveEnvironment(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(EnterpriseAdminCatalogFixtures.preReceiveEnvironment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /admin/pre-receive-environments/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPreReceiveEnvironment_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubPreReceiveEnvironment> result = api().getPreReceiveEnvironment(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void updatePreReceiveEnvironment_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminPreReceiveEnvironmentsApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveEnvironmentsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updatePreReceiveEnvironment(
                3_000_000_000L, EnterpriseAdminCatalogFixtures.updatePreReceiveEnvironmentPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updatePreReceiveEnvironment_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminPreReceiveEnvironmentsApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveEnvironmentsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updatePreReceiveEnvironment(
                3_000_000_000L, EnterpriseAdminCatalogFixtures.updatePreReceiveEnvironmentPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updatePreReceiveEnvironment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubPreReceiveEnvironment.class, "pre-receive-environment.json")));

        final GitHubPreReceiveEnvironment result = api().updatePreReceiveEnvironment(
                        3_000_000_000L, EnterpriseAdminCatalogFixtures.updatePreReceiveEnvironmentPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.preReceiveEnvironment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /admin/pre-receive-environments/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updatePreReceiveEnvironment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updatePreReceiveEnvironment(
                        3_000_000_000L, EnterpriseAdminCatalogFixtures.updatePreReceiveEnvironmentPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updatePreReceiveEnvironment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminPreReceiveEnvironmentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updatePreReceiveEnvironment(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePreReceiveEnvironmentWithoutBody_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminPreReceiveEnvironmentsApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveEnvironmentsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updatePreReceiveEnvironment(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updatePreReceiveEnvironmentWithoutBody_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminPreReceiveEnvironmentsApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveEnvironmentsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updatePreReceiveEnvironment(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updatePreReceiveEnvironmentWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubPreReceiveEnvironment.class, "pre-receive-environment.json")));

        final GitHubPreReceiveEnvironment result = api().updatePreReceiveEnvironment(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.preReceiveEnvironment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /admin/pre-receive-environments/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updatePreReceiveEnvironmentWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updatePreReceiveEnvironment(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void deletePreReceiveEnvironment_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminPreReceiveEnvironmentsApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveEnvironmentsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deletePreReceiveEnvironment(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deletePreReceiveEnvironment_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminPreReceiveEnvironmentsApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveEnvironmentsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deletePreReceiveEnvironment(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deletePreReceiveEnvironment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deletePreReceiveEnvironment(3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /admin/pre-receive-environments/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deletePreReceiveEnvironment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deletePreReceiveEnvironment(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void startPreReceiveEnvironmentDownload_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminPreReceiveEnvironmentsApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveEnvironmentsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.startPreReceiveEnvironmentDownload(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void startPreReceiveEnvironmentDownload_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminPreReceiveEnvironmentsApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveEnvironmentsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.startPreReceiveEnvironmentDownload(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void startPreReceiveEnvironmentDownload_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubPreReceiveEnvironmentDownloadStatus.class,
                                "pre-receive-environment-download-status.json")));

        final GitHubPreReceiveEnvironmentDownloadStatus result =
                api().startPreReceiveEnvironmentDownload(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.preReceiveEnvironmentDownloadStatus());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /admin/pre-receive-environments/3000000000/downloads");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void startPreReceiveEnvironmentDownload_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().startPreReceiveEnvironmentDownload(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getDownloadStatusForPreReceiveEnvironment_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminPreReceiveEnvironmentsApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveEnvironmentsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getDownloadStatusForPreReceiveEnvironment(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getDownloadStatusForPreReceiveEnvironment_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminPreReceiveEnvironmentsApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveEnvironmentsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getDownloadStatusForPreReceiveEnvironment(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getDownloadStatusForPreReceiveEnvironment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubPreReceiveEnvironmentDownloadStatus.class,
                                "pre-receive-environment-download-status.json")));

        final Optional<GitHubPreReceiveEnvironmentDownloadStatus> result =
                api().getDownloadStatusForPreReceiveEnvironment(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(EnterpriseAdminCatalogFixtures.preReceiveEnvironmentDownloadStatus());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /admin/pre-receive-environments/3000000000/downloads/latest");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getDownloadStatusForPreReceiveEnvironment_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubPreReceiveEnvironmentDownloadStatus> result =
                api().getDownloadStatusForPreReceiveEnvironment(3_000_000_000L);

        assertThat(result).isEmpty();
    }
}
