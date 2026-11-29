package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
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
class GitHubUsersFollowersApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubUsersFollowersApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubUsersFollowersApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubUsersFollowersApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubUsersFollowersApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listFollowersForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/followers",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]")
                        .header("Link", "<" + base + "/user/followers?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> items =
                call(api -> api.listFollowersForAuthenticatedUser().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.simpleUser(), CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(GET, "/user/followers", 2);
    }

    @Test
    void listFollowedByAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/following",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]")
                        .header("Link", "<" + base + "/user/following?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> items =
                call(api -> api.listFollowedByAuthenticatedUser().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.simpleUser(), CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(GET, "/user/following", 2);
    }

    @Test
    void checkPersonIsFollowedByAuthenticated_shouldReturnTrue_whenTheResourceExists() throws Exception {
        HTTP.stub(GET, "/user/following/username", 200);

        final boolean exists = call(api -> api.checkPersonIsFollowedByAuthenticated("username"));

        assertThat(exists).isTrue();
    }

    @Test
    void follow_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/user/following/username", GitHubApiStubSupport.noContent());

        run(api -> api.follow("username"));

        HTTP.verifyRequested(PUT, "/user/following/username");
        HTTP.verifyAbsentBody(PUT, "/user/following/username");
    }

    @Test
    void follow_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/user/following/username", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubUsersFollowersApi> request = api -> api.follow("username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/user/following/username");
    }

    @Test
    void unfollow_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/user/following/username", GitHubApiStubSupport.noContent());

        run(api -> api.unfollow("username"));

        HTTP.verifyRequested(DELETE, "/user/following/username");
        HTTP.verifyAbsentBody(DELETE, "/user/following/username");
    }

    @Test
    void unfollow_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/user/following/username", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubUsersFollowersApi> request = api -> api.unfollow("username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/user/following/username");
    }

    @Test
    void listFollowersForUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/followers",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]")
                        .header("Link", "<" + base + "/users/username/followers?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> items =
                call(api -> api.listFollowersForUser("username").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.simpleUser(), CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(GET, "/users/username/followers", 2);
    }

    @Test
    void listFollowingForUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/following",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]")
                        .header("Link", "<" + base + "/users/username/following?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> items =
                call(api -> api.listFollowingForUser("username").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.simpleUser(), CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(GET, "/users/username/following", 2);
    }

    @Test
    void checkFollowingForUser_shouldReturnTrue_whenTheResourceExists() throws Exception {
        HTTP.stub(GET, "/users/username/following/target_user", 200);

        final boolean exists = call(api -> api.checkFollowingForUser("username", "target_user"));

        assertThat(exists).isTrue();
    }
}
