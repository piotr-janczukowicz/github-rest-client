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
class GitHubCodespacesSecretsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCodespacesSecretsApi api() {
        return new GitHubCodespacesSecretsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCodespacesSecretsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listSecretsForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesSecretsApi otherFlavor =
                new GitHubCodespacesSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::listSecretsForAuthenticatedUser);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listSecretsForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesSecretsApi otherFlavor =
                new GitHubCodespacesSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::listSecretsForAuthenticatedUser);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listSecretsForAuthenticatedUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCodespacesSecretsPage.class, "codespaces-secrets-page.json")));

        final GitHubPage<GitHubCodespacesSecret> page = api().listSecretsForAuthenticatedUser();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CodespacesCatalogFixtures.codespacesSecretsPage().secrets());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/codespaces/secrets");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSecretsForAuthenticatedUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCodespacesSecretsPage.class, "codespaces-secrets-page.json")));

        final GitHubPage<GitHubCodespacesSecret> page =
                api().listSecretsForAuthenticatedUser(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CodespacesCatalogFixtures.codespacesSecretsPage().secrets());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/codespaces/secrets");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSecretsForAuthenticatedUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCodespacesSecretsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSecretsForAuthenticatedUser(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSecretsForAuthenticatedUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCodespacesSecretsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listSecretsForAuthenticatedUser(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPublicKeyForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesSecretsApi otherFlavor =
                new GitHubCodespacesSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::getPublicKeyForAuthenticatedUser);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getPublicKeyForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesSecretsApi otherFlavor =
                new GitHubCodespacesSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::getPublicKeyForAuthenticatedUser);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getPublicKeyForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubCodespacesUserPublicKey.class, "codespaces-user-public-key.json")));

        final GitHubCodespacesUserPublicKey result = api().getPublicKeyForAuthenticatedUser();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespacesUserPublicKey());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/codespaces/secrets/public-key");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPublicKeyForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getPublicKeyForAuthenticatedUser());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getSecretForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesSecretsApi otherFlavor =
                new GitHubCodespacesSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getSecretForAuthenticatedUser("secret_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getSecretForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesSecretsApi otherFlavor =
                new GitHubCodespacesSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getSecretForAuthenticatedUser("secret_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getSecretForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubCodespacesSecret.class, "codespaces-secret.json")));

        final Optional<GitHubCodespacesSecret> result = api().getSecretForAuthenticatedUser("secret_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CodespacesCatalogFixtures.codespacesSecret());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/codespaces/secrets/secret_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSecretForAuthenticatedUser_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCodespacesSecret> result = api().getSecretForAuthenticatedUser("secret_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSecretForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesSecretsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSecretForAuthenticatedUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("secretName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createOrUpdateSecretForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesSecretsApi otherFlavor =
                new GitHubCodespacesSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createOrUpdateSecretForAuthenticatedUser(
                "secret_name", CodespacesCatalogFixtures.createOrUpdateSecretForAuthenticatedUserPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createOrUpdateSecretForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCodespacesSecretsApi otherFlavor =
                new GitHubCodespacesSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createOrUpdateSecretForAuthenticatedUser(
                "secret_name", CodespacesCatalogFixtures.createOrUpdateSecretForAuthenticatedUserPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createOrUpdateSecretForAuthenticatedUser_shouldReturnCreated_whenResponseIsCreated() throws Exception {
        when(transport.execute(any())).thenReturn(response(201, null));

        final HttpUpsertOutcome outcome = api().createOrUpdateSecretForAuthenticatedUser(
                        "secret_name", CodespacesCatalogFixtures.createOrUpdateSecretForAuthenticatedUserPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(outcome).isEqualTo(HttpUpsertOutcome.CREATED);
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /user/codespaces/secrets/secret_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"encrypted_value\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createOrUpdateSecretForAuthenticatedUser_shouldReturnUpdated_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final HttpUpsertOutcome outcome = api().createOrUpdateSecretForAuthenticatedUser(
                        "secret_name", CodespacesCatalogFixtures.createOrUpdateSecretForAuthenticatedUserPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(outcome).isEqualTo(HttpUpsertOutcome.UPDATED);
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /user/codespaces/secrets/secret_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"encrypted_value\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createOrUpdateSecretForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createOrUpdateSecretForAuthenticatedUser(
                        "secret_name", CodespacesCatalogFixtures.createOrUpdateSecretForAuthenticatedUserPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createOrUpdateSecretForAuthenticatedUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodespacesSecretsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createOrUpdateSecretForAuthenticatedUser("secret_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createOrUpdateSecretForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCodespacesSecretsApi api = api();
        final GitHubCreateOrUpdateSecretForAuthenticatedUserPayload payload =
                CodespacesCatalogFixtures.createOrUpdateSecretForAuthenticatedUserPayload();

        final Throwable thrown = catchThrowable(() -> api.createOrUpdateSecretForAuthenticatedUser(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("secretName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteSecretForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesSecretsApi otherFlavor =
                new GitHubCodespacesSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteSecretForAuthenticatedUser("secret_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteSecretForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesSecretsApi otherFlavor =
                new GitHubCodespacesSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteSecretForAuthenticatedUser("secret_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteSecretForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteSecretForAuthenticatedUser("secret_name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /user/codespaces/secrets/secret_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteSecretForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteSecretForAuthenticatedUser("secret_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteSecretForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesSecretsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteSecretForAuthenticatedUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("secretName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoriesForSecretForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesSecretsApi otherFlavor =
                new GitHubCodespacesSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listRepositoriesForSecretForAuthenticatedUser("secret_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listRepositoriesForSecretForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCodespacesSecretsApi otherFlavor =
                new GitHubCodespacesSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listRepositoriesForSecretForAuthenticatedUser("secret_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listRepositoriesForSecretForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodespacesSelectedRepositoriesPage.class,
                                "codespaces-selected-repositories-page.json")));

        final GitHubCodespacesSelectedRepositoriesPage result =
                api().listRepositoriesForSecretForAuthenticatedUser("secret_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespacesSelectedRepositoriesPage());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /user/codespaces/secrets/secret_name/repositories");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listRepositoriesForSecretForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().listRepositoriesForSecretForAuthenticatedUser("secret_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepositoriesForSecretForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCodespacesSecretsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoriesForSecretForAuthenticatedUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("secretName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setRepositoriesForSecretForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesSecretsApi otherFlavor =
                new GitHubCodespacesSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setRepositoriesForSecretForAuthenticatedUser(
                "secret_name", CodespacesCatalogFixtures.setRepositoriesForSecretForAuthenticatedUserPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setRepositoriesForSecretForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCodespacesSecretsApi otherFlavor =
                new GitHubCodespacesSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setRepositoriesForSecretForAuthenticatedUser(
                "secret_name", CodespacesCatalogFixtures.setRepositoriesForSecretForAuthenticatedUserPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setRepositoriesForSecretForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setRepositoriesForSecretForAuthenticatedUser(
                        "secret_name", CodespacesCatalogFixtures.setRepositoriesForSecretForAuthenticatedUserPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /user/codespaces/secrets/secret_name/repositories");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"selected_repository_ids\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setRepositoriesForSecretForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setRepositoriesForSecretForAuthenticatedUser(
                        "secret_name",
                        CodespacesCatalogFixtures.setRepositoriesForSecretForAuthenticatedUserPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setRepositoriesForSecretForAuthenticatedUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodespacesSecretsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setRepositoriesForSecretForAuthenticatedUser("secret_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setRepositoriesForSecretForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCodespacesSecretsApi api = api();
        final GitHubSetRepositoriesForSecretForAuthenticatedUserPayload payload =
                CodespacesCatalogFixtures.setRepositoriesForSecretForAuthenticatedUserPayload();

        final Throwable thrown = catchThrowable(() -> api.setRepositoriesForSecretForAuthenticatedUser(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("secretName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addRepositoryForSecretForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesSecretsApi otherFlavor =
                new GitHubCodespacesSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.addRepositoryForSecretForAuthenticatedUser("secret_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void addRepositoryForSecretForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCodespacesSecretsApi otherFlavor =
                new GitHubCodespacesSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.addRepositoryForSecretForAuthenticatedUser("secret_name", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void addRepositoryForSecretForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().addRepositoryForSecretForAuthenticatedUser("secret_name", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /user/codespaces/secrets/secret_name/repositories/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void addRepositoryForSecretForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().addRepositoryForSecretForAuthenticatedUser("secret_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addRepositoryForSecretForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCodespacesSecretsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.addRepositoryForSecretForAuthenticatedUser(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("secretName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeRepositoryForSecretForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesSecretsApi otherFlavor =
                new GitHubCodespacesSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.removeRepositoryForSecretForAuthenticatedUser("secret_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removeRepositoryForSecretForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCodespacesSecretsApi otherFlavor =
                new GitHubCodespacesSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.removeRepositoryForSecretForAuthenticatedUser("secret_name", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removeRepositoryForSecretForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeRepositoryForSecretForAuthenticatedUser("secret_name", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /user/codespaces/secrets/secret_name/repositories/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeRepositoryForSecretForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().removeRepositoryForSecretForAuthenticatedUser("secret_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeRepositoryForSecretForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCodespacesSecretsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.removeRepositoryForSecretForAuthenticatedUser(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("secretName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
