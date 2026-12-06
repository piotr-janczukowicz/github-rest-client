package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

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
import java.net.URI;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubEnterpriseAdminTokenInventoryApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubEnterpriseAdminTokenInventoryApi api() {
        return new GitHubEnterpriseAdminTokenInventoryApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseAdminTokenInventoryApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listEnterpriseTokenInventory_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminTokenInventoryApi otherFlavor =
                new GitHubEnterpriseAdminTokenInventoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listEnterpriseTokenInventory("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listEnterpriseTokenInventory_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminTokenInventoryApi otherFlavor =
                new GitHubEnterpriseAdminTokenInventoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listEnterpriseTokenInventory("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listEnterpriseTokenInventory_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubEnterpriseTokenInventoryItem.class,
                                        "enterprise-token-inventory-item.json")
                                + "]"));

        final GitHubPage<GitHubEnterpriseTokenInventoryItem> page = api().listEnterpriseTokenInventory("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryItem());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /enterprises/enterprise/credentials");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listEnterpriseTokenInventory_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubEnterpriseTokenInventoryItem.class,
                                        "enterprise-token-inventory-item.json")
                                + "]"));

        final GitHubPage<GitHubEnterpriseTokenInventoryItem> page = api().listEnterpriseTokenInventory(
                        "enterprise", EnterpriseAdminCatalogFixtures.listEnterpriseTokenInventoryFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryItem());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /enterprises/enterprise/credentials");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("token_types", "token_types");
        });
    }

    @Test
    void listEnterpriseTokenInventory_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubEnterpriseTokenInventoryItem.class,
                                        "enterprise-token-inventory-item.json")
                                + "]"));

        final GitHubPage<GitHubEnterpriseTokenInventoryItem> page =
                api().listEnterpriseTokenInventory("enterprise", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryItem());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /enterprises/enterprise/credentials");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listEnterpriseTokenInventory_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubEnterpriseTokenInventoryItem.class,
                                        "enterprise-token-inventory-item.json")
                                + "]"));

        final GitHubPage<GitHubEnterpriseTokenInventoryItem> page = api().listEnterpriseTokenInventory(
                        "enterprise",
                        EnterpriseAdminCatalogFixtures.listEnterpriseTokenInventoryFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryItem());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /enterprises/enterprise/credentials");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("token_types", "token_types");
        });
    }

    @Test
    void listEnterpriseTokenInventory_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubEnterpriseAdminTokenInventoryApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listEnterpriseTokenInventory("enterprise", (GitHubListEnterpriseTokenInventoryFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEnterpriseTokenInventory_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubEnterpriseAdminTokenInventoryApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listEnterpriseTokenInventory("enterprise", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEnterpriseTokenInventory_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubEnterpriseAdminTokenInventoryApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listEnterpriseTokenInventory("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listEnterpriseTokenInventory_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminTokenInventoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listEnterpriseTokenInventory(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createEnterpriseTokenInventoryExport_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminTokenInventoryApi otherFlavor =
                new GitHubEnterpriseAdminTokenInventoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createEnterpriseTokenInventoryExport(
                "enterprise", EnterpriseAdminCatalogFixtures.createEnterpriseTokenInventoryExportPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createEnterpriseTokenInventoryExport_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminTokenInventoryApi otherFlavor =
                new GitHubEnterpriseAdminTokenInventoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createEnterpriseTokenInventoryExport(
                "enterprise", EnterpriseAdminCatalogFixtures.createEnterpriseTokenInventoryExportPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createEnterpriseTokenInventoryExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubEnterpriseTokenInventoryExport.class, "enterprise-token-inventory-export.json")));

        final GitHubEnterpriseTokenInventoryExport result = api().createEnterpriseTokenInventoryExport(
                        "enterprise", EnterpriseAdminCatalogFixtures.createEnterpriseTokenInventoryExportPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryExport());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/credentials/exports");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"token_types\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createEnterpriseTokenInventoryExport_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createEnterpriseTokenInventoryExport(
                        "enterprise", EnterpriseAdminCatalogFixtures.createEnterpriseTokenInventoryExportPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createEnterpriseTokenInventoryExport_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminTokenInventoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createEnterpriseTokenInventoryExport("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createEnterpriseTokenInventoryExport_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminTokenInventoryApi api = api();
        final GitHubCreateEnterpriseTokenInventoryExportPayload payload =
                EnterpriseAdminCatalogFixtures.createEnterpriseTokenInventoryExportPayload();

        final Throwable thrown = catchThrowable(() -> api.createEnterpriseTokenInventoryExport(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createEnterpriseTokenInventoryExportWithoutBody_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminTokenInventoryApi otherFlavor =
                new GitHubEnterpriseAdminTokenInventoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createEnterpriseTokenInventoryExport("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createEnterpriseTokenInventoryExportWithoutBody_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminTokenInventoryApi otherFlavor =
                new GitHubEnterpriseAdminTokenInventoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createEnterpriseTokenInventoryExport("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createEnterpriseTokenInventoryExportWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubEnterpriseTokenInventoryExport.class, "enterprise-token-inventory-export.json")));

        final GitHubEnterpriseTokenInventoryExport result = api().createEnterpriseTokenInventoryExport("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryExport());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/credentials/exports");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createEnterpriseTokenInventoryExportWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createEnterpriseTokenInventoryExport("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createEnterpriseTokenInventoryExportWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminTokenInventoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createEnterpriseTokenInventoryExport(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getEnterpriseTokenInventoryExport_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminTokenInventoryApi otherFlavor =
                new GitHubEnterpriseAdminTokenInventoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getEnterpriseTokenInventoryExport("enterprise", "export_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getEnterpriseTokenInventoryExport_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminTokenInventoryApi otherFlavor =
                new GitHubEnterpriseAdminTokenInventoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getEnterpriseTokenInventoryExport("enterprise", "export_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getEnterpriseTokenInventoryExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubEnterpriseTokenInventoryExport.class, "enterprise-token-inventory-export.json")));

        final Optional<GitHubEnterpriseTokenInventoryExport> result =
                api().getEnterpriseTokenInventoryExport("enterprise", "export_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryExport());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/credentials/exports/export_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getEnterpriseTokenInventoryExport_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubEnterpriseTokenInventoryExport> result =
                api().getEnterpriseTokenInventoryExport("enterprise", "export_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getEnterpriseTokenInventoryExport_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminTokenInventoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getEnterpriseTokenInventoryExport(value, "export_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getEnterpriseTokenInventoryExportLocation_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminTokenInventoryApi otherFlavor =
                new GitHubEnterpriseAdminTokenInventoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getEnterpriseTokenInventoryExportLocation("enterprise", "export_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getEnterpriseTokenInventoryExportLocation_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminTokenInventoryApi otherFlavor =
                new GitHubEnterpriseAdminTokenInventoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getEnterpriseTokenInventoryExportLocation("enterprise", "export_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getEnterpriseTokenInventoryExportLocation_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(302, null, "Location", "https://github.example.test/files/1"));

        final Optional<URI> location = api().getEnterpriseTokenInventoryExportLocation("enterprise", "export_id");

        assertThat(location.map(URI::toString)).contains("https://github.example.test/files/1");
    }

    @Test
    void getEnterpriseTokenInventoryExportLocation_shouldReturnEmpty_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, null));

        final Optional<URI> location = api().getEnterpriseTokenInventoryExportLocation("enterprise", "export_id");

        assertThat(location).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getEnterpriseTokenInventoryExportLocation_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminTokenInventoryApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getEnterpriseTokenInventoryExportLocation(value, "export_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getEnterpriseTokenInventoryItem_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminTokenInventoryApi otherFlavor =
                new GitHubEnterpriseAdminTokenInventoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getEnterpriseTokenInventoryItem("enterprise", "inventory_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getEnterpriseTokenInventoryItem_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminTokenInventoryApi otherFlavor =
                new GitHubEnterpriseAdminTokenInventoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getEnterpriseTokenInventoryItem("enterprise", "inventory_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getEnterpriseTokenInventoryItem_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubEnterpriseTokenInventoryItem.class, "enterprise-token-inventory-item.json")));

        final Optional<GitHubEnterpriseTokenInventoryItem> result =
                api().getEnterpriseTokenInventoryItem("enterprise", "inventory_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/credentials/inventory_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getEnterpriseTokenInventoryItem_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubEnterpriseTokenInventoryItem> result =
                api().getEnterpriseTokenInventoryItem("enterprise", "inventory_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getEnterpriseTokenInventoryItem_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminTokenInventoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getEnterpriseTokenInventoryItem(value, "inventory_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
