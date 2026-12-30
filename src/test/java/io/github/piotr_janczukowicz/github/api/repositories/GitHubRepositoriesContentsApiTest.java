package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiSamples;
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
class GitHubRepositoriesContentsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubRepositoriesContentsApi api() {
        return new GitHubRepositoriesContentsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubRepositoriesContentsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getContent_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubContentResult.class, "content-result-as-objects.json")));

        final Optional<GitHubContentResult> result = api().getContent("owner", "repo", "path");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(GitHubApiSamples.gitHubContentResult());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/contents/path");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getContent_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubContentResult> result = api().getContent("owner", "repo", "path");

        assertThat(result).isEmpty();
    }

    @Test
    void getContent_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubContentResult.class, "content-result-as-objects.json")));

        api().getContent("owner", "repo", "path", RepositoriesCatalogFixtures.getContentFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("ref", "ref");
    }

    @Test
    void getContent_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubRepositoriesContentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getContent("owner", "repo", "path", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getContent_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesContentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getContent(value, "repo", "path"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getContentObject_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final Optional<String> text = api().getContentObject("owner", "repo", "path");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).contains("echo hi");
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/contents/path");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.object");
        });
    }

    @Test
    void getContentObject_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<String> text = api().getContentObject("owner", "repo", "path");

        assertThat(text).isEmpty();
    }

    @Test
    void getContentObject_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubRepositoriesContentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getContentObject("owner", "repo", "path", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getContentObject_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesContentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getContentObject(value, "repo", "path"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getContentLocation_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(302, null, "Location", "https://github.example.test/files/1"));

        final Optional<URI> location = api().getContentLocation("owner", "repo", "path");

        assertThat(location.map(URI::toString)).contains("https://github.example.test/files/1");
    }

    @Test
    void getContentLocation_shouldReturnEmpty_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, null));

        final Optional<URI> location = api().getContentLocation("owner", "repo", "path");

        assertThat(location).isEmpty();
    }

    @Test
    void getContentLocation_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubRepositoriesContentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getContentLocation("owner", "repo", "path", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getContentLocation_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesContentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getContentLocation(value, "repo", "path"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createOrUpdateFileContents_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubFileCommit.class, "file-commit.json")));

        final GitHubFileCommit result = api().createOrUpdateFileContents(
                        "owner", "repo", "path", RepositoriesCatalogFixtures.createOrUpdateFileContentsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(RepositoriesCatalogFixtures.fileCommit());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /repos/owner/repo/contents/path");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"message\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createOrUpdateFileContents_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createOrUpdateFileContents(
                        "owner", "repo", "path", RepositoriesCatalogFixtures.createOrUpdateFileContentsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createOrUpdateFileContents_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubRepositoriesContentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createOrUpdateFileContents("owner", "repo", "path", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createOrUpdateFileContents_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesContentsApi api = api();
        final GitHubCreateOrUpdateFileContentsPayload payload =
                RepositoriesCatalogFixtures.createOrUpdateFileContentsPayload();

        final Throwable thrown = catchThrowable(() -> api.createOrUpdateFileContents(value, "repo", "path", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteFile_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubFileCommit.class, "file-commit.json")));

        final GitHubFileCommit result =
                api().deleteFile("owner", "repo", "path", RepositoriesCatalogFixtures.deleteFilePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(RepositoriesCatalogFixtures.fileCommit());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /repos/owner/repo/contents/path");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"message\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void deleteFile_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteFile("owner", "repo", "path", RepositoriesCatalogFixtures.deleteFilePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void deleteFile_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubRepositoriesContentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteFile("owner", "repo", "path", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteFile_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesContentsApi api = api();
        final GitHubDeleteFilePayload payload = RepositoriesCatalogFixtures.deleteFilePayload();

        final Throwable thrown = catchThrowable(() -> api.deleteFile(value, "repo", "path", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getReadme_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubContentFile.class, "content-file.json")));

        final Optional<GitHubContentFile> result = api().getReadme("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(RepositoriesCatalogFixtures.contentFile());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/readme");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getReadme_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubContentFile> result = api().getReadme("owner", "repo");

        assertThat(result).isEmpty();
    }

    @Test
    void getReadme_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubContentFile.class, "content-file.json")));

        api().getReadme("owner", "repo", RepositoriesCatalogFixtures.getContentFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("ref", "ref");
    }

    @Test
    void getReadme_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubRepositoriesContentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getReadme("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getReadme_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesContentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getReadme(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getReadmeInDirectory_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubContentFile.class, "content-file.json")));

        final Optional<GitHubContentFile> result = api().getReadmeInDirectory("owner", "repo", "dir");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(RepositoriesCatalogFixtures.contentFile());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/readme/dir");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getReadmeInDirectory_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubContentFile> result = api().getReadmeInDirectory("owner", "repo", "dir");

        assertThat(result).isEmpty();
    }

    @Test
    void getReadmeInDirectory_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubContentFile.class, "content-file.json")));

        api().getReadmeInDirectory("owner", "repo", "dir", RepositoriesCatalogFixtures.getContentFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("ref", "ref");
    }

    @Test
    void getReadmeInDirectory_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubRepositoriesContentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getReadmeInDirectory("owner", "repo", "dir", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getReadmeInDirectory_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesContentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getReadmeInDirectory(value, "repo", "dir"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void downloadTarballArchive_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(302, null, "Location", "https://github.example.test/files/1"));

        final URI location = api().downloadTarballArchive("owner", "repo", "ref");

        assertThat(location).hasToString("https://github.example.test/files/1");
    }

    @Test
    void downloadTarballArchive_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().downloadTarballArchive("owner", "repo", "ref", out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @Test
    void downloadTarballArchive_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().downloadTarballArchive("owner", "repo", "ref", target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void downloadTarballArchive_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesContentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.downloadTarballArchive(value, "repo", "ref"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void downloadZipballArchive_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(302, null, "Location", "https://github.example.test/files/1"));

        final URI location = api().downloadZipballArchive("owner", "repo", "ref");

        assertThat(location).hasToString("https://github.example.test/files/1");
    }

    @Test
    void downloadZipballArchive_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().downloadZipballArchive("owner", "repo", "ref", out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @Test
    void downloadZipballArchive_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().downloadZipballArchive("owner", "repo", "ref", target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void downloadZipballArchive_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesContentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.downloadZipballArchive(value, "repo", "ref"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
