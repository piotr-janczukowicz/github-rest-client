package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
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
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubUserApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubUserApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubUserApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getAuthenticated_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/user", GitHubApiStubSupport.okJson(FileUtils.readString(GitHubUserView.class, "user.json")));

        final GitHubUserView result = call(GitHubUserApi::getAuthenticated);

        assertThat(result).isEqualTo(UsersCatalogFixtures.user());
        HTTP.verifyRequested(GET, "/user");
        HTTP.verifyAbsentBody(GET, "/user");
    }

    @Test
    void getAuthenticated_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/user", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubUserApi, Object> request = GitHubUserApi::getAuthenticated;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/user");
    }

    @Test
    void updateAuthenticated_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/user",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubAuthenticatedUser.class, "authenticated-user.json")));

        final GitHubAuthenticatedUser result =
                call(api -> api.updateAuthenticated(UsersCatalogFixtures.updateAuthenticatedUserPayload()));

        assertThat(result).isEqualTo(UsersCatalogFixtures.authenticatedUser());
        HTTP.verifyRequested(PATCH, "/user");
        HTTP.verifyBody(
                PATCH, "/user", GitHubApiStubSupport.json(UsersCatalogFixtures.updateAuthenticatedUserPayload()));
        HTTP.verifyHeader(PATCH, "/user", "Content-Type", "application/json");
    }

    @Test
    void updateAuthenticated_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/user", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubUserApi, Object> request =
                api -> api.updateAuthenticated(UsersCatalogFixtures.updateAuthenticatedUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/user");
    }

    @Test
    void updateAuthenticatedWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/user",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubAuthenticatedUser.class, "authenticated-user.json")));

        final GitHubAuthenticatedUser result = call(GitHubUserApi::updateAuthenticated);

        assertThat(result).isEqualTo(UsersCatalogFixtures.authenticatedUser());
        HTTP.verifyRequested(PATCH, "/user");
        HTTP.verifyAbsentBody(PATCH, "/user");
    }

    @Test
    void updateAuthenticatedWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/user", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubUserApi, Object> request = GitHubUserApi::updateAuthenticated;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/user");
    }

    @Test
    void getById_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/user/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubUserView.class, "user.json")));

        final Optional<GitHubUserView> result = call(api -> api.getById(3_000_000_000L));

        assertThat(result).contains(UsersCatalogFixtures.user());
        HTTP.verifyRequested(GET, "/user/3000000000");
        HTTP.verifyAbsentBody(GET, "/user/3000000000");
    }

    @Test
    void getById_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/user/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubUserView> result = call(api -> api.getById(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/user/3000000000");
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]")
                        .header("Link", "<" + base + "/users?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> items = call(api -> api.list().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.simpleUser(), CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(GET, "/users", 2);
    }

    @Test
    void getByUsername_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/users/username",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubUserView.class, "user.json")));

        final Optional<GitHubUserView> result = call(api -> api.getByUsername("username"));

        assertThat(result).contains(UsersCatalogFixtures.user());
        HTTP.verifyRequested(GET, "/users/username");
        HTTP.verifyAbsentBody(GET, "/users/username");
    }

    @Test
    void getByUsername_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/users/username", GitHubApiStubSupport.notFound());

        final Optional<GitHubUserView> result = call(api -> api.getByUsername("username"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/users/username");
    }

    @Test
    void getContextForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/users/username/hovercard",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubUserContext.class, "user-context.json")));

        final Optional<GitHubUserContext> result = call(api -> api.getContextForUser("username"));

        assertThat(result).contains(UsersCatalogFixtures.userContext());
        HTTP.verifyRequested(GET, "/users/username/hovercard");
        HTTP.verifyNoQueryParam(GET, "/users/username/hovercard", "subject_type");
        HTTP.verifyNoQueryParam(GET, "/users/username/hovercard", "subject_id");
        HTTP.verifyAbsentBody(GET, "/users/username/hovercard");
    }

    @Test
    void getContextForUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/users/username/hovercard", GitHubApiStubSupport.notFound());

        final Optional<GitHubUserContext> result = call(api -> api.getContextForUser("username"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/users/username/hovercard");
    }
}
