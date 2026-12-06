package io.github.piotr_janczukowicz.github.api.codespaces;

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
import io.github.piotr_janczukowicz.http.HttpUpsertOutcome;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubCodespacesRepositorySecretsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCodespacesRepositorySecretsApi api() {
        return new GitHubCodespacesRepositorySecretsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCodespacesRepositorySecretsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listRepoSecrets_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesRepositorySecretsApi otherFlavor =
                new GitHubCodespacesRepositorySecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listRepoSecrets("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listRepoSecrets_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesRepositorySecretsApi otherFlavor =
                new GitHubCodespacesRepositorySecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listRepoSecrets("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listRepoSecrets_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRepoCodespacesSecretsPage.class, "repo-codespaces-secrets-page.json")));

        final GitHubPage<GitHubRepoCodespacesSecret> page = api().listRepoSecrets("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CodespacesCatalogFixtures.repoCodespacesSecretsPage()
                            .secrets());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/codespaces/secrets");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listRepoSecrets_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRepoCodespacesSecretsPage.class, "repo-codespaces-secrets-page.json")));

        final GitHubPage<GitHubRepoCodespacesSecret> page =
                api().listRepoSecrets("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CodespacesCatalogFixtures.repoCodespacesSecretsPage()
                            .secrets());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/codespaces/secrets");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRepoSecrets_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCodespacesRepositorySecretsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoSecrets("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoSecrets_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCodespacesRepositorySecretsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listRepoSecrets("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepoSecrets_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesRepositorySecretsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoSecrets(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepoPublicKey_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesRepositorySecretsApi otherFlavor =
                new GitHubCodespacesRepositorySecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getRepoPublicKey("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getRepoPublicKey_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesRepositorySecretsApi otherFlavor =
                new GitHubCodespacesRepositorySecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getRepoPublicKey("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getRepoPublicKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCodespacesPublicKey.class, "codespaces-public-key.json")));

        final GitHubCodespacesPublicKey result = api().getRepoPublicKey("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespacesPublicKey());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/codespaces/secrets/public-key");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepoPublicKey_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getRepoPublicKey("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepoPublicKey_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesRepositorySecretsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepoPublicKey(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepoSecret_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesRepositorySecretsApi otherFlavor =
                new GitHubCodespacesRepositorySecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getRepoSecret("owner", "repo", "secret_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getRepoSecret_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesRepositorySecretsApi otherFlavor =
                new GitHubCodespacesRepositorySecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getRepoSecret("owner", "repo", "secret_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getRepoSecret_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubRepoCodespacesSecret.class, "repo-codespaces-secret.json")));

        final Optional<GitHubRepoCodespacesSecret> result = api().getRepoSecret("owner", "repo", "secret_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CodespacesCatalogFixtures.repoCodespacesSecret());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/codespaces/secrets/secret_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepoSecret_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubRepoCodespacesSecret> result = api().getRepoSecret("owner", "repo", "secret_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepoSecret_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesRepositorySecretsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepoSecret(value, "repo", "secret_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createOrUpdateRepoSecret_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesRepositorySecretsApi otherFlavor =
                new GitHubCodespacesRepositorySecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createOrUpdateRepoSecret(
                "owner", "repo", "secret_name", CodespacesCatalogFixtures.createOrUpdateRepoSecretPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createOrUpdateRepoSecret_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesRepositorySecretsApi otherFlavor =
                new GitHubCodespacesRepositorySecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createOrUpdateRepoSecret(
                "owner", "repo", "secret_name", CodespacesCatalogFixtures.createOrUpdateRepoSecretPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createOrUpdateRepoSecret_shouldReturnCreated_whenResponseIsCreated() throws Exception {
        when(transport.execute(any())).thenReturn(response(201, null));

        final HttpUpsertOutcome outcome = api().createOrUpdateRepoSecret(
                        "owner", "repo", "secret_name", CodespacesCatalogFixtures.createOrUpdateRepoSecretPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(outcome).isEqualTo(HttpUpsertOutcome.CREATED);
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/codespaces/secrets/secret_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"encrypted_value\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createOrUpdateRepoSecret_shouldReturnUpdated_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final HttpUpsertOutcome outcome = api().createOrUpdateRepoSecret(
                        "owner", "repo", "secret_name", CodespacesCatalogFixtures.createOrUpdateRepoSecretPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(outcome).isEqualTo(HttpUpsertOutcome.UPDATED);
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/codespaces/secrets/secret_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"encrypted_value\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createOrUpdateRepoSecret_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createOrUpdateRepoSecret(
                        "owner", "repo", "secret_name", CodespacesCatalogFixtures.createOrUpdateRepoSecretPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createOrUpdateRepoSecret_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodespacesRepositorySecretsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createOrUpdateRepoSecret("owner", "repo", "secret_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createOrUpdateRepoSecret_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesRepositorySecretsApi api = api();
        final GitHubCreateOrUpdateRepoSecretPayload payload =
                CodespacesCatalogFixtures.createOrUpdateRepoSecretPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createOrUpdateRepoSecret(value, "repo", "secret_name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRepoSecret_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesRepositorySecretsApi otherFlavor =
                new GitHubCodespacesRepositorySecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteRepoSecret("owner", "repo", "secret_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteRepoSecret_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesRepositorySecretsApi otherFlavor =
                new GitHubCodespacesRepositorySecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteRepoSecret("owner", "repo", "secret_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteRepoSecret_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRepoSecret("owner", "repo", "secret_name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/codespaces/secrets/secret_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteRepoSecret_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteRepoSecret("owner", "repo", "secret_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRepoSecret_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesRepositorySecretsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteRepoSecret(value, "repo", "secret_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
