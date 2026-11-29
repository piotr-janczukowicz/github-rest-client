package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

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
class GitHubUsersGpgKeysApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubUsersGpgKeysApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubUsersGpgKeysApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubUsersGpgKeysApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubUsersGpgKeysApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listGpgKeysForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/gpg_keys",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubGpgKey.class, "gpg-key.json") + "]")
                        .header("Link", "<" + base + "/user/gpg_keys?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubGpgKey.class, "gpg-key.json") + "]"));

        final List<GitHubGpgKey> items =
                call(api -> api.listGpgKeysForAuthenticatedUser().all());

        assertThat(items).containsExactly(UsersCatalogFixtures.gpgKey(), UsersCatalogFixtures.gpgKey());
        HTTP.verifyRequested(GET, "/user/gpg_keys", 2);
    }

    @Test
    void createGpgKeyForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/user/gpg_keys",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGpgKey.class, "gpg-key.json")));

        final GitHubGpgKey result =
                call(api -> api.createGpgKeyForAuthenticatedUser(UsersCatalogFixtures.createGpgKeyPayload()));

        assertThat(result).isEqualTo(UsersCatalogFixtures.gpgKey());
        HTTP.verifyRequested(POST, "/user/gpg_keys");
        HTTP.verifyBody(POST, "/user/gpg_keys", GitHubApiStubSupport.json(UsersCatalogFixtures.createGpgKeyPayload()));
        HTTP.verifyHeader(POST, "/user/gpg_keys", "Content-Type", "application/json");
    }

    @Test
    void createGpgKeyForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/user/gpg_keys", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubUsersGpgKeysApi, Object> request =
                api -> api.createGpgKeyForAuthenticatedUser(UsersCatalogFixtures.createGpgKeyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/user/gpg_keys");
    }

    @Test
    void getGpgKeyForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/user/gpg_keys/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGpgKey.class, "gpg-key.json")));

        final Optional<GitHubGpgKey> result = call(api -> api.getGpgKeyForAuthenticatedUser(3_000_000_000L));

        assertThat(result).contains(UsersCatalogFixtures.gpgKey());
        HTTP.verifyRequested(GET, "/user/gpg_keys/3000000000");
        HTTP.verifyAbsentBody(GET, "/user/gpg_keys/3000000000");
    }

    @Test
    void getGpgKeyForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/user/gpg_keys/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubGpgKey> result = call(api -> api.getGpgKeyForAuthenticatedUser(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/user/gpg_keys/3000000000");
    }

    @Test
    void deleteGpgKeyForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/user/gpg_keys/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteGpgKeyForAuthenticatedUser(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/user/gpg_keys/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/user/gpg_keys/3000000000");
    }

    @Test
    void deleteGpgKeyForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/user/gpg_keys/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubUsersGpgKeysApi> request = api -> api.deleteGpgKeyForAuthenticatedUser(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/user/gpg_keys/3000000000");
    }

    @Test
    void listGpgKeysForUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/gpg_keys",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubGpgKey.class, "gpg-key.json") + "]")
                        .header("Link", "<" + base + "/users/username/gpg_keys?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubGpgKey.class, "gpg-key.json") + "]"));

        final List<GitHubGpgKey> items =
                call(api -> api.listGpgKeysForUser("username").all());

        assertThat(items).containsExactly(UsersCatalogFixtures.gpgKey(), UsersCatalogFixtures.gpgKey());
        HTTP.verifyRequested(GET, "/users/username/gpg_keys", 2);
    }
}
