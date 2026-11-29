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
class GitHubUsersSshSigningKeysApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubUsersSshSigningKeysApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubUsersSshSigningKeysApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubUsersSshSigningKeysApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubUsersSshSigningKeysApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listSshSigningKeysForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/ssh_signing_keys",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubSshSigningKey.class, "ssh-signing-key.json") + "]")
                        .header("Link", "<" + base + "/user/ssh_signing_keys?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSshSigningKey.class, "ssh-signing-key.json") + "]"));

        final List<GitHubSshSigningKey> items =
                call(api -> api.listSshSigningKeysForAuthenticatedUser().all());

        assertThat(items).containsExactly(UsersCatalogFixtures.sshSigningKey(), UsersCatalogFixtures.sshSigningKey());
        HTTP.verifyRequested(GET, "/user/ssh_signing_keys", 2);
    }

    @Test
    void createSshSigningKeyForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/user/ssh_signing_keys",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubSshSigningKey.class, "ssh-signing-key.json")));

        final GitHubSshSigningKey result = call(
                api -> api.createSshSigningKeyForAuthenticatedUser(UsersCatalogFixtures.createSshSigningKeyPayload()));

        assertThat(result).isEqualTo(UsersCatalogFixtures.sshSigningKey());
        HTTP.verifyRequested(POST, "/user/ssh_signing_keys");
        HTTP.verifyBody(
                POST,
                "/user/ssh_signing_keys",
                GitHubApiStubSupport.json(UsersCatalogFixtures.createSshSigningKeyPayload()));
        HTTP.verifyHeader(POST, "/user/ssh_signing_keys", "Content-Type", "application/json");
    }

    @Test
    void createSshSigningKeyForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/user/ssh_signing_keys", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubUsersSshSigningKeysApi, Object> request =
                api -> api.createSshSigningKeyForAuthenticatedUser(UsersCatalogFixtures.createSshSigningKeyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/user/ssh_signing_keys");
    }

    @Test
    void getSshSigningKeyForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/user/ssh_signing_keys/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubSshSigningKey.class, "ssh-signing-key.json")));

        final Optional<GitHubSshSigningKey> result =
                call(api -> api.getSshSigningKeyForAuthenticatedUser(3_000_000_000L));

        assertThat(result).contains(UsersCatalogFixtures.sshSigningKey());
        HTTP.verifyRequested(GET, "/user/ssh_signing_keys/3000000000");
        HTTP.verifyAbsentBody(GET, "/user/ssh_signing_keys/3000000000");
    }

    @Test
    void getSshSigningKeyForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/user/ssh_signing_keys/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubSshSigningKey> result =
                call(api -> api.getSshSigningKeyForAuthenticatedUser(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/user/ssh_signing_keys/3000000000");
    }

    @Test
    void deleteSshSigningKeyForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/user/ssh_signing_keys/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteSshSigningKeyForAuthenticatedUser(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/user/ssh_signing_keys/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/user/ssh_signing_keys/3000000000");
    }

    @Test
    void deleteSshSigningKeyForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/user/ssh_signing_keys/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubUsersSshSigningKeysApi> request =
                api -> api.deleteSshSigningKeyForAuthenticatedUser(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/user/ssh_signing_keys/3000000000");
    }

    @Test
    void listSshSigningKeysForUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/ssh_signing_keys",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubSshSigningKey.class, "ssh-signing-key.json") + "]")
                        .header("Link", "<" + base + "/users/username/ssh_signing_keys?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSshSigningKey.class, "ssh-signing-key.json") + "]"));

        final List<GitHubSshSigningKey> items =
                call(api -> api.listSshSigningKeysForUser("username").all());

        assertThat(items).containsExactly(UsersCatalogFixtures.sshSigningKey(), UsersCatalogFixtures.sshSigningKey());
        HTTP.verifyRequested(GET, "/users/username/ssh_signing_keys", 2);
    }
}
