package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubActivityWatchingApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubActivityWatchingApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubActivityWatchingApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubActivityWatchingApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubActivityWatchingApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listWatchersForRepo_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/subscribers",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/subscribers?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> items =
                call(api -> api.listWatchersForRepo("owner", "repo").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.simpleUser(), CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(GET, "/repos/owner/repo/subscribers", 2);
    }

    @Test
    void getRepoSubscription_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/subscription",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositorySubscription.class, "repository-subscription.json")));

        final Optional<GitHubRepositorySubscription> result = call(api -> api.getRepoSubscription("owner", "repo"));

        assertThat(result).contains(ActivityCatalogFixtures.repositorySubscription());
        HTTP.verifyRequested(GET, "/repos/owner/repo/subscription");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/subscription");
    }

    @Test
    void getRepoSubscription_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/subscription", GitHubApiStubSupport.notFound());

        final Optional<GitHubRepositorySubscription> result = call(api -> api.getRepoSubscription("owner", "repo"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/subscription");
    }

    @Test
    void setRepoSubscription_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/subscription",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositorySubscription.class, "repository-subscription.json")));

        final GitHubRepositorySubscription result = call(
                api -> api.setRepoSubscription("owner", "repo", ActivityCatalogFixtures.setRepoSubscriptionPayload()));

        assertThat(result).isEqualTo(ActivityCatalogFixtures.repositorySubscription());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/subscription");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/subscription",
                GitHubApiStubSupport.json(ActivityCatalogFixtures.setRepoSubscriptionPayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/subscription", "Content-Type", "application/json");
    }

    @Test
    void setRepoSubscription_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/subscription", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActivityWatchingApi, Object> request =
                api -> api.setRepoSubscription("owner", "repo", ActivityCatalogFixtures.setRepoSubscriptionPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/subscription");
    }

    @Test
    void setRepoSubscriptionWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/subscription",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositorySubscription.class, "repository-subscription.json")));

        final GitHubRepositorySubscription result = call(api -> api.setRepoSubscription("owner", "repo"));

        assertThat(result).isEqualTo(ActivityCatalogFixtures.repositorySubscription());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/subscription");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/subscription");
    }

    @Test
    void setRepoSubscriptionWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/subscription", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActivityWatchingApi, Object> request = api -> api.setRepoSubscription("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/subscription");
    }

    @Test
    void deleteRepoSubscription_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/subscription", GitHubApiStubSupport.noContent());

        run(api -> api.deleteRepoSubscription("owner", "repo"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/subscription");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/subscription");
    }

    @Test
    void deleteRepoSubscription_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/subscription", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActivityWatchingApi> request = api -> api.deleteRepoSubscription("owner", "repo");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/subscription");
    }

    @Test
    void listWatchedReposForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/subscriptions",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]")
                        .header("Link", "<" + base + "/user/subscriptions?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final List<GitHubMinimalRepository> items =
                call(api -> api.listWatchedReposForAuthenticatedUser().all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.minimalRepository(), CommonCatalogFixtures.minimalRepository());
        HTTP.verifyRequested(GET, "/user/subscriptions", 2);
    }

    @Test
    void listReposWatchedByUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/subscriptions",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]")
                        .header("Link", "<" + base + "/users/username/subscriptions?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final List<GitHubMinimalRepository> items =
                call(api -> api.listReposWatchedByUser("username").all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.minimalRepository(), CommonCatalogFixtures.minimalRepository());
        HTTP.verifyRequested(GET, "/users/username/subscriptions", 2);
    }
}
