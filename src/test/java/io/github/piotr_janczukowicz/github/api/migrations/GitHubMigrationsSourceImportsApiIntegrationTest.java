package io.github.piotr_janczukowicz.github.api.migrations;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubMigrationsSourceImportsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubMigrationsSourceImportsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubMigrationsSourceImportsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubMigrationsSourceImportsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubMigrationsSourceImportsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getImportStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/import",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubImport.class, "import.json")));

        final Optional<GitHubImport> result = call(api -> api.getImportStatus("owner", "repo"));

        assertThat(result).contains(MigrationsCatalogFixtures.importValue());
        HTTP.verifyRequested(GET, "/repos/owner/repo/import");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/import");
    }

    @Test
    void getImportStatus_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/import", GitHubApiStubSupport.notFound());

        final Optional<GitHubImport> result = call(api -> api.getImportStatus("owner", "repo"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/import");
    }

    @Test
    void startImport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/import",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubImport.class, "import.json")));

        final GitHubImport result =
                call(api -> api.startImport("owner", "repo", MigrationsCatalogFixtures.startImportPayload()));

        assertThat(result).isEqualTo(MigrationsCatalogFixtures.importValue());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/import");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/import",
                GitHubApiStubSupport.json(MigrationsCatalogFixtures.startImportPayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/import", "Content-Type", "application/json");
    }

    @Test
    void startImport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/import", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubMigrationsSourceImportsApi, Object> request =
                api -> api.startImport("owner", "repo", MigrationsCatalogFixtures.startImportPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/import");
    }

    @Test
    void updateImport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/import",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubImport.class, "import.json")));

        final GitHubImport result =
                call(api -> api.updateImport("owner", "repo", MigrationsCatalogFixtures.updateImportPayload()));

        assertThat(result).isEqualTo(MigrationsCatalogFixtures.importValue());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/import");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/import",
                GitHubApiStubSupport.json(MigrationsCatalogFixtures.updateImportPayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/import", "Content-Type", "application/json");
    }

    @Test
    void updateImport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/import", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubMigrationsSourceImportsApi, Object> request =
                api -> api.updateImport("owner", "repo", MigrationsCatalogFixtures.updateImportPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/import");
    }

    @Test
    void updateImportWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/import",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubImport.class, "import.json")));

        final GitHubImport result = call(api -> api.updateImport("owner", "repo"));

        assertThat(result).isEqualTo(MigrationsCatalogFixtures.importValue());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/import");
        HTTP.verifyAbsentBody(PATCH, "/repos/owner/repo/import");
    }

    @Test
    void updateImportWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/import", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubMigrationsSourceImportsApi, Object> request = api -> api.updateImport("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/import");
    }

    @Test
    void cancelImport_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/import", GitHubApiStubSupport.noContent());

        run(api -> api.cancelImport("owner", "repo"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/import");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/import");
    }

    @Test
    void cancelImport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/import", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubMigrationsSourceImportsApi> request = api -> api.cancelImport("owner", "repo");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/import");
    }

    @Test
    void getCommitAuthors_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/import/authors",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubPorterAuthor.class, "porter-author.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/import/authors?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubPorterAuthor.class, "porter-author.json") + "]"));

        final List<GitHubPorterAuthor> items =
                call(api -> api.getCommitAuthors("owner", "repo").all());

        assertThat(items)
                .containsExactly(MigrationsCatalogFixtures.porterAuthor(), MigrationsCatalogFixtures.porterAuthor());
        HTTP.verifyRequested(GET, "/repos/owner/repo/import/authors", 2);
    }

    @Test
    void mapCommitAuthor_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/import/authors/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubPorterAuthor.class, "porter-author.json")));

        final GitHubPorterAuthor result = call(api -> api.mapCommitAuthor(
                "owner", "repo", 3_000_000_000L, MigrationsCatalogFixtures.mapCommitAuthorPayload()));

        assertThat(result).isEqualTo(MigrationsCatalogFixtures.porterAuthor());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/import/authors/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/import/authors/3000000000",
                GitHubApiStubSupport.json(MigrationsCatalogFixtures.mapCommitAuthorPayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/import/authors/3000000000", "Content-Type", "application/json");
    }

    @Test
    void mapCommitAuthor_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/import/authors/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubMigrationsSourceImportsApi, Object> request = api -> api.mapCommitAuthor(
                "owner", "repo", 3_000_000_000L, MigrationsCatalogFixtures.mapCommitAuthorPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/import/authors/3000000000");
    }

    @Test
    void mapCommitAuthorWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/import/authors/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubPorterAuthor.class, "porter-author.json")));

        final GitHubPorterAuthor result = call(api -> api.mapCommitAuthor("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(MigrationsCatalogFixtures.porterAuthor());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/import/authors/3000000000");
        HTTP.verifyAbsentBody(PATCH, "/repos/owner/repo/import/authors/3000000000");
    }

    @Test
    void mapCommitAuthorWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/import/authors/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubMigrationsSourceImportsApi, Object> request =
                api -> api.mapCommitAuthor("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/import/authors/3000000000");
    }

    @Test
    void getLargeFiles_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/import/large_files",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubPorterLargeFile.class, "porter-large-file.json") + "]"));

        final List<GitHubPorterLargeFile> result = call(api -> api.getLargeFiles("owner", "repo"));

        assertThat(result).containsExactly(MigrationsCatalogFixtures.porterLargeFile());
        HTTP.verifyRequested(GET, "/repos/owner/repo/import/large_files");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/import/large_files");
    }

    @Test
    void setLfsPreference_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/import/lfs",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubImport.class, "import.json")));

        final GitHubImport result =
                call(api -> api.setLfsPreference("owner", "repo", MigrationsCatalogFixtures.setLfsPreferencePayload()));

        assertThat(result).isEqualTo(MigrationsCatalogFixtures.importValue());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/import/lfs");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/import/lfs",
                GitHubApiStubSupport.json(MigrationsCatalogFixtures.setLfsPreferencePayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/import/lfs", "Content-Type", "application/json");
    }

    @Test
    void setLfsPreference_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/import/lfs", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubMigrationsSourceImportsApi, Object> request =
                api -> api.setLfsPreference("owner", "repo", MigrationsCatalogFixtures.setLfsPreferencePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/import/lfs");
    }
}
