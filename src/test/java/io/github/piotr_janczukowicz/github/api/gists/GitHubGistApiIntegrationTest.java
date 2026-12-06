package io.github.piotr_janczukowicz.github.api.gists;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubBaseGist;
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
class GitHubGistApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubGistApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubGistApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubGistApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubGistApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/gists",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]")
                        .header("Link", "<" + base + "/gists?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]"));

        final List<GitHubBaseGist> items = call(api -> api.list().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.baseGist(), CommonCatalogFixtures.baseGist());
        HTTP.verifyRequested(GET, "/gists", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/gists",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGistSimple.class, "gist-simple.json")));

        final GitHubGistSimple result = call(api -> api.create(GistsCatalogFixtures.createGistPayload()));

        assertThat(result).isEqualTo(GistsCatalogFixtures.gistSimple());
        HTTP.verifyRequested(POST, "/gists");
        HTTP.verifyBody(POST, "/gists", GitHubApiStubSupport.json(GistsCatalogFixtures.createGistPayload()));
        HTTP.verifyHeader(POST, "/gists", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/gists", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubGistApi, Object> request = api -> api.create(GistsCatalogFixtures.createGistPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/gists");
    }

    @Test
    void listPublic_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/gists/public",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]")
                        .header("Link", "<" + base + "/gists/public?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]"));

        final List<GitHubBaseGist> items = call(api -> api.listPublic().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.baseGist(), CommonCatalogFixtures.baseGist());
        HTTP.verifyRequested(GET, "/gists/public", 2);
    }

    @Test
    void listStarred_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/gists/starred",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]")
                        .header("Link", "<" + base + "/gists/starred?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]"));

        final List<GitHubBaseGist> items = call(api -> api.listStarred().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.baseGist(), CommonCatalogFixtures.baseGist());
        HTTP.verifyRequested(GET, "/gists/starred", 2);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/gists/gist_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGistSimple.class, "gist-simple.json")));

        final Optional<GitHubGistSimple> result = call(api -> api.get("gist_id"));

        assertThat(result).contains(GistsCatalogFixtures.gistSimple());
        HTTP.verifyRequested(GET, "/gists/gist_id");
        HTTP.verifyAbsentBody(GET, "/gists/gist_id");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/gists/gist_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubGistSimple> result = call(api -> api.get("gist_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/gists/gist_id");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/gists/gist_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGistSimple.class, "gist-simple.json")));

        final GitHubGistSimple result = call(api -> api.update("gist_id", GistsCatalogFixtures.updateGistPayload()));

        assertThat(result).isEqualTo(GistsCatalogFixtures.gistSimple());
        HTTP.verifyRequested(PATCH, "/gists/gist_id");
        HTTP.verifyBody(PATCH, "/gists/gist_id", GitHubApiStubSupport.json(GistsCatalogFixtures.updateGistPayload()));
        HTTP.verifyHeader(PATCH, "/gists/gist_id", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/gists/gist_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubGistApi, Object> request =
                api -> api.update("gist_id", GistsCatalogFixtures.updateGistPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/gists/gist_id");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/gists/gist_id", GitHubApiStubSupport.noContent());

        run(api -> api.delete("gist_id"));

        HTTP.verifyRequested(DELETE, "/gists/gist_id");
        HTTP.verifyAbsentBody(DELETE, "/gists/gist_id");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/gists/gist_id", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubGistApi> request = api -> api.delete("gist_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/gists/gist_id");
    }

    @Test
    void listCommits_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/gists/gist_id/commits",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubGistCommit.class, "gist-commit.json") + "]")
                        .header("Link", "<" + base + "/gists/gist_id/commits?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubGistCommit.class, "gist-commit.json") + "]"));

        final List<GitHubGistCommit> items =
                call(api -> api.listCommits("gist_id").all());

        assertThat(items).containsExactly(GistsCatalogFixtures.gistCommit(), GistsCatalogFixtures.gistCommit());
        HTTP.verifyRequested(GET, "/gists/gist_id/commits", 2);
    }

    @Test
    void listForks_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/gists/gist_id/forks",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubGistSimple.class, "gist-simple.json") + "]")
                        .header("Link", "<" + base + "/gists/gist_id/forks?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubGistSimple.class, "gist-simple.json") + "]"));

        final List<GitHubGistSimple> items =
                call(api -> api.listForks("gist_id").all());

        assertThat(items).containsExactly(GistsCatalogFixtures.gistSimple(), GistsCatalogFixtures.gistSimple());
        HTTP.verifyRequested(GET, "/gists/gist_id/forks", 2);
    }

    @Test
    void fork_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/gists/gist_id/forks",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubBaseGist.class, "base-gist.json")));

        final GitHubBaseGist result = call(api -> api.fork("gist_id"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.baseGist());
        HTTP.verifyRequested(POST, "/gists/gist_id/forks");
        HTTP.verifyAbsentBody(POST, "/gists/gist_id/forks");
    }

    @Test
    void fork_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/gists/gist_id/forks", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubGistApi, Object> request = api -> api.fork("gist_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/gists/gist_id/forks");
    }

    @Test
    void checkIsStarred_shouldReturnTrue_whenTheResourceExists() throws Exception {
        HTTP.stub(GET, "/gists/gist_id/star", 200);

        final boolean exists = call(api -> api.checkIsStarred("gist_id"));

        assertThat(exists).isTrue();
    }

    @Test
    void star_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/gists/gist_id/star", GitHubApiStubSupport.noContent());

        run(api -> api.star("gist_id"));

        HTTP.verifyRequested(PUT, "/gists/gist_id/star");
        HTTP.verifyAbsentBody(PUT, "/gists/gist_id/star");
    }

    @Test
    void star_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/gists/gist_id/star", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubGistApi> request = api -> api.star("gist_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/gists/gist_id/star");
    }

    @Test
    void unstar_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/gists/gist_id/star", GitHubApiStubSupport.noContent());

        run(api -> api.unstar("gist_id"));

        HTTP.verifyRequested(DELETE, "/gists/gist_id/star");
        HTTP.verifyAbsentBody(DELETE, "/gists/gist_id/star");
    }

    @Test
    void unstar_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/gists/gist_id/star", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubGistApi> request = api -> api.unstar("gist_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/gists/gist_id/star");
    }

    @Test
    void getRevision_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/gists/gist_id/sha",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGistSimple.class, "gist-simple.json")));

        final Optional<GitHubGistSimple> result = call(api -> api.getRevision("gist_id", "sha"));

        assertThat(result).contains(GistsCatalogFixtures.gistSimple());
        HTTP.verifyRequested(GET, "/gists/gist_id/sha");
        HTTP.verifyAbsentBody(GET, "/gists/gist_id/sha");
    }

    @Test
    void getRevision_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/gists/gist_id/sha", GitHubApiStubSupport.notFound());

        final Optional<GitHubGistSimple> result = call(api -> api.getRevision("gist_id", "sha"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/gists/gist_id/sha");
    }

    @Test
    void listForUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/gists",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]")
                        .header("Link", "<" + base + "/users/username/gists?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]"));

        final List<GitHubBaseGist> items =
                call(api -> api.listForUser("username").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.baseGist(), CommonCatalogFixtures.baseGist());
        HTTP.verifyRequested(GET, "/users/username/gists", 2);
    }
}
