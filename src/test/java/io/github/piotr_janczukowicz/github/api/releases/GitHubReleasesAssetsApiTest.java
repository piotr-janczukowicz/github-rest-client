package io.github.piotr_janczukowicz.github.api.releases;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubReleaseAsset;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpBody;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.HttpStreamResponse;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;

@UnitTest
class GitHubReleasesAssetsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubReleasesAssetsApi api() {
        return new GitHubReleasesAssetsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubReleasesAssetsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getReleaseAsset_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubReleaseAsset.class, "release-asset.json")));

        final Optional<GitHubReleaseAsset> result = api().getReleaseAsset("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.releaseAsset());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/releases/assets/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getReleaseAsset_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubReleaseAsset> result = api().getReleaseAsset("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getReleaseAsset_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReleasesAssetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getReleaseAsset(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getReleaseAssetOctetStream_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().getReleaseAssetOctetStream("owner", "repo", 3_000_000_000L, out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("application/octet-stream");
        });
    }

    @Test
    void getReleaseAssetOctetStream_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().getReleaseAssetOctetStream("owner", "repo", 3_000_000_000L, target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("application/octet-stream");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getReleaseAssetOctetStream_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReleasesAssetsApi api = api();
        final OutputStream out = OutputStream.nullOutputStream();

        final Throwable thrown =
                catchThrowable(() -> api.getReleaseAssetOctetStream(value, "repo", 3_000_000_000L, out));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateReleaseAsset_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubReleaseAsset.class, "release-asset.json")));

        final GitHubReleaseAsset result = api().updateReleaseAsset(
                        "owner", "repo", 3_000_000_000L, ReleasesCatalogFixtures.updateReleaseAssetPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.releaseAsset());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/releases/assets/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateReleaseAsset_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateReleaseAsset(
                        "owner", "repo", 3_000_000_000L, ReleasesCatalogFixtures.updateReleaseAssetPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateReleaseAsset_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubReleasesAssetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateReleaseAsset("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateReleaseAsset_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReleasesAssetsApi api = api();
        final GitHubUpdateReleaseAssetPayload payload = ReleasesCatalogFixtures.updateReleaseAssetPayload();

        final Throwable thrown = catchThrowable(() -> api.updateReleaseAsset(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateReleaseAssetWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubReleaseAsset.class, "release-asset.json")));

        final GitHubReleaseAsset result = api().updateReleaseAsset("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.releaseAsset());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/releases/assets/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateReleaseAssetWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateReleaseAsset("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateReleaseAssetWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReleasesAssetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateReleaseAsset(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteReleaseAsset_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteReleaseAsset("owner", "repo", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/releases/assets/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteReleaseAsset_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteReleaseAsset("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteReleaseAsset_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReleasesAssetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteReleaseAsset(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReleaseAssets_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubReleaseAsset.class, "release-asset.json") + "]"));

        final GitHubPage<GitHubReleaseAsset> page = api().listReleaseAssets("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.releaseAsset());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/releases/3000000000/assets");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listReleaseAssets_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubReleaseAsset.class, "release-asset.json") + "]"));

        final GitHubPage<GitHubReleaseAsset> page =
                api().listReleaseAssets("owner", "repo", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.releaseAsset());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/releases/3000000000/assets");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listReleaseAssets_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubReleasesAssetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listReleaseAssets("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReleaseAssets_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubReleasesAssetsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listReleaseAssets("owner", "repo", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listReleaseAssets_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReleasesAssetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listReleaseAssets(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void uploadReleaseAsset_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubReleaseAsset.class, "release-asset.json")));

        final GitHubReleaseAsset result = api().uploadReleaseAsset(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        HttpBody.of("abc".getBytes(StandardCharsets.UTF_8)),
                        "application/octet-stream",
                        GitHubUploadReleaseAssetFilter.of("name"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.releaseAsset());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/releases/3000000000/assets");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEqualTo("abc");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/octet-stream");
            softly.assertThat(request.uri()).hasParameter("name", "name");
        });
    }

    @Test
    void uploadReleaseAsset_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().uploadReleaseAsset(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        HttpBody.of("abc".getBytes(StandardCharsets.UTF_8)),
                        "application/octet-stream",
                        GitHubUploadReleaseAssetFilter.of("name")));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void uploadReleaseAsset_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubReleaseAsset.class, "release-asset.json")));

        api().uploadReleaseAsset(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        HttpBody.of("abc".getBytes(StandardCharsets.UTF_8)),
                        "application/octet-stream",
                        ReleasesCatalogFixtures.uploadReleaseAssetFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("label", "label");
    }

    @Test
    void uploadReleaseAsset_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubReleasesAssetsApi api = api();
        final HttpBody body = HttpBody.of("abc".getBytes(StandardCharsets.UTF_8));

        final Throwable thrown = catchThrowable(
                () -> api.uploadReleaseAsset("owner", "repo", 3_000_000_000L, body, "application/octet-stream", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void uploadReleaseAsset_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReleasesAssetsApi api = api();
        final HttpBody body = HttpBody.of("abc".getBytes(StandardCharsets.UTF_8));
        final GitHubUploadReleaseAssetFilter filter = GitHubUploadReleaseAssetFilter.of("name");

        final Throwable thrown = catchThrowable(
                () -> api.uploadReleaseAsset(value, "repo", 3_000_000_000L, body, "application/octet-stream", filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
