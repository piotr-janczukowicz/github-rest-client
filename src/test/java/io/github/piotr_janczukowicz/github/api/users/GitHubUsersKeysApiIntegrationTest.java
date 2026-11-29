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
class GitHubUsersKeysApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubUsersKeysApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubUsersKeysApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubUsersKeysApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubUsersKeysApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listPublicSshKeysForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/keys",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubKey.class, "key.json") + "]")
                        .header("Link", "<" + base + "/user/keys?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubKey.class, "key.json") + "]"));

        final List<GitHubKey> items =
                call(api -> api.listPublicSshKeysForAuthenticatedUser().all());

        assertThat(items).containsExactly(UsersCatalogFixtures.key(), UsersCatalogFixtures.key());
        HTTP.verifyRequested(GET, "/user/keys", 2);
    }

    @Test
    void createPublicSshKeyForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(POST, "/user/keys", GitHubApiStubSupport.okJson(FileUtils.readString(GitHubKey.class, "key.json")));

        final GitHubKey result = call(
                api -> api.createPublicSshKeyForAuthenticatedUser(UsersCatalogFixtures.createPublicSshKeyPayload()));

        assertThat(result).isEqualTo(UsersCatalogFixtures.key());
        HTTP.verifyRequested(POST, "/user/keys");
        HTTP.verifyBody(
                POST, "/user/keys", GitHubApiStubSupport.json(UsersCatalogFixtures.createPublicSshKeyPayload()));
        HTTP.verifyHeader(POST, "/user/keys", "Content-Type", "application/json");
    }

    @Test
    void createPublicSshKeyForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/user/keys", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubUsersKeysApi, Object> request =
                api -> api.createPublicSshKeyForAuthenticatedUser(UsersCatalogFixtures.createPublicSshKeyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/user/keys");
    }

    @Test
    void getPublicSshKeyForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/user/keys/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubKey.class, "key.json")));

        final Optional<GitHubKey> result = call(api -> api.getPublicSshKeyForAuthenticatedUser(3_000_000_000L));

        assertThat(result).contains(UsersCatalogFixtures.key());
        HTTP.verifyRequested(GET, "/user/keys/3000000000");
        HTTP.verifyAbsentBody(GET, "/user/keys/3000000000");
    }

    @Test
    void getPublicSshKeyForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/user/keys/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubKey> result = call(api -> api.getPublicSshKeyForAuthenticatedUser(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/user/keys/3000000000");
    }

    @Test
    void deletePublicSshKeyForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/user/keys/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deletePublicSshKeyForAuthenticatedUser(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/user/keys/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/user/keys/3000000000");
    }

    @Test
    void deletePublicSshKeyForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/user/keys/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubUsersKeysApi> request =
                api -> api.deletePublicSshKeyForAuthenticatedUser(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/user/keys/3000000000");
    }

    @Test
    void listPublicKeysForUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/keys",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubKeySimple.class, "key-simple.json") + "]")
                        .header("Link", "<" + base + "/users/username/keys?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubKeySimple.class, "key-simple.json") + "]"));

        final List<GitHubKeySimple> items =
                call(api -> api.listPublicKeysForUser("username").all());

        assertThat(items).containsExactly(UsersCatalogFixtures.keySimple(), UsersCatalogFixtures.keySimple());
        HTTP.verifyRequested(GET, "/users/username/keys", 2);
    }
}
