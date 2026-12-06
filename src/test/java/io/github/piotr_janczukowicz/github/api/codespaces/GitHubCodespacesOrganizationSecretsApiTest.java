package io.github.piotr_janczukowicz.github.api.codespaces;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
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
class GitHubCodespacesOrganizationSecretsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCodespacesOrganizationSecretsApi api() {
        return new GitHubCodespacesOrganizationSecretsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCodespacesOrganizationSecretsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listOrgSecrets_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesOrganizationSecretsApi otherFlavor =
                new GitHubCodespacesOrganizationSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listOrgSecrets("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listOrgSecrets_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesOrganizationSecretsApi otherFlavor =
                new GitHubCodespacesOrganizationSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listOrgSecrets("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listOrgSecrets_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrgCodespacesSecretsPage.class, "org-codespaces-secrets-page.json")));

        final GitHubPage<GitHubCodespacesOrgSecret> page = api().listOrgSecrets("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CodespacesCatalogFixtures.orgCodespacesSecretsPage().secrets());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/codespaces/secrets");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listOrgSecrets_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrgCodespacesSecretsPage.class, "org-codespaces-secrets-page.json")));

        final GitHubPage<GitHubCodespacesOrgSecret> page = api().listOrgSecrets("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CodespacesCatalogFixtures.orgCodespacesSecretsPage().secrets());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/codespaces/secrets");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listOrgSecrets_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCodespacesOrganizationSecretsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgSecrets("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgSecrets_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCodespacesOrganizationSecretsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listOrgSecrets("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listOrgSecrets_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesOrganizationSecretsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgSecrets(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getOrgPublicKey_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesOrganizationSecretsApi otherFlavor =
                new GitHubCodespacesOrganizationSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getOrgPublicKey("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getOrgPublicKey_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesOrganizationSecretsApi otherFlavor =
                new GitHubCodespacesOrganizationSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getOrgPublicKey("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getOrgPublicKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCodespacesPublicKey.class, "codespaces-public-key.json")));

        final GitHubCodespacesPublicKey result = api().getOrgPublicKey("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespacesPublicKey());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/codespaces/secrets/public-key");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getOrgPublicKey_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getOrgPublicKey("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getOrgPublicKey_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesOrganizationSecretsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrgPublicKey(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getOrgSecret_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesOrganizationSecretsApi otherFlavor =
                new GitHubCodespacesOrganizationSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getOrgSecret("org", "secret_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getOrgSecret_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesOrganizationSecretsApi otherFlavor =
                new GitHubCodespacesOrganizationSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getOrgSecret("org", "secret_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getOrgSecret_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCodespacesOrgSecret.class, "codespaces-org-secret.json")));

        final Optional<GitHubCodespacesOrgSecret> result = api().getOrgSecret("org", "secret_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CodespacesCatalogFixtures.codespacesOrgSecret());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/codespaces/secrets/secret_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getOrgSecret_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCodespacesOrgSecret> result = api().getOrgSecret("org", "secret_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getOrgSecret_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesOrganizationSecretsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrgSecret(value, "secret_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createOrUpdateOrgSecret_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesOrganizationSecretsApi otherFlavor =
                new GitHubCodespacesOrganizationSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createOrUpdateOrgSecret(
                "org", "secret_name", CodespacesCatalogFixtures.createOrUpdateOrgSecretPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createOrUpdateOrgSecret_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesOrganizationSecretsApi otherFlavor =
                new GitHubCodespacesOrganizationSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createOrUpdateOrgSecret(
                "org", "secret_name", CodespacesCatalogFixtures.createOrUpdateOrgSecretPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createOrUpdateOrgSecret_shouldReturnCreated_whenResponseIsCreated() throws Exception {
        when(transport.execute(any())).thenReturn(response(201, null));

        final HttpUpsertOutcome outcome = api().createOrUpdateOrgSecret(
                        "org", "secret_name", CodespacesCatalogFixtures.createOrUpdateOrgSecretPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(outcome).isEqualTo(HttpUpsertOutcome.CREATED);
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/codespaces/secrets/secret_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"encrypted_value\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createOrUpdateOrgSecret_shouldReturnUpdated_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final HttpUpsertOutcome outcome = api().createOrUpdateOrgSecret(
                        "org", "secret_name", CodespacesCatalogFixtures.createOrUpdateOrgSecretPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(outcome).isEqualTo(HttpUpsertOutcome.UPDATED);
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/codespaces/secrets/secret_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"encrypted_value\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createOrUpdateOrgSecret_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createOrUpdateOrgSecret(
                        "org", "secret_name", CodespacesCatalogFixtures.createOrUpdateOrgSecretPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createOrUpdateOrgSecret_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodespacesOrganizationSecretsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createOrUpdateOrgSecret("org", "secret_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createOrUpdateOrgSecret_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesOrganizationSecretsApi api = api();
        final GitHubCreateOrUpdateOrgSecretPayload payload = CodespacesCatalogFixtures.createOrUpdateOrgSecretPayload();

        final Throwable thrown = catchThrowable(() -> api.createOrUpdateOrgSecret(value, "secret_name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteOrgSecret_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesOrganizationSecretsApi otherFlavor =
                new GitHubCodespacesOrganizationSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteOrgSecret("org", "secret_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteOrgSecret_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesOrganizationSecretsApi otherFlavor =
                new GitHubCodespacesOrganizationSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteOrgSecret("org", "secret_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteOrgSecret_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteOrgSecret("org", "secret_name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/codespaces/secrets/secret_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteOrgSecret_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteOrgSecret("org", "secret_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteOrgSecret_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesOrganizationSecretsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteOrgSecret(value, "secret_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelectedReposForOrgSecret_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesOrganizationSecretsApi otherFlavor =
                new GitHubCodespacesOrganizationSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listSelectedReposForOrgSecret("org", "secret_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listSelectedReposForOrgSecret_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesOrganizationSecretsApi otherFlavor =
                new GitHubCodespacesOrganizationSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listSelectedReposForOrgSecret("org", "secret_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listSelectedReposForOrgSecret_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodespacesSelectedRepositoriesPage.class,
                                "codespaces-selected-repositories-page.json")));

        final GitHubPage<GitHubMinimalRepository> page = api().listSelectedReposForOrgSecret("org", "secret_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CodespacesCatalogFixtures.codespacesSelectedRepositoriesPage()
                            .repositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/codespaces/secrets/secret_name/repositories");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSelectedReposForOrgSecret_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodespacesSelectedRepositoriesPage.class,
                                "codespaces-selected-repositories-page.json")));

        final GitHubPage<GitHubMinimalRepository> page =
                api().listSelectedReposForOrgSecret("org", "secret_name", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CodespacesCatalogFixtures.codespacesSelectedRepositoriesPage()
                            .repositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/codespaces/secrets/secret_name/repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSelectedReposForOrgSecret_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCodespacesOrganizationSecretsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSelectedReposForOrgSecret("org", "secret_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelectedReposForOrgSecret_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCodespacesOrganizationSecretsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listSelectedReposForOrgSecret("org", "secret_name", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSelectedReposForOrgSecret_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesOrganizationSecretsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSelectedReposForOrgSecret(value, "secret_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setSelectedReposForOrgSecret_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesOrganizationSecretsApi otherFlavor =
                new GitHubCodespacesOrganizationSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setSelectedReposForOrgSecret(
                "org", "secret_name", CodespacesCatalogFixtures.setSelectedReposForOrgSecretPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setSelectedReposForOrgSecret_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesOrganizationSecretsApi otherFlavor =
                new GitHubCodespacesOrganizationSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setSelectedReposForOrgSecret(
                "org", "secret_name", CodespacesCatalogFixtures.setSelectedReposForOrgSecretPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setSelectedReposForOrgSecret_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setSelectedReposForOrgSecret(
                        "org", "secret_name", CodespacesCatalogFixtures.setSelectedReposForOrgSecretPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/codespaces/secrets/secret_name/repositories");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"selected_repository_ids\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setSelectedReposForOrgSecret_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setSelectedReposForOrgSecret(
                        "org", "secret_name", CodespacesCatalogFixtures.setSelectedReposForOrgSecretPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setSelectedReposForOrgSecret_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodespacesOrganizationSecretsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setSelectedReposForOrgSecret("org", "secret_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setSelectedReposForOrgSecret_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesOrganizationSecretsApi api = api();
        final GitHubSetSelectedReposForOrgSecretPayload payload =
                CodespacesCatalogFixtures.setSelectedReposForOrgSecretPayload();

        final Throwable thrown = catchThrowable(() -> api.setSelectedReposForOrgSecret(value, "secret_name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addSelectedRepoToOrgSecret_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesOrganizationSecretsApi otherFlavor =
                new GitHubCodespacesOrganizationSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.addSelectedRepoToOrgSecret("org", "secret_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void addSelectedRepoToOrgSecret_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesOrganizationSecretsApi otherFlavor =
                new GitHubCodespacesOrganizationSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.addSelectedRepoToOrgSecret("org", "secret_name", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void addSelectedRepoToOrgSecret_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().addSelectedRepoToOrgSecret("org", "secret_name", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/codespaces/secrets/secret_name/repositories/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void addSelectedRepoToOrgSecret_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().addSelectedRepoToOrgSecret("org", "secret_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addSelectedRepoToOrgSecret_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesOrganizationSecretsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.addSelectedRepoToOrgSecret(value, "secret_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeSelectedRepoFromOrgSecret_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesOrganizationSecretsApi otherFlavor =
                new GitHubCodespacesOrganizationSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.removeSelectedRepoFromOrgSecret("org", "secret_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removeSelectedRepoFromOrgSecret_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesOrganizationSecretsApi otherFlavor =
                new GitHubCodespacesOrganizationSecretsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.removeSelectedRepoFromOrgSecret("org", "secret_name", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removeSelectedRepoFromOrgSecret_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeSelectedRepoFromOrgSecret("org", "secret_name", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/codespaces/secrets/secret_name/repositories/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeSelectedRepoFromOrgSecret_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().removeSelectedRepoFromOrgSecret("org", "secret_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeSelectedRepoFromOrgSecret_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesOrganizationSecretsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.removeSelectedRepoFromOrgSecret(value, "secret_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
