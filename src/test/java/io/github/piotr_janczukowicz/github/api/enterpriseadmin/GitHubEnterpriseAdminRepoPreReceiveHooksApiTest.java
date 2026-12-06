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
class GitHubEnterpriseAdminRepoPreReceiveHooksApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubEnterpriseAdminRepoPreReceiveHooksApi api() {
        return new GitHubEnterpriseAdminRepoPreReceiveHooksApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseAdminRepoPreReceiveHooksApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listPreReceiveHooksForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminRepoPreReceiveHooksApi otherFlavor = new GitHubEnterpriseAdminRepoPreReceiveHooksApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listPreReceiveHooksForRepo("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listPreReceiveHooksForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminRepoPreReceiveHooksApi otherFlavor = new GitHubEnterpriseAdminRepoPreReceiveHooksApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listPreReceiveHooksForRepo("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listPreReceiveHooksForRepo_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubRepositoryPreReceiveHook.class, "repository-pre-receive-hook.json")
                                + "]"));

        final GitHubPage<GitHubRepositoryPreReceiveHook> page = api().listPreReceiveHooksForRepo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.repositoryPreReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/pre-receive-hooks");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPreReceiveHooksForRepo_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubRepositoryPreReceiveHook.class, "repository-pre-receive-hook.json")
                                + "]"));

        final GitHubPage<GitHubRepositoryPreReceiveHook> page = api().listPreReceiveHooksForRepo(
                        "owner", "repo", EnterpriseAdminCatalogFixtures.listPreReceiveHooksForRepoFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.repositoryPreReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/pre-receive-hooks");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("direction", "asc");
        });
    }

    @Test
    void listPreReceiveHooksForRepo_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubRepositoryPreReceiveHook.class, "repository-pre-receive-hook.json")
                                + "]"));

        final GitHubPage<GitHubRepositoryPreReceiveHook> page =
                api().listPreReceiveHooksForRepo("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.repositoryPreReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/pre-receive-hooks");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPreReceiveHooksForRepo_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubRepositoryPreReceiveHook.class, "repository-pre-receive-hook.json")
                                + "]"));

        final GitHubPage<GitHubRepositoryPreReceiveHook> page = api().listPreReceiveHooksForRepo(
                        "owner",
                        "repo",
                        EnterpriseAdminCatalogFixtures.listPreReceiveHooksForRepoFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.repositoryPreReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/pre-receive-hooks");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("direction", "asc");
        });
    }

    @Test
    void listPreReceiveHooksForRepo_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubEnterpriseAdminRepoPreReceiveHooksApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listPreReceiveHooksForRepo("owner", "repo", (GitHubListPreReceiveHooksForRepoFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPreReceiveHooksForRepo_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubEnterpriseAdminRepoPreReceiveHooksApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listPreReceiveHooksForRepo("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPreReceiveHooksForRepo_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubEnterpriseAdminRepoPreReceiveHooksApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listPreReceiveHooksForRepo("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPreReceiveHooksForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminRepoPreReceiveHooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPreReceiveHooksForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPreReceiveHookForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminRepoPreReceiveHooksApi otherFlavor = new GitHubEnterpriseAdminRepoPreReceiveHooksApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getPreReceiveHookForRepo("owner", "repo", "pre_receive_hook_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getPreReceiveHookForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminRepoPreReceiveHooksApi otherFlavor = new GitHubEnterpriseAdminRepoPreReceiveHooksApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getPreReceiveHookForRepo("owner", "repo", "pre_receive_hook_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getPreReceiveHookForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRepositoryPreReceiveHook.class, "repository-pre-receive-hook.json")));

        final Optional<GitHubRepositoryPreReceiveHook> result =
                api().getPreReceiveHookForRepo("owner", "repo", "pre_receive_hook_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(EnterpriseAdminCatalogFixtures.repositoryPreReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pre-receive-hooks/pre_receive_hook_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPreReceiveHookForRepo_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubRepositoryPreReceiveHook> result =
                api().getPreReceiveHookForRepo("owner", "repo", "pre_receive_hook_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPreReceiveHookForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminRepoPreReceiveHooksApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getPreReceiveHookForRepo(value, "repo", "pre_receive_hook_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePreReceiveHookEnforcementForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminRepoPreReceiveHooksApi otherFlavor = new GitHubEnterpriseAdminRepoPreReceiveHooksApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updatePreReceiveHookEnforcementForRepo(
                "owner",
                "repo",
                "pre_receive_hook_id",
                EnterpriseAdminCatalogFixtures.updatePreReceiveHookEnforcementForRepoPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updatePreReceiveHookEnforcementForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminRepoPreReceiveHooksApi otherFlavor = new GitHubEnterpriseAdminRepoPreReceiveHooksApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updatePreReceiveHookEnforcementForRepo(
                "owner",
                "repo",
                "pre_receive_hook_id",
                EnterpriseAdminCatalogFixtures.updatePreReceiveHookEnforcementForRepoPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updatePreReceiveHookEnforcementForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRepositoryPreReceiveHook.class, "repository-pre-receive-hook.json")));

        final GitHubRepositoryPreReceiveHook result = api().updatePreReceiveHookEnforcementForRepo(
                        "owner",
                        "repo",
                        "pre_receive_hook_id",
                        EnterpriseAdminCatalogFixtures.updatePreReceiveHookEnforcementForRepoPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.repositoryPreReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/pre-receive-hooks/pre_receive_hook_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"enforcement\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updatePreReceiveHookEnforcementForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updatePreReceiveHookEnforcementForRepo(
                        "owner",
                        "repo",
                        "pre_receive_hook_id",
                        EnterpriseAdminCatalogFixtures.updatePreReceiveHookEnforcementForRepoPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updatePreReceiveHookEnforcementForRepo_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminRepoPreReceiveHooksApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updatePreReceiveHookEnforcementForRepo("owner", "repo", "pre_receive_hook_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePreReceiveHookEnforcementForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminRepoPreReceiveHooksApi api = api();
        final GitHubUpdatePreReceiveHookEnforcementForRepoPayload payload =
                EnterpriseAdminCatalogFixtures.updatePreReceiveHookEnforcementForRepoPayload();

        final Throwable thrown = catchThrowable(
                () -> api.updatePreReceiveHookEnforcementForRepo(value, "repo", "pre_receive_hook_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePreReceiveHookEnforcementForRepoWithoutBody_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminRepoPreReceiveHooksApi otherFlavor = new GitHubEnterpriseAdminRepoPreReceiveHooksApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.updatePreReceiveHookEnforcementForRepo("owner", "repo", "pre_receive_hook_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updatePreReceiveHookEnforcementForRepoWithoutBody_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminRepoPreReceiveHooksApi otherFlavor = new GitHubEnterpriseAdminRepoPreReceiveHooksApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.updatePreReceiveHookEnforcementForRepo("owner", "repo", "pre_receive_hook_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updatePreReceiveHookEnforcementForRepoWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRepositoryPreReceiveHook.class, "repository-pre-receive-hook.json")));

        final GitHubRepositoryPreReceiveHook result =
                api().updatePreReceiveHookEnforcementForRepo("owner", "repo", "pre_receive_hook_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.repositoryPreReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/pre-receive-hooks/pre_receive_hook_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updatePreReceiveHookEnforcementForRepoWithoutBody_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().updatePreReceiveHookEnforcementForRepo("owner", "repo", "pre_receive_hook_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePreReceiveHookEnforcementForRepoWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminRepoPreReceiveHooksApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updatePreReceiveHookEnforcementForRepo(value, "repo", "pre_receive_hook_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removePreReceiveHookEnforcementForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminRepoPreReceiveHooksApi otherFlavor = new GitHubEnterpriseAdminRepoPreReceiveHooksApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.removePreReceiveHookEnforcementForRepo("owner", "repo", "pre_receive_hook_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removePreReceiveHookEnforcementForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminRepoPreReceiveHooksApi otherFlavor = new GitHubEnterpriseAdminRepoPreReceiveHooksApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.removePreReceiveHookEnforcementForRepo("owner", "repo", "pre_receive_hook_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removePreReceiveHookEnforcementForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRepositoryPreReceiveHook.class, "repository-pre-receive-hook.json")));

        final GitHubRepositoryPreReceiveHook result =
                api().removePreReceiveHookEnforcementForRepo("owner", "repo", "pre_receive_hook_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.repositoryPreReceiveHook());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/pre-receive-hooks/pre_receive_hook_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removePreReceiveHookEnforcementForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().removePreReceiveHookEnforcementForRepo("owner", "repo", "pre_receive_hook_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removePreReceiveHookEnforcementForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminRepoPreReceiveHooksApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.removePreReceiveHookEnforcementForRepo(value, "repo", "pre_receive_hook_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
