package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubActivityStarringApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubActivityStarringApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubActivityStarringApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubActivityStarringApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubActivityStarringApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listStargazersForRepo_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/stargazers",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/stargazers?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> items =
                call(api -> api.listStargazersForRepo("owner", "repo").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.simpleUser(), CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(GET, "/repos/owner/repo/stargazers", 2);
    }

    @Test
    void listStargazersForRepoWithStarredAt_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/stargazers",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubStargazer.class, "stargazer.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/stargazers?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubStargazer.class, "stargazer.json") + "]"));

        final List<GitHubStargazer> items = call(
                api -> api.listStargazersForRepoWithStarredAt("owner", "repo").all());

        assertThat(items).containsExactly(ActivityCatalogFixtures.stargazer(), ActivityCatalogFixtures.stargazer());
        HTTP.verifyRequested(GET, "/repos/owner/repo/stargazers", 2);
    }

    @Test
    void getStargazerCountForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/stargazers/count",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubGetStargazerCountForRepoResponse.class, "get-stargazer-count-for-repo-response.json")));

        final GitHubGetStargazerCountForRepoResponse result =
                call(api -> api.getStargazerCountForRepo("owner", "repo"));

        assertThat(result).isEqualTo(ActivityCatalogFixtures.getStargazerCountForRepoResponse());
        HTTP.verifyRequested(GET, "/repos/owner/repo/stargazers/count");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/stargazers/count");
    }

    @Test
    void getStargazerCountForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/stargazers/count", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActivityStarringApi, Object> request =
                api -> api.getStargazerCountForRepo("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/stargazers/count");
    }

    @Test
    void getStargazerHistoryForRepo_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/stargazers/history",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubStargazerHistory.class, "stargazer-history.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/stargazers/history?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubStargazerHistory.class, "stargazer-history.json") + "]"));

        final List<GitHubStargazerHistory> items =
                call(api -> api.getStargazerHistoryForRepo("owner", "repo").all());

        assertThat(items)
                .containsExactly(
                        ActivityCatalogFixtures.stargazerHistory(), ActivityCatalogFixtures.stargazerHistory());
        HTTP.verifyRequested(GET, "/repos/owner/repo/stargazers/history", 2);
    }

    @Test
    void listReposStarredByAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/starred",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubRepository.class, "repository.json") + "]")
                        .header("Link", "<" + base + "/user/starred?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubRepository.class, "repository.json") + "]"));

        final List<GitHubRepository> items =
                call(api -> api.listReposStarredByAuthenticatedUser().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.repository(), CommonCatalogFixtures.repository());
        HTTP.verifyRequested(GET, "/user/starred", 2);
    }

    @Test
    void listReposStarredByAuthenticatedUserWithStarredAt_shouldReadTheNextPage_whenTheResponseNamesIt()
            throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/starred",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubStarredRepository.class, "starred-repository.json") + "]")
                        .header("Link", "<" + base + "/user/starred?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubStarredRepository.class, "starred-repository.json") + "]"));

        final List<GitHubStarredRepository> items = call(
                api -> api.listReposStarredByAuthenticatedUserWithStarredAt().all());

        assertThat(items)
                .containsExactly(
                        ActivityCatalogFixtures.starredRepository(), ActivityCatalogFixtures.starredRepository());
        HTTP.verifyRequested(GET, "/user/starred", 2);
    }

    @Test
    void checkRepoIsStarredByAuthenticatedUser_shouldReturnTrue_whenTheResourceExists() throws Exception {
        HTTP.stub(GET, "/user/starred/owner/repo", 200);

        final boolean exists = call(api -> api.checkRepoIsStarredByAuthenticatedUser("owner", "repo"));

        assertThat(exists).isTrue();
    }

    @Test
    void starRepoForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/user/starred/owner/repo", GitHubApiStubSupport.noContent());

        run(api -> api.starRepoForAuthenticatedUser("owner", "repo"));

        HTTP.verifyRequested(PUT, "/user/starred/owner/repo");
        HTTP.verifyAbsentBody(PUT, "/user/starred/owner/repo");
    }

    @Test
    void starRepoForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/user/starred/owner/repo", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActivityStarringApi> request = api -> api.starRepoForAuthenticatedUser("owner", "repo");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/user/starred/owner/repo");
    }

    @Test
    void unstarRepoForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/user/starred/owner/repo", GitHubApiStubSupport.noContent());

        run(api -> api.unstarRepoForAuthenticatedUser("owner", "repo"));

        HTTP.verifyRequested(DELETE, "/user/starred/owner/repo");
        HTTP.verifyAbsentBody(DELETE, "/user/starred/owner/repo");
    }

    @Test
    void unstarRepoForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/user/starred/owner/repo", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActivityStarringApi> request =
                api -> api.unstarRepoForAuthenticatedUser("owner", "repo");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/user/starred/owner/repo");
    }

    @Test
    void listReposStarredByUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/starred",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubRepository.class, "repository.json") + "]")
                        .header("Link", "<" + base + "/users/username/starred?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubRepository.class, "repository.json") + "]"));

        final List<GitHubRepository> items =
                call(api -> api.listReposStarredByUser("username").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.repository(), CommonCatalogFixtures.repository());
        HTTP.verifyRequested(GET, "/users/username/starred", 2);
    }

    @Test
    void listReposStarredByUserWithStarredAt_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/starred",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubStarredRepository.class, "starred-repository.json") + "]")
                        .header("Link", "<" + base + "/users/username/starred?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubStarredRepository.class, "starred-repository.json") + "]"));

        final List<GitHubStarredRepository> items =
                call(api -> api.listReposStarredByUserWithStarredAt("username").all());

        assertThat(items)
                .containsExactly(
                        ActivityCatalogFixtures.starredRepository(), ActivityCatalogFixtures.starredRepository());
        HTTP.verifyRequested(GET, "/users/username/starred", 2);
    }
}
