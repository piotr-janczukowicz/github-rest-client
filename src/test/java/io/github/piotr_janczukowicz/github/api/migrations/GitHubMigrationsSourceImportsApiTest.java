package io.github.piotr_janczukowicz.github.api.migrations;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubSinceRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubMigrationsSourceImportsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubMigrationsSourceImportsApi api() {
        return new GitHubMigrationsSourceImportsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubMigrationsSourceImportsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getImportStatus_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubMigrationsSourceImportsApi otherFlavor =
                new GitHubMigrationsSourceImportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getImportStatus("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getImportStatus_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubMigrationsSourceImportsApi otherFlavor =
                new GitHubMigrationsSourceImportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getImportStatus("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getImportStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubImport.class, "import.json")));

        final Optional<GitHubImport> result = api().getImportStatus("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(MigrationsCatalogFixtures.importValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/import");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getImportStatus_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubImport> result = api().getImportStatus("owner", "repo");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getImportStatus_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMigrationsSourceImportsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getImportStatus(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void startImport_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubMigrationsSourceImportsApi otherFlavor =
                new GitHubMigrationsSourceImportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.startImport("owner", "repo", MigrationsCatalogFixtures.startImportPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void startImport_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubMigrationsSourceImportsApi otherFlavor =
                new GitHubMigrationsSourceImportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.startImport("owner", "repo", MigrationsCatalogFixtures.startImportPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void startImport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubImport.class, "import.json")));

        final GitHubImport result = api().startImport("owner", "repo", MigrationsCatalogFixtures.startImportPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(MigrationsCatalogFixtures.importValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /repos/owner/repo/import");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"vcs_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void startImport_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().startImport("owner", "repo", MigrationsCatalogFixtures.startImportPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void startImport_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubMigrationsSourceImportsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.startImport("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void startImport_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMigrationsSourceImportsApi api = api();
        final GitHubStartImportPayload payload = MigrationsCatalogFixtures.startImportPayload();

        final Throwable thrown = catchThrowable(() -> api.startImport(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateImport_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubMigrationsSourceImportsApi otherFlavor =
                new GitHubMigrationsSourceImportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.updateImport("owner", "repo", MigrationsCatalogFixtures.updateImportPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateImport_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubMigrationsSourceImportsApi otherFlavor =
                new GitHubMigrationsSourceImportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.updateImport("owner", "repo", MigrationsCatalogFixtures.updateImportPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateImport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubImport.class, "import.json")));

        final GitHubImport result =
                api().updateImport("owner", "repo", MigrationsCatalogFixtures.updateImportPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(MigrationsCatalogFixtures.importValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /repos/owner/repo/import");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"vcs_username\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateImport_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().updateImport("owner", "repo", MigrationsCatalogFixtures.updateImportPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateImport_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubMigrationsSourceImportsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateImport("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateImport_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMigrationsSourceImportsApi api = api();
        final GitHubUpdateImportPayload payload = MigrationsCatalogFixtures.updateImportPayload();

        final Throwable thrown = catchThrowable(() -> api.updateImport(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateImportWithoutBody_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubMigrationsSourceImportsApi otherFlavor =
                new GitHubMigrationsSourceImportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateImport("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateImportWithoutBody_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubMigrationsSourceImportsApi otherFlavor =
                new GitHubMigrationsSourceImportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateImport("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateImportWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubImport.class, "import.json")));

        final GitHubImport result = api().updateImport("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(MigrationsCatalogFixtures.importValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /repos/owner/repo/import");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateImportWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateImport("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateImportWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMigrationsSourceImportsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateImport(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void cancelImport_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubMigrationsSourceImportsApi otherFlavor =
                new GitHubMigrationsSourceImportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.cancelImport("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void cancelImport_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubMigrationsSourceImportsApi otherFlavor =
                new GitHubMigrationsSourceImportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.cancelImport("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void cancelImport_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().cancelImport("owner", "repo");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /repos/owner/repo/import");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void cancelImport_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().cancelImport("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void cancelImport_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMigrationsSourceImportsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.cancelImport(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCommitAuthors_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubMigrationsSourceImportsApi otherFlavor =
                new GitHubMigrationsSourceImportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCommitAuthors("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getCommitAuthors_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubMigrationsSourceImportsApi otherFlavor =
                new GitHubMigrationsSourceImportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCommitAuthors("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getCommitAuthors_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubPorterAuthor.class, "porter-author.json") + "]"));

        final GitHubPage<GitHubPorterAuthor> page = api().getCommitAuthors("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(MigrationsCatalogFixtures.porterAuthor());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/import/authors");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getCommitAuthors_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubPorterAuthor.class, "porter-author.json") + "]"));

        final GitHubPage<GitHubPorterAuthor> page = api().getCommitAuthors("owner", "repo", GitHubSinceRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(MigrationsCatalogFixtures.porterAuthor());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/import/authors");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("since", "2");
        });
    }

    @Test
    void getCommitAuthors_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubMigrationsSourceImportsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCommitAuthors("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCommitAuthors_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubMigrationsSourceImportsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.getCommitAuthors("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("unsupported pagination request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCommitAuthors_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMigrationsSourceImportsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCommitAuthors(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void mapCommitAuthor_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubMigrationsSourceImportsApi otherFlavor =
                new GitHubMigrationsSourceImportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.mapCommitAuthor(
                "owner", "repo", 3_000_000_000L, MigrationsCatalogFixtures.mapCommitAuthorPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void mapCommitAuthor_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubMigrationsSourceImportsApi otherFlavor =
                new GitHubMigrationsSourceImportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.mapCommitAuthor(
                "owner", "repo", 3_000_000_000L, MigrationsCatalogFixtures.mapCommitAuthorPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void mapCommitAuthor_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubPorterAuthor.class, "porter-author.json")));

        final GitHubPorterAuthor result = api().mapCommitAuthor(
                        "owner", "repo", 3_000_000_000L, MigrationsCatalogFixtures.mapCommitAuthorPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(MigrationsCatalogFixtures.porterAuthor());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/import/authors/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"email\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void mapCommitAuthor_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().mapCommitAuthor(
                        "owner", "repo", 3_000_000_000L, MigrationsCatalogFixtures.mapCommitAuthorPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void mapCommitAuthor_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubMigrationsSourceImportsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.mapCommitAuthor("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void mapCommitAuthor_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMigrationsSourceImportsApi api = api();
        final GitHubMapCommitAuthorPayload payload = MigrationsCatalogFixtures.mapCommitAuthorPayload();

        final Throwable thrown = catchThrowable(() -> api.mapCommitAuthor(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void mapCommitAuthorWithoutBody_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubMigrationsSourceImportsApi otherFlavor =
                new GitHubMigrationsSourceImportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.mapCommitAuthor("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void mapCommitAuthorWithoutBody_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubMigrationsSourceImportsApi otherFlavor =
                new GitHubMigrationsSourceImportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.mapCommitAuthor("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void mapCommitAuthorWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubPorterAuthor.class, "porter-author.json")));

        final GitHubPorterAuthor result = api().mapCommitAuthor("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(MigrationsCatalogFixtures.porterAuthor());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/import/authors/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void mapCommitAuthorWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().mapCommitAuthor("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void mapCommitAuthorWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMigrationsSourceImportsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.mapCommitAuthor(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getLargeFiles_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubMigrationsSourceImportsApi otherFlavor =
                new GitHubMigrationsSourceImportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getLargeFiles("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getLargeFiles_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubMigrationsSourceImportsApi otherFlavor =
                new GitHubMigrationsSourceImportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getLargeFiles("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getLargeFiles_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubPorterLargeFile.class, "porter-large-file.json") + "]"));

        final List<GitHubPorterLargeFile> result = api().getLargeFiles("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(MigrationsCatalogFixtures.porterLargeFile());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/import/large_files");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getLargeFiles_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMigrationsSourceImportsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getLargeFiles(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setLfsPreference_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubMigrationsSourceImportsApi otherFlavor =
                new GitHubMigrationsSourceImportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.setLfsPreference("owner", "repo", MigrationsCatalogFixtures.setLfsPreferencePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setLfsPreference_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubMigrationsSourceImportsApi otherFlavor =
                new GitHubMigrationsSourceImportsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.setLfsPreference("owner", "repo", MigrationsCatalogFixtures.setLfsPreferencePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setLfsPreference_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubImport.class, "import.json")));

        final GitHubImport result =
                api().setLfsPreference("owner", "repo", MigrationsCatalogFixtures.setLfsPreferencePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(MigrationsCatalogFixtures.importValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /repos/owner/repo/import/lfs");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"use_lfs\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setLfsPreference_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().setLfsPreference("owner", "repo", MigrationsCatalogFixtures.setLfsPreferencePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setLfsPreference_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubMigrationsSourceImportsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setLfsPreference("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setLfsPreference_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMigrationsSourceImportsApi api = api();
        final GitHubSetLfsPreferencePayload payload = MigrationsCatalogFixtures.setLfsPreferencePayload();

        final Throwable thrown = catchThrowable(() -> api.setLfsPreference(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
