package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiSamples;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubRepositoriesContentsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubRepositoriesContentsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubRepositoriesContentsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubRepositoriesContentsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubRepositoriesContentsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getContent_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/contents/path",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubContentResult.class, "content-result-as-objects.json")));

        final Optional<GitHubContentResult> result = call(api -> api.getContent("owner", "repo", "path"));

        assertThat(result).contains(GitHubApiSamples.gitHubContentResult());
        HTTP.verifyRequested(GET, "/repos/owner/repo/contents/path");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/contents/path", "ref");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/contents/path");
    }

    @Test
    void getContent_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/contents/path", GitHubApiStubSupport.notFound());

        final Optional<GitHubContentResult> result = call(api -> api.getContent("owner", "repo", "path"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/contents/path");
    }

    @Test
    void getContentObject_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/contents/path", GitHubApiStubSupport.okJson("echo hi"));

        final Optional<String> text = call(api -> api.getContentObject("owner", "repo", "path"));

        assertThat(text).contains("echo hi");
        HTTP.verifyRequested(GET, "/repos/owner/repo/contents/path");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/contents/path", "ref");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/contents/path");
        HTTP.verifyHeader(GET, "/repos/owner/repo/contents/path", "Accept", "application/vnd.github.object");
    }

    @Test
    void getContentObject_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/contents/path", GitHubApiStubSupport.notFound());

        final Optional<String> result = call(api -> api.getContentObject("owner", "repo", "path"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/contents/path");
    }

    @Test
    void getContentLocation_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        HTTP.stubRedirect("/repos/owner/repo/contents/path", "https://github.example.test/files/1", 302);

        final Optional<URI> location = call(api -> api.getContentLocation("owner", "repo", "path"));

        assertThat(location.map(URI::toString)).contains("https://github.example.test/files/1");
    }

    @Test
    void getContentLocation_shouldReturnEmpty_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/contents/path", StubHttpServer.status(200));

        final Optional<URI> location = call(api -> api.getContentLocation("owner", "repo", "path"));

        assertThat(location).isEmpty();
    }

    @Test
    void createOrUpdateFileContents_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/contents/path",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubFileCommit.class, "file-commit.json")));

        final GitHubFileCommit result = call(api -> api.createOrUpdateFileContents(
                "owner", "repo", "path", RepositoriesCatalogFixtures.createOrUpdateFileContentsPayload()));

        assertThat(result).isEqualTo(RepositoriesCatalogFixtures.fileCommit());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/contents/path");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/contents/path",
                GitHubApiStubSupport.json(RepositoriesCatalogFixtures.createOrUpdateFileContentsPayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/contents/path", "Content-Type", "application/json");
    }

    @Test
    void createOrUpdateFileContents_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/contents/path", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoriesContentsApi, Object> request = api -> api.createOrUpdateFileContents(
                "owner", "repo", "path", RepositoriesCatalogFixtures.createOrUpdateFileContentsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/contents/path");
    }

    @Test
    void deleteFile_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/contents/path",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubFileCommit.class, "file-commit.json")));

        final GitHubFileCommit result =
                call(api -> api.deleteFile("owner", "repo", "path", RepositoriesCatalogFixtures.deleteFilePayload()));

        assertThat(result).isEqualTo(RepositoriesCatalogFixtures.fileCommit());
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/contents/path");
        HTTP.verifyBody(
                DELETE,
                "/repos/owner/repo/contents/path",
                GitHubApiStubSupport.json(RepositoriesCatalogFixtures.deleteFilePayload()));
        HTTP.verifyHeader(DELETE, "/repos/owner/repo/contents/path", "Content-Type", "application/json");
    }

    @Test
    void deleteFile_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/contents/path", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoriesContentsApi, Object> request =
                api -> api.deleteFile("owner", "repo", "path", RepositoriesCatalogFixtures.deleteFilePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/contents/path");
    }

    @Test
    void getReadme_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/readme",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubContentFile.class, "content-file.json")));

        final Optional<GitHubContentFile> result = call(api -> api.getReadme("owner", "repo"));

        assertThat(result).contains(RepositoriesCatalogFixtures.contentFile());
        HTTP.verifyRequested(GET, "/repos/owner/repo/readme");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/readme", "ref");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/readme");
    }

    @Test
    void getReadme_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/readme", GitHubApiStubSupport.notFound());

        final Optional<GitHubContentFile> result = call(api -> api.getReadme("owner", "repo"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/readme");
    }

    @Test
    void getReadmeInDirectory_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/readme/dir",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubContentFile.class, "content-file.json")));

        final Optional<GitHubContentFile> result = call(api -> api.getReadmeInDirectory("owner", "repo", "dir"));

        assertThat(result).contains(RepositoriesCatalogFixtures.contentFile());
        HTTP.verifyRequested(GET, "/repos/owner/repo/readme/dir");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/readme/dir", "ref");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/readme/dir");
    }

    @Test
    void getReadmeInDirectory_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/readme/dir", GitHubApiStubSupport.notFound());

        final Optional<GitHubContentFile> result = call(api -> api.getReadmeInDirectory("owner", "repo", "dir"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/readme/dir");
    }

    @Test
    void downloadTarballArchive_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        HTTP.stubRedirect("/repos/owner/repo/tarball/ref", "https://github.example.test/files/1", 302);

        final URI location = call(api -> api.downloadTarballArchive("owner", "repo", "ref"));

        assertThat(location).hasToString("https://github.example.test/files/1");
    }

    @Test
    void downloadTarballArchive_shouldWriteTheBytes_whenTheRedirectLeadsToAFile() throws Exception {
        HTTP.stubRedirect(
                "/repos/owner/repo/tarball/ref", HTTP.uri("/redirected.bin").toString(), 302);
        HTTP.stub(GET, "/redirected.bin", StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.downloadTarballArchive("owner", "repo", "ref", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/redirected.bin");
        HTTP.verifyHeader(GET, "/redirected.bin", "Accept", "*/*");
    }

    @Test
    void downloadZipballArchive_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        HTTP.stubRedirect("/repos/owner/repo/zipball/ref", "https://github.example.test/files/1", 302);

        final URI location = call(api -> api.downloadZipballArchive("owner", "repo", "ref"));

        assertThat(location).hasToString("https://github.example.test/files/1");
    }

    @Test
    void downloadZipballArchive_shouldWriteTheBytes_whenTheRedirectLeadsToAFile() throws Exception {
        HTTP.stubRedirect(
                "/repos/owner/repo/zipball/ref", HTTP.uri("/redirected.bin").toString(), 302);
        HTTP.stub(GET, "/redirected.bin", StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.downloadZipballArchive("owner", "repo", "ref", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/redirected.bin");
        HTTP.verifyHeader(GET, "/redirected.bin", "Accept", "*/*");
    }
}
