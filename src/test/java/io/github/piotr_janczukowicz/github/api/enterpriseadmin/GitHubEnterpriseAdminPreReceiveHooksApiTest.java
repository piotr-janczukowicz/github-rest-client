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
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubEnterpriseAdminPreReceiveHooksApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubEnterpriseAdminPreReceiveHooksApi api() {
        return new GitHubEnterpriseAdminPreReceiveHooksApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseAdminPreReceiveHooksApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listPreReceiveHooks_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminPreReceiveHooksApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveHooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::listPreReceiveHooks);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listPreReceiveHooks_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminPreReceiveHooksApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveHooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::listPreReceiveHooks);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listPreReceiveHooks_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubPreReceiveHook.class, "pre-receive-hook.json") + "]"));

        final GitHubPage<GitHubPreReceiveHook> page = api().listPreReceiveHooks();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.preReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /admin/pre-receive-hooks");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPreReceiveHooks_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubPreReceiveHook.class, "pre-receive-hook.json") + "]"));

        final GitHubPage<GitHubPreReceiveHook> page =
                api().listPreReceiveHooks(EnterpriseAdminCatalogFixtures.listPreReceiveHooksFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.preReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /admin/pre-receive-hooks");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("direction", "asc");
        });
    }

    @Test
    void listPreReceiveHooks_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubPreReceiveHook.class, "pre-receive-hook.json") + "]"));

        final GitHubPage<GitHubPreReceiveHook> page = api().listPreReceiveHooks(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.preReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /admin/pre-receive-hooks");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPreReceiveHooks_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubPreReceiveHook.class, "pre-receive-hook.json") + "]"));

        final GitHubPage<GitHubPreReceiveHook> page = api().listPreReceiveHooks(
                        EnterpriseAdminCatalogFixtures.listPreReceiveHooksFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.preReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /admin/pre-receive-hooks");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("direction", "asc");
        });
    }

    @Test
    void listPreReceiveHooks_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubEnterpriseAdminPreReceiveHooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPreReceiveHooks((GitHubListPreReceiveHooksFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPreReceiveHooks_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubEnterpriseAdminPreReceiveHooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPreReceiveHooks((GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPreReceiveHooks_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubEnterpriseAdminPreReceiveHooksApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listPreReceiveHooks(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createPreReceiveHook_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminPreReceiveHooksApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveHooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.createPreReceiveHook(EnterpriseAdminCatalogFixtures.createPreReceiveHookPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createPreReceiveHook_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminPreReceiveHooksApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveHooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.createPreReceiveHook(EnterpriseAdminCatalogFixtures.createPreReceiveHookPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createPreReceiveHook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubPreReceiveHook.class, "pre-receive-hook.json")));

        final GitHubPreReceiveHook result =
                api().createPreReceiveHook(EnterpriseAdminCatalogFixtures.createPreReceiveHookPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.preReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /admin/pre-receive-hooks");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createPreReceiveHook_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createPreReceiveHook(EnterpriseAdminCatalogFixtures.createPreReceiveHookPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createPreReceiveHook_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminPreReceiveHooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createPreReceiveHook(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPreReceiveHook_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminPreReceiveHooksApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveHooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getPreReceiveHook("pre_receive_hook_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getPreReceiveHook_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminPreReceiveHooksApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveHooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getPreReceiveHook("pre_receive_hook_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getPreReceiveHook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubPreReceiveHook.class, "pre-receive-hook.json")));

        final Optional<GitHubPreReceiveHook> result = api().getPreReceiveHook("pre_receive_hook_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(EnterpriseAdminCatalogFixtures.preReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /admin/pre-receive-hooks/pre_receive_hook_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPreReceiveHook_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubPreReceiveHook> result = api().getPreReceiveHook("pre_receive_hook_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPreReceiveHook_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminPreReceiveHooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPreReceiveHook(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("preReceiveHookId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePreReceiveHook_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminPreReceiveHooksApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveHooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updatePreReceiveHook(
                "pre_receive_hook_id", EnterpriseAdminCatalogFixtures.updatePreReceiveHookPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updatePreReceiveHook_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminPreReceiveHooksApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveHooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updatePreReceiveHook(
                "pre_receive_hook_id", EnterpriseAdminCatalogFixtures.updatePreReceiveHookPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updatePreReceiveHook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubPreReceiveHook.class, "pre-receive-hook.json")));

        final GitHubPreReceiveHook result = api().updatePreReceiveHook(
                        "pre_receive_hook_id", EnterpriseAdminCatalogFixtures.updatePreReceiveHookPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.preReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /admin/pre-receive-hooks/pre_receive_hook_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updatePreReceiveHook_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updatePreReceiveHook(
                        "pre_receive_hook_id", EnterpriseAdminCatalogFixtures.updatePreReceiveHookPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updatePreReceiveHook_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminPreReceiveHooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updatePreReceiveHook("pre_receive_hook_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePreReceiveHook_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminPreReceiveHooksApi api = api();
        final GitHubUpdatePreReceiveHookPayload payload = EnterpriseAdminCatalogFixtures.updatePreReceiveHookPayload();

        final Throwable thrown = catchThrowable(() -> api.updatePreReceiveHook(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("preReceiveHookId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePreReceiveHookWithoutBody_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminPreReceiveHooksApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveHooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updatePreReceiveHook("pre_receive_hook_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updatePreReceiveHookWithoutBody_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminPreReceiveHooksApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveHooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updatePreReceiveHook("pre_receive_hook_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updatePreReceiveHookWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubPreReceiveHook.class, "pre-receive-hook.json")));

        final GitHubPreReceiveHook result = api().updatePreReceiveHook("pre_receive_hook_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.preReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /admin/pre-receive-hooks/pre_receive_hook_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updatePreReceiveHookWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updatePreReceiveHook("pre_receive_hook_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePreReceiveHookWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminPreReceiveHooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updatePreReceiveHook(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("preReceiveHookId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deletePreReceiveHook_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminPreReceiveHooksApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveHooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deletePreReceiveHook("pre_receive_hook_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deletePreReceiveHook_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminPreReceiveHooksApi otherFlavor =
                new GitHubEnterpriseAdminPreReceiveHooksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deletePreReceiveHook("pre_receive_hook_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deletePreReceiveHook_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deletePreReceiveHook("pre_receive_hook_id");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /admin/pre-receive-hooks/pre_receive_hook_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deletePreReceiveHook_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deletePreReceiveHook("pre_receive_hook_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deletePreReceiveHook_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminPreReceiveHooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deletePreReceiveHook(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("preReceiveHookId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
