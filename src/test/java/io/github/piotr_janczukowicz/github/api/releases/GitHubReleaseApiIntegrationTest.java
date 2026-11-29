package io.github.piotr_janczukowicz.github.api.releases;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubRelease;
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
class GitHubReleaseApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubReleaseApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubReleaseApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubReleaseApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubReleaseApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listReleases_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/releases",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubRelease.class, "release.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/releases?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubRelease.class, "release.json") + "]"));

        final List<GitHubRelease> items =
                call(api -> api.listReleases("owner", "repo").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.release(), CommonCatalogFixtures.release());
        HTTP.verifyRequested(GET, "/repos/owner/repo/releases", 2);
    }

    @Test
    void createRelease_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/releases",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRelease.class, "release.json")));

        final GitHubRelease result =
                call(api -> api.createRelease("owner", "repo", ReleasesCatalogFixtures.createReleasePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.release());
        HTTP.verifyRequested(POST, "/repos/owner/repo/releases");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/releases",
                GitHubApiStubSupport.json(ReleasesCatalogFixtures.createReleasePayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/releases", "Content-Type", "application/json");
    }

    @Test
    void createRelease_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/releases", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubReleaseApi, Object> request =
                api -> api.createRelease("owner", "repo", ReleasesCatalogFixtures.createReleasePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/releases");
    }

    @Test
    void generateReleaseNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/releases/generate-notes",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubReleaseNotesContent.class, "release-notes-content.json")));

        final GitHubReleaseNotesContent result = call(api ->
                api.generateReleaseNotes("owner", "repo", ReleasesCatalogFixtures.generateReleaseNotesPayload()));

        assertThat(result).isEqualTo(ReleasesCatalogFixtures.releaseNotesContent());
        HTTP.verifyRequested(POST, "/repos/owner/repo/releases/generate-notes");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/releases/generate-notes",
                GitHubApiStubSupport.json(ReleasesCatalogFixtures.generateReleaseNotesPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/releases/generate-notes", "Content-Type", "application/json");
    }

    @Test
    void generateReleaseNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/releases/generate-notes", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubReleaseApi, Object> request =
                api -> api.generateReleaseNotes("owner", "repo", ReleasesCatalogFixtures.generateReleaseNotesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/releases/generate-notes");
    }

    @Test
    void getLatestRelease_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/releases/latest",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRelease.class, "release.json")));

        final Optional<GitHubRelease> result = call(api -> api.getLatestRelease("owner", "repo"));

        assertThat(result).contains(CommonCatalogFixtures.release());
        HTTP.verifyRequested(GET, "/repos/owner/repo/releases/latest");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/releases/latest");
    }

    @Test
    void getLatestRelease_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/releases/latest", GitHubApiStubSupport.notFound());

        final Optional<GitHubRelease> result = call(api -> api.getLatestRelease("owner", "repo"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/releases/latest");
    }

    @Test
    void getReleaseByTag_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/releases/tags/tag",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRelease.class, "release.json")));

        final Optional<GitHubRelease> result = call(api -> api.getReleaseByTag("owner", "repo", "tag"));

        assertThat(result).contains(CommonCatalogFixtures.release());
        HTTP.verifyRequested(GET, "/repos/owner/repo/releases/tags/tag");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/releases/tags/tag");
    }

    @Test
    void getReleaseByTag_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/releases/tags/tag", GitHubApiStubSupport.notFound());

        final Optional<GitHubRelease> result = call(api -> api.getReleaseByTag("owner", "repo", "tag"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/releases/tags/tag");
    }

    @Test
    void getRelease_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/releases/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRelease.class, "release.json")));

        final Optional<GitHubRelease> result = call(api -> api.getRelease("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.release());
        HTTP.verifyRequested(GET, "/repos/owner/repo/releases/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/releases/3000000000");
    }

    @Test
    void getRelease_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/releases/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubRelease> result = call(api -> api.getRelease("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/releases/3000000000");
    }

    @Test
    void updateRelease_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/releases/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRelease.class, "release.json")));

        final GitHubRelease result = call(api ->
                api.updateRelease("owner", "repo", 3_000_000_000L, ReleasesCatalogFixtures.updateReleasePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.release());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/releases/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/releases/3000000000",
                GitHubApiStubSupport.json(ReleasesCatalogFixtures.updateReleasePayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/releases/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateRelease_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/releases/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubReleaseApi, Object> request = api ->
                api.updateRelease("owner", "repo", 3_000_000_000L, ReleasesCatalogFixtures.updateReleasePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/releases/3000000000");
    }

    @Test
    void updateReleaseWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/releases/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRelease.class, "release.json")));

        final GitHubRelease result = call(api -> api.updateRelease("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.release());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/releases/3000000000");
        HTTP.verifyAbsentBody(PATCH, "/repos/owner/repo/releases/3000000000");
    }

    @Test
    void updateReleaseWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/releases/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubReleaseApi, Object> request = api -> api.updateRelease("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/releases/3000000000");
    }

    @Test
    void deleteRelease_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/releases/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteRelease("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/releases/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/releases/3000000000");
    }

    @Test
    void deleteRelease_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/releases/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubReleaseApi> request = api -> api.deleteRelease("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/releases/3000000000");
    }
}
