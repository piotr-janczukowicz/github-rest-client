package io.github.piotr_janczukowicz.github.api.migrations;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.HttpStreamResponse;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.net.URI;
import java.nio.file.Path;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;

@UnitTest
class GitHubMigrationsOrgsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubMigrationsOrgsApi api() {
        return new GitHubMigrationsOrgsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubMigrationsOrgsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubMigration.class, "migration.json") + "]"));

        final GitHubPage<GitHubMigration> page = api().listForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(MigrationsCatalogFixtures.migration());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/migrations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listForOrg_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubMigration.class, "migration.json") + "]"));

        final GitHubPage<GitHubMigration> page =
                api().listForOrg("org", MigrationsCatalogFixtures.listMigrationsForOrgFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(MigrationsCatalogFixtures.migration());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/migrations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("exclude", "repositories");
        });
    }

    @Test
    void listForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubMigration.class, "migration.json") + "]"));

        final GitHubPage<GitHubMigration> page = api().listForOrg("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(MigrationsCatalogFixtures.migration());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/migrations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listForOrg_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubMigration.class, "migration.json") + "]"));

        final GitHubPage<GitHubMigration> page = api().listForOrg(
                        "org", MigrationsCatalogFixtures.listMigrationsForOrgFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(MigrationsCatalogFixtures.migration());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/migrations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("exclude", "repositories");
        });
    }

    @Test
    void listForOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubMigrationsOrgsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForOrg("org", (GitHubListMigrationsForOrgFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubMigrationsOrgsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForOrg("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubMigrationsOrgsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listForOrg("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMigrationsOrgsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void startForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubMigration.class, "migration.json")));

        final GitHubMigration result =
                api().startForOrg("org", MigrationsCatalogFixtures.startMigrationForOrgPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(MigrationsCatalogFixtures.migration());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /orgs/org/migrations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"repositories\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void startForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().startForOrg("org", MigrationsCatalogFixtures.startMigrationForOrgPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void startForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubMigrationsOrgsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.startForOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void startForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMigrationsOrgsApi api = api();
        final GitHubStartMigrationForOrgPayload payload = MigrationsCatalogFixtures.startMigrationForOrgPayload();

        final Throwable thrown = catchThrowable(() -> api.startForOrg(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getStatusForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubMigration.class, "migration.json")));

        final Optional<GitHubMigration> result = api().getStatusForOrg("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(MigrationsCatalogFixtures.migration());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/migrations/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getStatusForOrg_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubMigration> result = api().getStatusForOrg("org", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void getStatusForOrg_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubMigration.class, "migration.json")));

        api().getStatusForOrg("org", 3_000_000_000L, MigrationsCatalogFixtures.listMigrationsForOrgFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("exclude", "repositories");
    }

    @Test
    void getStatusForOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubMigrationsOrgsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getStatusForOrg("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getStatusForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMigrationsOrgsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getStatusForOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void downloadArchiveForOrg_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(302, null, "Location", "https://github.example.test/files/1"));

        final URI location = api().downloadArchiveForOrg("org", 3_000_000_000L);

        assertThat(location).hasToString("https://github.example.test/files/1");
    }

    @Test
    void downloadArchiveForOrg_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().downloadArchiveForOrg("org", 3_000_000_000L, out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @Test
    void downloadArchiveForOrg_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().downloadArchiveForOrg("org", 3_000_000_000L, target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void downloadArchiveForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMigrationsOrgsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.downloadArchiveForOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteArchiveForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteArchiveForOrg("org", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/migrations/3000000000/archive");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteArchiveForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteArchiveForOrg("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteArchiveForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMigrationsOrgsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteArchiveForOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void unlockRepoForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().unlockRepoForOrg("org", 3_000_000_000L, "repo_name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/migrations/3000000000/repos/repo_name/lock");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void unlockRepoForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().unlockRepoForOrg("org", 3_000_000_000L, "repo_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void unlockRepoForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMigrationsOrgsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.unlockRepoForOrg(value, 3_000_000_000L, "repo_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReposForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubSimpleRepository.class, "simple-repository.json") + "]"));

        final GitHubPage<GitHubSimpleRepository> page = api().listReposForOrg("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.simpleRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/migrations/3000000000/repositories");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listReposForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubSimpleRepository.class, "simple-repository.json") + "]"));

        final GitHubPage<GitHubSimpleRepository> page =
                api().listReposForOrg("org", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.simpleRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/migrations/3000000000/repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listReposForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubMigrationsOrgsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listReposForOrg("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReposForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubMigrationsOrgsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listReposForOrg("org", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listReposForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMigrationsOrgsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listReposForOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
