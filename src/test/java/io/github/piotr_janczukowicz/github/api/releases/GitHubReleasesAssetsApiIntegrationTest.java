package io.github.piotr_janczukowicz.github.api.releases;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubReleaseAsset;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.http.HttpBody;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.io.TempDir;

@IntegrationTest
class GitHubReleasesAssetsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubReleasesAssetsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubReleasesAssetsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubReleasesAssetsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubReleasesAssetsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getReleaseAsset_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/releases/assets/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubReleaseAsset.class, "release-asset.json")));

        final Optional<GitHubReleaseAsset> result = call(api -> api.getReleaseAsset("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.releaseAsset());
        HTTP.verifyRequested(GET, "/repos/owner/repo/releases/assets/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/releases/assets/3000000000");
    }

    @Test
    void getReleaseAsset_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/releases/assets/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubReleaseAsset> result = call(api -> api.getReleaseAsset("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/releases/assets/3000000000");
    }

    @Test
    void getReleaseAssetOctetStream_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/releases/assets/3000000000",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getReleaseAssetOctetStream("owner", "repo", 3_000_000_000L, out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/repos/owner/repo/releases/assets/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/releases/assets/3000000000");
        HTTP.verifyHeader(GET, "/repos/owner/repo/releases/assets/3000000000", "Accept", "application/octet-stream");
    }

    @Test
    void getReleaseAssetOctetStream_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/releases/assets/3000000000",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getReleaseAssetOctetStream("owner", "repo", 3_000_000_000L, target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void updateReleaseAsset_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/releases/assets/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubReleaseAsset.class, "release-asset.json")));

        final GitHubReleaseAsset result = call(api -> api.updateReleaseAsset(
                "owner", "repo", 3_000_000_000L, ReleasesCatalogFixtures.updateReleaseAssetPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.releaseAsset());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/releases/assets/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/releases/assets/3000000000",
                GitHubApiStubSupport.json(ReleasesCatalogFixtures.updateReleaseAssetPayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/releases/assets/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateReleaseAsset_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/releases/assets/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubReleasesAssetsApi, Object> request = api -> api.updateReleaseAsset(
                "owner", "repo", 3_000_000_000L, ReleasesCatalogFixtures.updateReleaseAssetPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/releases/assets/3000000000");
    }

    @Test
    void updateReleaseAssetWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/releases/assets/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubReleaseAsset.class, "release-asset.json")));

        final GitHubReleaseAsset result = call(api -> api.updateReleaseAsset("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.releaseAsset());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/releases/assets/3000000000");
        HTTP.verifyAbsentBody(PATCH, "/repos/owner/repo/releases/assets/3000000000");
    }

    @Test
    void updateReleaseAssetWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/releases/assets/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubReleasesAssetsApi, Object> request =
                api -> api.updateReleaseAsset("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/releases/assets/3000000000");
    }

    @Test
    void deleteReleaseAsset_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/releases/assets/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteReleaseAsset("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/releases/assets/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/releases/assets/3000000000");
    }

    @Test
    void deleteReleaseAsset_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/releases/assets/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubReleasesAssetsApi> request =
                api -> api.deleteReleaseAsset("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/releases/assets/3000000000");
    }

    @Test
    void listReleaseAssets_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/releases/3000000000/assets",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubReleaseAsset.class, "release-asset.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/releases/3000000000/assets?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubReleaseAsset.class, "release-asset.json") + "]"));

        final List<GitHubReleaseAsset> items = call(
                api -> api.listReleaseAssets("owner", "repo", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.releaseAsset(), CommonCatalogFixtures.releaseAsset());
        HTTP.verifyRequested(GET, "/repos/owner/repo/releases/3000000000/assets", 2);
    }

    @Test
    void uploadReleaseAsset_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/releases/3000000000/assets",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubReleaseAsset.class, "release-asset.json")));

        final GitHubReleaseAsset result = call(api -> api.uploadReleaseAsset(
                "owner",
                "repo",
                3_000_000_000L,
                HttpBody.of("abc".getBytes(StandardCharsets.UTF_8)),
                "application/octet-stream",
                GitHubUploadReleaseAssetFilter.of("name")));

        assertThat(result).isEqualTo(CommonCatalogFixtures.releaseAsset());
        HTTP.verifyRequested(POST, "/repos/owner/repo/releases/3000000000/assets");
        HTTP.verifyQueryParam(POST, "/repos/owner/repo/releases/3000000000/assets", "name", "name");
        HTTP.verifyNoQueryParam(POST, "/repos/owner/repo/releases/3000000000/assets", "label");
    }

    @Test
    void uploadReleaseAsset_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/releases/3000000000/assets", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubReleasesAssetsApi, Object> request = api -> api.uploadReleaseAsset(
                "owner",
                "repo",
                3_000_000_000L,
                HttpBody.of("abc".getBytes(StandardCharsets.UTF_8)),
                "application/octet-stream",
                GitHubUploadReleaseAssetFilter.of("name"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/releases/3000000000/assets");
    }
}
