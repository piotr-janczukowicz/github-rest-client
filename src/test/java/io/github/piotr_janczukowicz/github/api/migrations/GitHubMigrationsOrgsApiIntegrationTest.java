package io.github.piotr_janczukowicz.github.api.migrations;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubMigrationsOrgsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubMigrationsOrgsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubMigrationsOrgsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubMigrationsOrgsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubMigrationsOrgsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/migrations",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubMigration.class, "migration.json") + "]")
                        .header("Link", "<" + base + "/orgs/org/migrations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubMigration.class, "migration.json") + "]"));

        final List<GitHubMigration> items = call(api -> api.listForOrg("org").all());

        assertThat(items).containsExactly(MigrationsCatalogFixtures.migration(), MigrationsCatalogFixtures.migration());
        HTTP.verifyRequested(GET, "/orgs/org/migrations", 2);
    }

    @Test
    void startForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/migrations",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubMigration.class, "migration.json")));

        final GitHubMigration result =
                call(api -> api.startForOrg("org", MigrationsCatalogFixtures.startMigrationForOrgPayload()));

        assertThat(result).isEqualTo(MigrationsCatalogFixtures.migration());
        HTTP.verifyRequested(POST, "/orgs/org/migrations");
        HTTP.verifyBody(
                POST,
                "/orgs/org/migrations",
                GitHubApiStubSupport.json(MigrationsCatalogFixtures.startMigrationForOrgPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/migrations", "Content-Type", "application/json");
    }

    @Test
    void startForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/migrations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubMigrationsOrgsApi, Object> request =
                api -> api.startForOrg("org", MigrationsCatalogFixtures.startMigrationForOrgPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/migrations");
    }

    @Test
    void getStatusForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/migrations/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubMigration.class, "migration.json")));

        final Optional<GitHubMigration> result = call(api -> api.getStatusForOrg("org", 3_000_000_000L));

        assertThat(result).contains(MigrationsCatalogFixtures.migration());
        HTTP.verifyRequested(GET, "/orgs/org/migrations/3000000000");
        HTTP.verifyNoQueryParam(GET, "/orgs/org/migrations/3000000000", "exclude");
        HTTP.verifyAbsentBody(GET, "/orgs/org/migrations/3000000000");
    }

    @Test
    void getStatusForOrg_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/migrations/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubMigration> result = call(api -> api.getStatusForOrg("org", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/migrations/3000000000");
    }

    @Test
    void downloadArchiveForOrg_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        HTTP.stubRedirect("/orgs/org/migrations/3000000000/archive", "https://github.example.test/files/1", 302);

        final URI location = call(api -> api.downloadArchiveForOrg("org", 3_000_000_000L));

        assertThat(location).hasToString("https://github.example.test/files/1");
    }

    @Test
    void downloadArchiveForOrg_shouldWriteTheBytes_whenTheRedirectLeadsToAFile() throws Exception {
        HTTP.stubRedirect(
                "/orgs/org/migrations/3000000000/archive",
                HTTP.uri("/redirected.bin").toString(),
                302);
        HTTP.stub(GET, "/redirected.bin", StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.downloadArchiveForOrg("org", 3_000_000_000L, out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/redirected.bin");
        HTTP.verifyHeader(GET, "/redirected.bin", "Accept", "*/*");
    }

    @Test
    void deleteArchiveForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/migrations/3000000000/archive", GitHubApiStubSupport.noContent());

        run(api -> api.deleteArchiveForOrg("org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/migrations/3000000000/archive");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/migrations/3000000000/archive");
    }

    @Test
    void deleteArchiveForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/migrations/3000000000/archive", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubMigrationsOrgsApi> request = api -> api.deleteArchiveForOrg("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/migrations/3000000000/archive");
    }

    @Test
    void unlockRepoForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/migrations/3000000000/repos/repo_name/lock", GitHubApiStubSupport.noContent());

        run(api -> api.unlockRepoForOrg("org", 3_000_000_000L, "repo_name"));

        HTTP.verifyRequested(DELETE, "/orgs/org/migrations/3000000000/repos/repo_name/lock");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/migrations/3000000000/repos/repo_name/lock");
    }

    @Test
    void unlockRepoForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/migrations/3000000000/repos/repo_name/lock", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubMigrationsOrgsApi> request =
                api -> api.unlockRepoForOrg("org", 3_000_000_000L, "repo_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/migrations/3000000000/repos/repo_name/lock");
    }

    @Test
    void listReposForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/migrations/3000000000/repositories",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubSimpleRepository.class, "simple-repository.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/orgs/org/migrations/3000000000/repositories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSimpleRepository.class, "simple-repository.json") + "]"));

        final List<GitHubSimpleRepository> items =
                call(api -> api.listReposForOrg("org", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.simpleRepository(), CommonCatalogFixtures.simpleRepository());
        HTTP.verifyRequested(GET, "/orgs/org/migrations/3000000000/repositories", 2);
    }
}
