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
class GitHubEnterpriseAdminOrgPreReceiveHooksApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubEnterpriseAdminOrgPreReceiveHooksApi api() {
        return new GitHubEnterpriseAdminOrgPreReceiveHooksApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseAdminOrgPreReceiveHooksApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listPreReceiveHooksForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminOrgPreReceiveHooksApi otherFlavor = new GitHubEnterpriseAdminOrgPreReceiveHooksApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listPreReceiveHooksForOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listPreReceiveHooksForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminOrgPreReceiveHooksApi otherFlavor = new GitHubEnterpriseAdminOrgPreReceiveHooksApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listPreReceiveHooksForOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listPreReceiveHooksForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubOrgPreReceiveHook.class, "org-pre-receive-hook.json") + "]"));

        final GitHubPage<GitHubOrgPreReceiveHook> page = api().listPreReceiveHooksForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.orgPreReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/pre-receive-hooks");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPreReceiveHooksForOrg_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubOrgPreReceiveHook.class, "org-pre-receive-hook.json") + "]"));

        final GitHubPage<GitHubOrgPreReceiveHook> page = api().listPreReceiveHooksForOrg(
                        "org", EnterpriseAdminCatalogFixtures.listPreReceiveHooksForOrgFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.orgPreReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/pre-receive-hooks");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("direction", "asc");
        });
    }

    @Test
    void listPreReceiveHooksForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubOrgPreReceiveHook.class, "org-pre-receive-hook.json") + "]"));

        final GitHubPage<GitHubOrgPreReceiveHook> page =
                api().listPreReceiveHooksForOrg("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.orgPreReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/pre-receive-hooks");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPreReceiveHooksForOrg_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubOrgPreReceiveHook.class, "org-pre-receive-hook.json") + "]"));

        final GitHubPage<GitHubOrgPreReceiveHook> page = api().listPreReceiveHooksForOrg(
                        "org",
                        EnterpriseAdminCatalogFixtures.listPreReceiveHooksForOrgFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.orgPreReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/pre-receive-hooks");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("direction", "asc");
        });
    }

    @Test
    void listPreReceiveHooksForOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubEnterpriseAdminOrgPreReceiveHooksApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listPreReceiveHooksForOrg("org", (GitHubListPreReceiveHooksForOrgFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPreReceiveHooksForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubEnterpriseAdminOrgPreReceiveHooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPreReceiveHooksForOrg("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPreReceiveHooksForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubEnterpriseAdminOrgPreReceiveHooksApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listPreReceiveHooksForOrg("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPreReceiveHooksForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminOrgPreReceiveHooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPreReceiveHooksForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPreReceiveHookForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminOrgPreReceiveHooksApi otherFlavor = new GitHubEnterpriseAdminOrgPreReceiveHooksApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getPreReceiveHookForOrg("org", "pre_receive_hook_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getPreReceiveHookForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminOrgPreReceiveHooksApi otherFlavor = new GitHubEnterpriseAdminOrgPreReceiveHooksApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getPreReceiveHookForOrg("org", "pre_receive_hook_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getPreReceiveHookForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubOrgPreReceiveHook.class, "org-pre-receive-hook.json")));

        final Optional<GitHubOrgPreReceiveHook> result = api().getPreReceiveHookForOrg("org", "pre_receive_hook_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(EnterpriseAdminCatalogFixtures.orgPreReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/pre-receive-hooks/pre_receive_hook_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPreReceiveHookForOrg_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubOrgPreReceiveHook> result = api().getPreReceiveHookForOrg("org", "pre_receive_hook_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPreReceiveHookForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminOrgPreReceiveHooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPreReceiveHookForOrg(value, "pre_receive_hook_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePreReceiveHookEnforcementForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminOrgPreReceiveHooksApi otherFlavor = new GitHubEnterpriseAdminOrgPreReceiveHooksApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updatePreReceiveHookEnforcementForOrg(
                "org",
                "pre_receive_hook_id",
                EnterpriseAdminCatalogFixtures.updatePreReceiveHookEnforcementForOrgPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updatePreReceiveHookEnforcementForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminOrgPreReceiveHooksApi otherFlavor = new GitHubEnterpriseAdminOrgPreReceiveHooksApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updatePreReceiveHookEnforcementForOrg(
                "org",
                "pre_receive_hook_id",
                EnterpriseAdminCatalogFixtures.updatePreReceiveHookEnforcementForOrgPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updatePreReceiveHookEnforcementForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubOrgPreReceiveHook.class, "org-pre-receive-hook.json")));

        final GitHubOrgPreReceiveHook result = api().updatePreReceiveHookEnforcementForOrg(
                        "org",
                        "pre_receive_hook_id",
                        EnterpriseAdminCatalogFixtures.updatePreReceiveHookEnforcementForOrgPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.orgPreReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /orgs/org/pre-receive-hooks/pre_receive_hook_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"enforcement\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updatePreReceiveHookEnforcementForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updatePreReceiveHookEnforcementForOrg(
                        "org",
                        "pre_receive_hook_id",
                        EnterpriseAdminCatalogFixtures.updatePreReceiveHookEnforcementForOrgPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updatePreReceiveHookEnforcementForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminOrgPreReceiveHooksApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updatePreReceiveHookEnforcementForOrg("org", "pre_receive_hook_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePreReceiveHookEnforcementForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminOrgPreReceiveHooksApi api = api();
        final GitHubUpdatePreReceiveHookEnforcementForOrgPayload payload =
                EnterpriseAdminCatalogFixtures.updatePreReceiveHookEnforcementForOrgPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updatePreReceiveHookEnforcementForOrg(value, "pre_receive_hook_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePreReceiveHookEnforcementForOrgWithoutBody_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminOrgPreReceiveHooksApi otherFlavor = new GitHubEnterpriseAdminOrgPreReceiveHooksApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.updatePreReceiveHookEnforcementForOrg("org", "pre_receive_hook_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updatePreReceiveHookEnforcementForOrgWithoutBody_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminOrgPreReceiveHooksApi otherFlavor = new GitHubEnterpriseAdminOrgPreReceiveHooksApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.updatePreReceiveHookEnforcementForOrg("org", "pre_receive_hook_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updatePreReceiveHookEnforcementForOrgWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubOrgPreReceiveHook.class, "org-pre-receive-hook.json")));

        final GitHubOrgPreReceiveHook result =
                api().updatePreReceiveHookEnforcementForOrg("org", "pre_receive_hook_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.orgPreReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /orgs/org/pre-receive-hooks/pre_receive_hook_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updatePreReceiveHookEnforcementForOrgWithoutBody_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updatePreReceiveHookEnforcementForOrg("org", "pre_receive_hook_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePreReceiveHookEnforcementForOrgWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminOrgPreReceiveHooksApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updatePreReceiveHookEnforcementForOrg(value, "pre_receive_hook_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removePreReceiveHookEnforcementForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminOrgPreReceiveHooksApi otherFlavor = new GitHubEnterpriseAdminOrgPreReceiveHooksApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.removePreReceiveHookEnforcementForOrg("org", "pre_receive_hook_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removePreReceiveHookEnforcementForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminOrgPreReceiveHooksApi otherFlavor = new GitHubEnterpriseAdminOrgPreReceiveHooksApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.removePreReceiveHookEnforcementForOrg("org", "pre_receive_hook_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removePreReceiveHookEnforcementForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubOrgPreReceiveHook.class, "org-pre-receive-hook.json")));

        final GitHubOrgPreReceiveHook result =
                api().removePreReceiveHookEnforcementForOrg("org", "pre_receive_hook_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.orgPreReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/pre-receive-hooks/pre_receive_hook_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removePreReceiveHookEnforcementForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().removePreReceiveHookEnforcementForOrg("org", "pre_receive_hook_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removePreReceiveHookEnforcementForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminOrgPreReceiveHooksApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.removePreReceiveHookEnforcementForOrg(value, "pre_receive_hook_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
