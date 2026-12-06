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
class GitHubEnterpriseAdminGlobalWebhooksApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubEnterpriseAdminGlobalWebhooksApi api() {
        return new GitHubEnterpriseAdminGlobalWebhooksApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseAdminGlobalWebhooksApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listGlobalWebhooks_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminGlobalWebhooksApi otherFlavor =
                new GitHubEnterpriseAdminGlobalWebhooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::listGlobalWebhooks);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listGlobalWebhooks_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminGlobalWebhooksApi otherFlavor =
                new GitHubEnterpriseAdminGlobalWebhooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::listGlobalWebhooks);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listGlobalWebhooks_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubGlobalHook.class, "global-hook.json") + "]"));

        final GitHubPage<GitHubGlobalHook> page = api().listGlobalWebhooks();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.globalHook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /admin/hooks");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listGlobalWebhooks_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubGlobalHook.class, "global-hook.json") + "]"));

        final GitHubPage<GitHubGlobalHook> page = api().listGlobalWebhooks(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.globalHook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /admin/hooks");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listGlobalWebhooks_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubEnterpriseAdminGlobalWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listGlobalWebhooks(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listGlobalWebhooks_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubEnterpriseAdminGlobalWebhooksApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listGlobalWebhooks(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createGlobalWebhook_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminGlobalWebhooksApi otherFlavor =
                new GitHubEnterpriseAdminGlobalWebhooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.createGlobalWebhook(EnterpriseAdminCatalogFixtures.createGlobalWebhookPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createGlobalWebhook_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminGlobalWebhooksApi otherFlavor =
                new GitHubEnterpriseAdminGlobalWebhooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.createGlobalWebhook(EnterpriseAdminCatalogFixtures.createGlobalWebhookPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createGlobalWebhook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGlobalHook.class, "global-hook.json")));

        final GitHubGlobalHook result =
                api().createGlobalWebhook(EnterpriseAdminCatalogFixtures.createGlobalWebhookPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.globalHook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /admin/hooks");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createGlobalWebhook_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createGlobalWebhook(EnterpriseAdminCatalogFixtures.createGlobalWebhookPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createGlobalWebhook_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminGlobalWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createGlobalWebhook(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGlobalWebhook_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminGlobalWebhooksApi otherFlavor =
                new GitHubEnterpriseAdminGlobalWebhooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGlobalWebhook(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getGlobalWebhook_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminGlobalWebhooksApi otherFlavor =
                new GitHubEnterpriseAdminGlobalWebhooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGlobalWebhook(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getGlobalWebhook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGlobalHook.class, "global-hook.json")));

        final Optional<GitHubGlobalHook> result = api().getGlobalWebhook(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(EnterpriseAdminCatalogFixtures.globalHook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /admin/hooks/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGlobalWebhook_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGlobalHook> result = api().getGlobalWebhook(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void updateGlobalWebhook_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminGlobalWebhooksApi otherFlavor =
                new GitHubEnterpriseAdminGlobalWebhooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateGlobalWebhook(
                3_000_000_000L, EnterpriseAdminCatalogFixtures.updateGlobalWebhookPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateGlobalWebhook_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminGlobalWebhooksApi otherFlavor =
                new GitHubEnterpriseAdminGlobalWebhooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateGlobalWebhook(
                3_000_000_000L, EnterpriseAdminCatalogFixtures.updateGlobalWebhookPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateGlobalWebhook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubGlobalHookWithoutSecret.class, "global-hook-without-secret.json")));

        final GitHubGlobalHookWithoutSecret result =
                api().updateGlobalWebhook(3_000_000_000L, EnterpriseAdminCatalogFixtures.updateGlobalWebhookPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.globalHookWithoutSecret());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /admin/hooks/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"config\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateGlobalWebhook_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().updateGlobalWebhook(3_000_000_000L, EnterpriseAdminCatalogFixtures.updateGlobalWebhookPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateGlobalWebhook_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminGlobalWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateGlobalWebhook(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteGlobalWebhook_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminGlobalWebhooksApi otherFlavor =
                new GitHubEnterpriseAdminGlobalWebhooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteGlobalWebhook(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteGlobalWebhook_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminGlobalWebhooksApi otherFlavor =
                new GitHubEnterpriseAdminGlobalWebhooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteGlobalWebhook(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteGlobalWebhook_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteGlobalWebhook(3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /admin/hooks/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteGlobalWebhook_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteGlobalWebhook(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void pingGlobalWebhook_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminGlobalWebhooksApi otherFlavor =
                new GitHubEnterpriseAdminGlobalWebhooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.pingGlobalWebhook(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void pingGlobalWebhook_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminGlobalWebhooksApi otherFlavor =
                new GitHubEnterpriseAdminGlobalWebhooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.pingGlobalWebhook(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void pingGlobalWebhook_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().pingGlobalWebhook(3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /admin/hooks/3000000000/pings");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void pingGlobalWebhook_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().pingGlobalWebhook(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }
}
